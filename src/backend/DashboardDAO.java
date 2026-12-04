package backend;

import java.sql.*;

public class DashboardDAO {

    public InfoStand ambilInfoStand(int idProfil) throws SQLException {
        String sql = "SELECT nama_usaha, COALESCE(alamat, '') AS alamat, "
                + "TIME_FORMAT(COALESCE(jam_buka, '08:00:00'), '%H:%i') AS jam_buka, "
                + "TIME_FORMAT(COALESCE(jam_tutup, '15:00:00'), '%H:%i') AS jam_tutup, "
                + "COALESCE(status_buka, 1) AS status_buka "
                + "FROM profil_penjual WHERE id_profil_penjual = ?";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idProfil);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new InfoStand(rs.getString("nama_usaha"), rs.getString("alamat"),
                            rs.getString("jam_buka"), rs.getString("jam_tutup"), rs.getBoolean("status_buka"));
                }
            }
        }
        return new InfoStand();
    }

    public int hitungAntrianAktif(int idProfil) throws SQLException {
        String sql = "SELECT COUNT(*) FROM transaksi WHERE id_profil_penjual = ? "
                + "AND status_transaksi IN ('menunggu_pembayaran','dibayar','diproses','siap_diambil')";
        try (PreparedStatement ps = Koneksi.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idProfil);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }
}