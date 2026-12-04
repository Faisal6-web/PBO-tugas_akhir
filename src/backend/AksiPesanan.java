package backend;

import java.sql.*;
import java.util.ArrayList;

public abstract class AksiPesanan {
    private final String kode;
    private final StatusPesanan tujuan;

    protected AksiPesanan(String kode, StatusPesanan tujuan) {
        this.kode = kode;
        this.tujuan = tujuan;
    }

    public String getKode() { return kode; }
    public StatusPesanan getTujuan() { return tujuan; }

    public abstract boolean bisaDari(StatusPesanan asal);
    public abstract String getPesanSukses(Pesanan p);

    // Hook: dipanggil service di dalam transaksi, sebelum status diubah
    public void sebelumUbahStatus(Connection c, Pesanan p, int idUser) throws SQLException {
    }

    public static AksiPesanan dariKode(String kode) throws PesananException {
        switch (kode) {
            case "konfirmasi": return new Konfirmasi();
            case "proses": return new Proses();
            case "siap": return new Siap();
            case "selesai": return new Selesai();
            case "batal": return new Batal();
            default: throw new PesananException("Aksi tidak dikenal.");
        }
    }

    protected static void tandaiDibayar(Connection c, int idTransaksi) throws SQLException {
        String sql = "UPDATE pembayaran SET status_pembayaran = 'dibayar', waktu_bayar = NOW() "
                + "WHERE id_transaksi = ? AND status_pembayaran = 'pending'";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idTransaksi);
            ps.executeUpdate();
        }
    }

    // ---------- turunan ----------
    public static class Konfirmasi extends AksiPesanan {
        public Konfirmasi() { super("konfirmasi", StatusPesanan.DIBAYAR); }

        @Override
        public boolean bisaDari(StatusPesanan asal) { return asal == StatusPesanan.MENUNGGU_PEMBAYARAN; }

        @Override
        public void sebelumUbahStatus(Connection c, Pesanan p, int idUser) throws SQLException {
            if (p.isQris()) {
                tandaiDibayar(c, p.getId());
            }
        }

        @Override
        public String getPesanSukses(Pesanan p) {
            return p.isQris() ? "Pembayaran QRIS terverifikasi. Pesanan diterima." : "Pesanan dikonfirmasi.";
        }
    }

    public static class Proses extends AksiPesanan {
        public Proses() { super("proses", StatusPesanan.DIPROSES); }
        @Override public boolean bisaDari(StatusPesanan asal) { return asal == StatusPesanan.DIBAYAR; }
        @Override public String getPesanSukses(Pesanan p) { return "Pesanan mulai disiapkan."; }
    }

    public static class Siap extends AksiPesanan {
        public Siap() { super("siap", StatusPesanan.SIAP_DIAMBIL); }
        @Override public boolean bisaDari(StatusPesanan asal) { return asal == StatusPesanan.DIPROSES; }
        @Override public String getPesanSukses(Pesanan p) { return "Pesanan siap diambil."; }
    }

    public static class Selesai extends AksiPesanan {
        public Selesai() { super("selesai", StatusPesanan.SELESAI); }
        @Override public boolean bisaDari(StatusPesanan asal) { return asal == StatusPesanan.SIAP_DIAMBIL; }

        @Override
        public void sebelumUbahStatus(Connection c, Pesanan p, int idUser) throws SQLException {
            if (!p.isQris()) {
                tandaiDibayar(c, p.getId());   // tunai dibayar saat pesanan diserahkan
            }
        }

        @Override
        public String getPesanSukses(Pesanan p) {
            return p.isQris() ? "Pesanan selesai." : "Pembayaran tunai diterima. Pesanan selesai.";
        }
    }

    public static class Batal extends AksiPesanan {
        public Batal() { super("batal", StatusPesanan.DIBATALKAN); }

        @Override
        public boolean bisaDari(StatusPesanan asal) { return asal.bisaDibatalkan(); }

        @Override
        public void sebelumUbahStatus(Connection c, Pesanan p, int idUser) throws SQLException {
            kembalikanStok(c, p, idUser);
            String sql = "UPDATE pembayaran SET status_pembayaran = "
                    + "CASE WHEN status_pembayaran = 'dibayar' THEN 'dikembalikan' ELSE 'dibatalkan' END "
                    + "WHERE id_transaksi = ? AND status_pembayaran IN ('pending', 'dibayar')";
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setInt(1, p.getId());
                ps.executeUpdate();
            }
        }

        @Override
        public String getPesanSukses(Pesanan p) {
            return p.getStatusBayar().equals("dibayar")
                    ? "Pesanan dibatalkan dan stok dikembalikan. Pembayaran perlu dikembalikan ke pembeli."
                    : "Pesanan dibatalkan dan stok dikembalikan.";
        }

        private void kembalikanStok(Connection c, Pesanan p, int idUser) throws SQLException {
            ArrayList<int[]> daftar = new ArrayList<>();   // {idVarian, jumlah}
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT id_varian_produk, jumlah FROM detail_transaksi WHERE id_transaksi = ?")) {
                ps.setInt(1, p.getId());
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        daftar.add(new int[]{rs.getInt(1), rs.getInt(2)});
                    }
                }
            }
            for (int[] d : daftar) {
                try (PreparedStatement ps = c.prepareStatement(
                        "UPDATE varian_produk SET stok = stok + ? WHERE id_varian_produk = ?")) {
                    ps.setInt(1, d[1]);
                    ps.setInt(2, d[0]);
                    ps.executeUpdate();
                }
                int sesudah = 0;
                try (PreparedStatement ps = c.prepareStatement(
                        "SELECT stok FROM varian_produk WHERE id_varian_produk = ?")) {
                    ps.setInt(1, d[0]);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            sesudah = rs.getInt(1);
                        }
                    }
                }
                String petugas = Sesi.getInstance().getUsername();
                if (petugas == null || petugas.isBlank()) {
                    petugas = "Petugas";
                }
                String log = "INSERT INTO mutasi_stok (id_varian_produk, jenis_mutasi, jumlah, "
                        + "stok_sebelum, stok_sesudah, petugas, keterangan) VALUES (?, 'Pembatalan', ?, ?, ?, ?, ?)";
                try (PreparedStatement ps = c.prepareStatement(log)) {
                    ps.setInt(1, d[0]);
                    ps.setInt(2, d[1]);
                    ps.setInt(3, sesudah - d[1]);
                    ps.setInt(4, sesudah);
                    ps.setString(5, petugas);
                    ps.setString(6, "Pembatalan " + p.getKodeTransaksi());
                    ps.executeUpdate();
                }
            }
        }
    }
}