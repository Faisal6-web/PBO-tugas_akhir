package backend;

import java.sql.*;

public class PesananService {

    // Mengembalikan pesan sukses untuk ditampilkan ke pengguna
    public String ubahStatus(int idProfil, int idTransaksi, String kodeAksi, int idUser)
            throws PesananException {
        AksiPesanan aksi = AksiPesanan.dariKode(kodeAksi);
        Connection c = Koneksi.getConnection();

        try {
            c.setAutoCommit(false);

            Pesanan p = kunciPesanan(c, idProfil, idTransaksi);
            if (p == null) {
                throw new PesananException("Pesanan tidak ditemukan.");
            }
            if (!aksi.bisaDari(p.getStatus())) {
                throw new PesananException("Status pesanan sudah berubah. Muat ulang halaman.");
            }

            aksi.sebelumUbahStatus(c, p, idUser);   // polymorphism: perilaku tergantung jenis aksi

            String sql = "UPDATE transaksi SET status_transaksi = ?"
                    + (aksi.getTujuan() == StatusPesanan.SELESAI ? ", waktu_selesai = NOW()" : "")
                    + " WHERE id_transaksi = ?";
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, aksi.getTujuan().getKodeDb());
                ps.setInt(2, idTransaksi);
                ps.executeUpdate();
            }

            c.commit();
            return aksi.getPesanSukses(p);

        } catch (SQLException e) {
            rollbackAman(c);
            throw new PesananException("Gagal mengubah status: " + e.getMessage());
        } catch (PesananException e) {
            rollbackAman(c);
            throw e;
        } finally {
            try {
                c.setAutoCommit(true);
            } catch (SQLException ignore) {
            }
        }
    }

    // Kunci baris pesanan, sekaligus memastikan milik stand yang login
    private Pesanan kunciPesanan(Connection c, int idProfil, int idTransaksi) throws SQLException {
        String sql = "SELECT t.kode_transaksi, t.status_transaksi, "
                + "COALESCE(m.kode_metode, 'tunai') AS metode, "
                + "COALESCE(p.status_pembayaran, 'pending') AS status_bayar "
                + "FROM transaksi t "
                + "LEFT JOIN pembayaran p ON p.id_transaksi = t.id_transaksi "
                + "LEFT JOIN metode_pembayaran m ON m.id_metode_pembayaran = p.id_metode_pembayaran "
                + "WHERE t.id_transaksi = ? AND t.id_profil_penjual = ? "
                + "LIMIT 1 FOR UPDATE";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idTransaksi);
            ps.setInt(2, idProfil);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Pesanan p = new Pesanan(idTransaksi, rs.getString("kode_transaksi"),
                        StatusPesanan.dariKodeDb(rs.getString("status_transaksi")));
                p.setMetode(rs.getString("metode"));
                p.setStatusBayar(rs.getString("status_bayar"));
                return p;
            }
        }
    }

    private void rollbackAman(Connection c) {
        try {
            c.rollback();
        } catch (SQLException ignore) {
        }
    }
}