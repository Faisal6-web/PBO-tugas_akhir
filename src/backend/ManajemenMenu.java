/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SARANA
 */
public class ManajemenMenu {

    // =========================================
    // 1. MENAMPILKAN SEMUA PRODUK
    // =========================================
    public List<Object[]> getSemuaProduk() {

        List<Object[]> data = new ArrayList<>();

        String sql =
            "SELECT p.id_produk, p.nama_produk, " +
            "ps.nama_usaha, kp.nama_kategori, " +
            "v.id_varian_produk, v.nama_varian, " +
            "v.harga_satuan, v.stok, " +
            "p.status_produk, v.status_aktif " +
            "FROM produk p " +
            "JOIN profil_penjual ps ON " +
            "p.id_profil_penjual = ps.id_profil_penjual " +
            "JOIN kategori_produk kp ON " +
            "p.id_kategori_produk = kp.id_kategori_produk " +
            "LEFT JOIN varian_produk v ON " +
            "p.id_produk = v.id_produk " +
            "ORDER BY p.id_produk DESC";

        try {
            Connection conn = Koneksi.getConnection();

            if (conn == null) return data;

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    data.add(new Object[]{
                        rs.getInt("id_produk"),
                        rs.getString("nama_produk"),
                        rs.getString("nama_usaha"),
                        rs.getString("nama_kategori"),
                        rs.getObject("id_varian_produk"),
                        rs.getString("nama_varian"),
                        rs.getBigDecimal("harga_satuan"),
                        rs.getObject("stok"),
                        rs.getString("status_produk"),
                        rs.getObject("status_aktif")
                    });
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data produk!");
            e.printStackTrace();
        }

        return data;
    }

    // =========================================
    // 2. MENGAMBIL PENJUAL YANG SUDAH DISETUJUI
    // =========================================
    public List<Object[]> getPenjualDisetujui() {

        List<Object[]> data = new ArrayList<>();

        String sql =
            "SELECT id_profil_penjual, nama_usaha " +
            "FROM profil_penjual " +
            "WHERE disetujui_oleh IS NOT NULL " +
            "ORDER BY nama_usaha ASC";

        try {
            Connection conn = Koneksi.getConnection();

            if (conn == null) return data;

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    data.add(new Object[]{
                        rs.getInt("id_profil_penjual"),
                        rs.getString("nama_usaha")
                    });
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data penjual!");
            e.printStackTrace();
        }

        return data;
    }

    // =========================================
    // 3. MENGAMBIL KATEGORI AKTIF
    // =========================================
    public List<Object[]> getSemuaKategori() {

        List<Object[]> data = new ArrayList<>();

        String sql =
            "SELECT id_kategori_produk, nama_kategori " +
            "FROM kategori_produk " +
            "WHERE status_aktif = 1 " +
            "ORDER BY nama_kategori ASC";

        try {
            Connection conn = Koneksi.getConnection();

            if (conn == null) return data;

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    data.add(new Object[]{
                        rs.getInt("id_kategori_produk"),
                        rs.getString("nama_kategori")
                    });
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil kategori!");
            e.printStackTrace();
        }

        return data;
    }

    // =========================================
    // 4. MENAMBAHKAN PRODUK DAN SATU VARIAN
    // =========================================
    public boolean tambahProduk(
            int idPenjual,
            int idKategori,
            String namaProduk,
            String deskripsi,
            String gambar,
            String statusProduk,
            String namaVarian,
            double harga,
            int stok,
            int batasStok,
            boolean statusVarian) {

        Connection conn = Koneksi.getConnection();

        if (conn == null) return false;

        String cekPenjual =
            "SELECT COUNT(*) FROM profil_penjual " +
            "WHERE id_profil_penjual = ? " +
            "AND disetujui_oleh IS NOT NULL";

        String sqlProduk =
            "INSERT INTO produk " +
            "(id_profil_penjual, id_kategori_produk, nama_produk, " +
            "deskripsi, gambar, status_produk) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        String sqlVarian =
            "INSERT INTO varian_produk " +
            "(id_produk, nama_varian, harga_satuan, stok, " +
            "batas_stok_minimum, status_aktif) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        boolean autoCommit = true;

        try {
            autoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            // Pastikan penjual sudah disetujui
            try (PreparedStatement ps = conn.prepareStatement(cekPenjual)) {

                ps.setInt(1, idPenjual);

                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();

                    if (rs.getInt(1) == 0) {
                        conn.rollback();
                        return false;
                    }
                }
            }

            // Simpan produk
            int idProduk;

            try (PreparedStatement ps = conn.prepareStatement(
                    sqlProduk, Statement.RETURN_GENERATED_KEYS)) {

                ps.setInt(1, idPenjual);
                ps.setInt(2, idKategori);
                ps.setString(3, namaProduk);
                ps.setString(4, deskripsi);
                ps.setString(5, gambar);
                ps.setString(6, statusProduk);

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException("ID produk tidak ditemukan.");
                    }

                    idProduk = rs.getInt(1);
                }
            }

            // Simpan varian
            try (PreparedStatement ps = conn.prepareStatement(sqlVarian)) {

                ps.setInt(1, idProduk);
                ps.setString(2, namaVarian);
                ps.setDouble(3, harga);
                ps.setInt(4, stok);
                ps.setInt(5, batasStok);
                ps.setBoolean(6, statusVarian);

                ps.executeUpdate();
            }

            conn.commit();
            return true;

        } catch (SQLException e) {

            try {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            System.out.println("Gagal menambahkan produk!");
            e.printStackTrace();

            return false;

        } finally {
            try {
                conn.setAutoCommit(autoCommit);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // =========================================
    // 5. MENGUBAH DATA PRODUK
    // =========================================
    public boolean ubahProduk(
            int idProduk,
            int idPenjual,
            int idKategori,
            String namaProduk,
            String deskripsi,
            String gambar,
            String statusProduk) {

        String sql =
            "UPDATE produk SET " +
            "id_profil_penjual = ?, " +
            "id_kategori_produk = ?, " +
            "nama_produk = ?, " +
            "deskripsi = ?, " +
            "gambar = ?, " +
            "status_produk = ?, " +
            "updated_at = CURRENT_TIMESTAMP " +
            "WHERE id_produk = ?";

        String cekPenjual =
            "SELECT COUNT(*) FROM profil_penjual " +
            "WHERE id_profil_penjual = ? " +
            "AND disetujui_oleh IS NOT NULL";

        Connection conn = Koneksi.getConnection();

        if (conn == null) return false;

        try {
            // Validasi penjual
            try (PreparedStatement ps = conn.prepareStatement(cekPenjual)) {

                ps.setInt(1, idPenjual);

                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();

                    if (rs.getInt(1) == 0) return false;
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, idPenjual);
                ps.setInt(2, idKategori);
                ps.setString(3, namaProduk);
                ps.setString(4, deskripsi);
                ps.setString(5, gambar);
                ps.setString(6, statusProduk);
                ps.setInt(7, idProduk);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengubah produk!");
            e.printStackTrace();
            return false;
        }
    }

    // =========================================
    // 6. MENGUBAH DATA VARIAN
    // =========================================
    public boolean ubahVarian(
            int idVarian,
            String namaVarian,
            double harga,
            int stok,
            int batasStok,
            boolean statusAktif) {

        String sql =
            "UPDATE varian_produk SET " +
            "nama_varian = ?, " +
            "harga_satuan = ?, " +
            "stok = ?, " +
            "batas_stok_minimum = ?, " +
            "status_aktif = ? " +
            "WHERE id_varian_produk = ?";

        try {
            Connection conn = Koneksi.getConnection();

            if (conn == null) return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, namaVarian);
                ps.setDouble(2, harga);
                ps.setInt(3, stok);
                ps.setInt(4, batasStok);
                ps.setBoolean(5, statusAktif);
                ps.setInt(6, idVarian);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengubah varian!");
            e.printStackTrace();
            return false;
        }
    }

    // =========================================
    // 7. MENGHAPUS PRODUK DAN VARIANNYA
    // =========================================
    public boolean hapusProduk(int idProduk) {

        String sqlVarian =
            "DELETE FROM varian_produk WHERE id_produk = ?";

        String sqlProduk =
            "DELETE FROM produk WHERE id_produk = ?";

        Connection conn = Koneksi.getConnection();

        if (conn == null) return false;

        boolean autoCommit = true;

        try {
            autoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sqlVarian)) {
                ps.setInt(1, idProduk);
                ps.executeUpdate();
            }

            int jumlah;

            try (PreparedStatement ps = conn.prepareStatement(sqlProduk)) {
                ps.setInt(1, idProduk);
                jumlah = ps.executeUpdate();
            }

            conn.commit();
            return jumlah > 0;

        } catch (SQLException e) {

            try {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            System.out.println("Gagal menghapus produk!");
            e.printStackTrace();

            return false;

        } finally {
            try {
                conn.setAutoCommit(autoCommit);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

