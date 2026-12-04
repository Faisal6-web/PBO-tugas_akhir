package backend;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

public class PesananDAO {

    private static final String SQL_AKTIF =
            "WITH harian AS ( "
          + "  SELECT t.*, ROW_NUMBER() OVER (PARTITION BY DATE(t.tgl_transaksi) ORDER BY t.id_transaksi) AS no_antri "
          + "  FROM transaksi t WHERE t.id_profil_penjual = ? ) "
          + "SELECT t.id_transaksi AS id, t.kode_transaksi, t.status_transaksi AS status, t.total_harga, "
          + "       COALESCE(t.catatan_pembeli, '') AS catatan_raw, t.no_antri, "
          + "       DATE_FORMAT(t.tgl_transaksi, '%H:%i') AS waktu, "
          + "       CONCAT(DATE_FORMAT(t.slot_mulai, '%H.%i'), '-', DATE_FORMAT(t.slot_selesai, '%H.%i')) AS slot_label, "
          + "       u.username AS pembeli, COALESCE(u.email, '-') AS kontak, "
          + "       COALESCE(m.kode_metode, 'tunai') AS metode, "
          + "       COALESCE(p.status_pembayaran, 'pending') AS status_bayar "
          + "FROM harian t "
          + "JOIN users u ON u.id_user = t.id_pembeli "
          + "LEFT JOIN pembayaran p ON p.id_pembayaran = "
          + "     (SELECT MAX(p2.id_pembayaran) FROM pembayaran p2 WHERE p2.id_transaksi = t.id_transaksi) "
          + "LEFT JOIN metode_pembayaran m ON m.id_metode_pembayaran = p.id_metode_pembayaran "
          + "WHERE t.status_transaksi IN ('menunggu_pembayaran','dibayar','diproses','siap_diambil') "
          + "ORDER BY t.tgl_transaksi ASC, t.id_transaksi ASC";

    public ArrayList<Pesanan> ambilAktif(int idProfil) throws SQLException {
        ArrayList<Pesanan> hasil = new ArrayList<>();
        HashMap<Integer, Pesanan> peta = new HashMap<>();
        Connection c = Koneksi.getConnection();

        try (PreparedStatement ps = c.prepareStatement(SQL_AKTIF)) {
            ps.setInt(1, idProfil);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pesanan p = new Pesanan();
                    p.setId(rs.getInt("id"));
                    p.setKodeTransaksi(rs.getString("kode_transaksi"));
                    p.setNomorAntrian(rs.getInt("no_antri"));
                    p.setStatus(StatusPesanan.dariKodeDb(rs.getString("status")));
                    p.setTotal(rs.getDouble("total_harga"));
                    p.setCatatanMentah(rs.getString("catatan_raw"));
                    String slotLabel = rs.getString("slot_label");   // dari kolom slot_mulai dan slot_selesai
                    if (slotLabel != null) {
                        p.setSlot(slotLabel);
                    }
                    p.setWaktu(rs.getString("waktu"));
                    p.setNamaPembeli(rs.getString("pembeli"));
                    p.setKontak(rs.getString("kontak"));
                    p.setMetode(rs.getString("metode"));
                    p.setStatusBayar(rs.getString("status_bayar"));
                    hasil.add(p);
                    peta.put(p.getId(), p);
                }
            }
        }
        isiItem(c, peta);
        return hasil;
    }

    // Item semua pesanan diambil dengan satu query, sama seperti aplikasi asli
    private void isiItem(Connection c, HashMap<Integer, Pesanan> peta) throws SQLException {
        if (peta.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder(
                "SELECT id_transaksi, jumlah, harga_satuan, nama_produk_snapshot, nama_varian_snapshot "
              + "FROM detail_transaksi WHERE id_transaksi IN (");
        for (int i = 0; i < peta.size(); i++) {
            sb.append(i == 0 ? "?" : ",?");
        }
        sb.append(") ORDER BY id_detail_transaksi");

        try (PreparedStatement ps = c.prepareStatement(sb.toString())) {
            int i = 1;
            for (int id : peta.keySet()) {
                ps.setInt(i++, id);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pesanan p = peta.get(rs.getInt("id_transaksi"));
                    p.tambahItem(new ItemPesanan(rs.getInt("jumlah"),
                            rs.getString("nama_produk_snapshot"),
                            rs.getString("nama_varian_snapshot"),
                            rs.getDouble("harga_satuan")));
                }
            }
        }
    }
}