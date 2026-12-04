package backend.dao;

import backend.Koneksi;
import backend.Sesi;
import backend.model.ItemNotaPOS;
import backend.model.MenuKasir;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KasirDAO implements IKasirDAO {

    @Override
    public List<MenuKasir> getDaftarMenuKasir() {
        List<MenuKasir> list = new ArrayList<>();
        Connection conn = Koneksi.getConnection();
        if (conn == null) return list;

        String sql = "SELECT p.id_produk, vp.id_varian_produk, " +
                     "CASE WHEN vp.nama_varian = 'Reguler' OR vp.nama_varian = 'Biasa' " +
                     "     THEN p.nama_produk ELSE CONCAT(p.nama_produk, ' (', vp.nama_varian, ')') END AS nama_menu, " +
                     "kp.nama_kategori, vp.harga_satuan, vp.stok " +
                     "FROM varian_produk vp " +
                     "JOIN produk p ON vp.id_produk = p.id_produk " +
                     "JOIN kategori_produk kp ON p.id_kategori_produk = kp.id_kategori_produk " +
                     "WHERE p.status_produk = 'aktif' AND vp.status_aktif = 1 " +
                     "ORDER BY p.nama_produk ASC";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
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

    @Override
    public boolean kurangiStokTransaksi(List<ItemNotaPOS> items) {
        Connection conn = Koneksi.getConnection();
        if (conn == null) return false;

        String sqlStok = "SELECT stok FROM varian_produk WHERE id_varian_produk = ? FOR UPDATE";
        String sqlUpdate = "UPDATE varian_produk SET stok = stok - ? WHERE id_varian_produk = ? AND stok >= ?";
        String sqlMutasi = "INSERT INTO mutasi_stok (id_varian_produk, jenis_mutasi, jumlah, "
                + "stok_sebelum, stok_sesudah, petugas, keterangan) VALUES (?, 'Keluar', ?, ?, ?, ?, ?)";
        String petugas = Sesi.getInstance().getUsername();
        if (petugas == null || petugas.isBlank()) {
            petugas = "Kasir";
        }
        try {
            conn.setAutoCommit(false);
            try (PreparedStatement ambil = conn.prepareStatement(sqlStok);
                 PreparedStatement ubah = conn.prepareStatement(sqlUpdate);
                 PreparedStatement catat = conn.prepareStatement(sqlMutasi)) {
                for (ItemNotaPOS item : items) {
                    long idVarian = item.getMenu().getIdVarianProduk();
                    int qty = item.getQty();
                    ambil.setLong(1, idVarian);
                    int sebelum;
                    try (ResultSet rs = ambil.executeQuery()) {
                        if (!rs.next()) {
                            conn.rollback();
                            return false;
                        }
                        sebelum = rs.getInt("stok");
                    }
                    if (sebelum < qty) {
                        conn.rollback();
                        return false;
                    }
                    ubah.setInt(1, qty);
                    ubah.setLong(2, idVarian);
                    ubah.setInt(3, qty);
                    if (ubah.executeUpdate() == 0) {
                        conn.rollback();
                        return false;
                    }
                    catat.setLong(1, idVarian);
                    catat.setInt(2, qty);
                    catat.setInt(3, sebelum);
                    catat.setInt(4, sebelum - qty);
                    catat.setString(5, petugas);
                    catat.setString(6, "Penjualan kasir");
                    catat.executeUpdate();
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
