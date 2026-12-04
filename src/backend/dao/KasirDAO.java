package backend.dao;

import backend.Koneksi;
import backend.model.ItemNotaPOS;
import backend.model.MenuKasir;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Konsep PBO - Polymorphism (Interface Implementation):
 * Mengimplementasikan kontrak IKasirDAO dengan logika JDBC/MySQL spesifik
 * dan melakukan override pada seluruh method interface.
 */
public class KasirDAO implements IKasirDAO {

    // Polymorphism: @Override implementasi method dari interface IKasirDAO
    @Override
    public List<MenuKasir> getDaftarMenuKasir() {
        List<MenuKasir> list = new ArrayList<>();
        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return list;
        }

        String sql = "SELECT p.id_produk, vp.id_varian_produk, "
                + "CASE WHEN vp.nama_varian = 'Reguler' OR vp.nama_varian = 'Biasa' "
                + "     THEN p.nama_produk ELSE CONCAT(p.nama_produk, ' (', vp.nama_varian, ')') END AS nama_menu, "
                + "kp.nama_kategori, vp.harga_satuan, vp.stok "
                + "FROM varian_produk vp "
                + "JOIN produk p ON vp.id_produk = p.id_produk "
                + "JOIN kategori_produk kp ON p.id_kategori_produk = kp.id_kategori_produk "
                + "WHERE p.status_produk = 'aktif' AND vp.status_aktif = 1 "
                + "ORDER BY p.nama_produk ASC";
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new MenuKasir(
                        rs.getLong("id_produk"),
                        rs.getLong("id_varian_produk"),
                        rs.getString("nama_menu"),
                        rs.getString("nama_kategori"),
                        rs.getBigDecimal("harga_satuan"),
                        rs.getInt("stok")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Polymorphism: @Override implementasi transaksi pengurangan stok dari IKasirDAO
    @Override
    public boolean kurangiStokTransaksi(List<ItemNotaPOS> items) {
        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            return false;
        }

        String sql = "UPDATE varian_produk SET stok = stok - ? WHERE id_varian_produk = ? AND stok >= ?";
        try {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (ItemNotaPOS item : items) {
                    ps.setInt(1, item.getQty());
                    ps.setLong(2, item.getMenu().getIdVarianProduk());
                    ps.setInt(3, item.getQty());
                    int updated = ps.executeUpdate();
                    if (updated == 0) {
                        conn.rollback();
                        return false;
                    }
                }
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return false;
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
