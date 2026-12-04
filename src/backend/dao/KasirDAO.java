package backend.dao;

import backend.Koneksi;
import backend.Sesi;
import backend.model.ItemNotaPOS;
import backend.model.MenuKasir;
import java.math.BigDecimal;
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
    public boolean kurangiStokTransaksi(List<ItemNotaPOS> items, String metodeBayar, BigDecimal total) {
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
        String kode = "POS-" + java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS"));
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
                    catat.setString(6, "Penjualan " + kode);
                    catat.executeUpdate();
                }
            }
            catatPenjualan(conn, items, metodeBayar, total, kode);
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

    private void catatPenjualan(Connection conn, List<ItemNotaPOS> items, String metodeBayar,
            BigDecimal total, String kode) throws SQLException {
        long idPembeli;
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT id_user FROM users ORDER BY id_user ASC LIMIT 1");
             ResultSet rs = ps.executeQuery()) {
            if (!rs.next()) {
                return;
            }
            idPembeli = rs.getLong(1);
        }

        long idProfil = Sesi.getInstance().getIdProfilPenjual();
        if (idProfil <= 0) {
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT id_profil_penjual FROM profil_penjual ORDER BY id_profil_penjual ASC LIMIT 1");
                 ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return;
                }
                idProfil = rs.getLong(1);
            }
        }

        int totalProduk = 0;
        for (ItemNotaPOS item : items) {
            totalProduk += item.getQty();
        }

        long idTransaksi;
        String sqlTrx = "INSERT INTO transaksi (kode_transaksi, id_pembeli, id_profil_penjual, "
                + "tgl_transaksi, total_produk, subtotal, biaya_layanan, total_harga, "
                + "status_transaksi, catatan_pembeli, waktu_selesai) "
                + "VALUES (?, ?, ?, NOW(6), ?, ?, 0, ?, 'selesai', 'Penjualan kasir', NOW(6))";
        try (PreparedStatement ps = conn.prepareStatement(sqlTrx, java.sql.Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, kode);
            ps.setLong(2, idPembeli);
            ps.setLong(3, idProfil);
            ps.setInt(4, totalProduk);
            ps.setBigDecimal(5, total);
            ps.setBigDecimal(6, total);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("Gagal menyimpan transaksi kasir.");
                }
                idTransaksi = keys.getLong(1);
            }
        }

        String sqlNama = "SELECT p.nama_produk, vp.nama_varian FROM varian_produk vp "
                + "JOIN produk p ON p.id_produk = vp.id_produk WHERE vp.id_varian_produk = ?";
        String sqlDetail = "INSERT INTO detail_transaksi (id_transaksi, id_varian_produk, "
                + "nama_produk_snapshot, nama_varian_snapshot, jumlah, harga_satuan, sub_total) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement nama = conn.prepareStatement(sqlNama);
             PreparedStatement detail = conn.prepareStatement(sqlDetail)) {
            for (ItemNotaPOS item : items) {
                String namaProduk = item.getMenu().getNamaMenu();
                String namaVarian = "Reguler";
                nama.setLong(1, item.getMenu().getIdVarianProduk());
                try (ResultSet rs = nama.executeQuery()) {
                    if (rs.next()) {
                        namaProduk = rs.getString("nama_produk");
                        namaVarian = rs.getString("nama_varian");
                    }
                }
                detail.setLong(1, idTransaksi);
                detail.setLong(2, item.getMenu().getIdVarianProduk());
                detail.setString(3, namaProduk);
                detail.setString(4, namaVarian);
                detail.setInt(5, item.getQty());
                detail.setBigDecimal(6, item.getMenu().getHargaSatuan());
                detail.setBigDecimal(7, item.getSubtotal());
                detail.executeUpdate();
            }
        }

        String kodeMetode = metodeBayar != null && metodeBayar.toLowerCase().contains("qris") ? "QRIS" : "TUNAI";
        long idMetode;
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT id_metode_pembayaran FROM metode_pembayaran WHERE kode_metode = ?")) {
            ps.setString(1, kodeMetode);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return;
                }
                idMetode = rs.getLong(1);
            }
        }
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO pembayaran (id_transaksi, id_metode_pembayaran, provider, "
                + "referensi_provider, jumlah_bayar, status_pembayaran, waktu_bayar) "
                + "VALUES (?, ?, 'kasir', ?, ?, 'dibayar', NOW(6))")) {
            ps.setLong(1, idTransaksi);
            ps.setLong(2, idMetode);
            ps.setString(3, kode);
            ps.setBigDecimal(4, total);
            ps.executeUpdate();
        }
    }
}
