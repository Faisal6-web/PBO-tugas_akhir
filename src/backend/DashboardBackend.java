package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardBackend {

    public DashboardData getRingkasanHariIni() {
        DashboardData data = new DashboardData();
        Connection conn = Koneksi.getConnection();

        if (conn == null) {
            System.err.println("Koneksi database gagal!");
            return data;
        }

        try {
            String sqlTransaksi =
                "SELECT " +
                "  COALESCE(SUM(t.total_harga), 0) AS total_pendapatan, " +
                "  COUNT(t.id_transaksi) AS total_transaksi, " +
                "  COALESCE(SUM(CASE WHEN LOWER(mp.kode_metode) = 'qris' THEN 1 ELSE 0 END), 0) AS jml_qris, " +
                "  COALESCE(SUM(CASE WHEN LOWER(mp.kode_metode) = 'tunai' THEN 1 ELSE 0 END), 0) AS jml_tunai " +
                "FROM transaksi t " +
                "LEFT JOIN pembayaran p ON p.id_pembayaran = (" +
                "  SELECT MAX(p2.id_pembayaran) FROM pembayaran p2 WHERE p2.id_transaksi = t.id_transaksi) " +
                "LEFT JOIN metode_pembayaran mp ON mp.id_metode_pembayaran = p.id_metode_pembayaran " +
                "WHERE LOWER(t.status_transaksi) = 'selesai' " +
                "  AND DATE(t.tgl_transaksi) = CURDATE()";
            isiRingkasanTransaksi(conn, data, sqlTransaksi);
        } catch (SQLException e) {
            System.err.println("Error ringkasan transaksi dashboard: " + e.getMessage());
        }

        try {
            String sqlKatalog =
                "SELECT " +
                "  LOWER(k.nama_kategori) AS kategori, " +
                "  COUNT(DISTINCT p.id_produk) AS jumlah_menu, " +
                "  COALESCE(SUM(vp.stok), 0) AS total_stok " +
                "FROM produk p " +
                "JOIN kategori_produk k ON p.id_kategori_produk = k.id_kategori_produk " +
                "LEFT JOIN varian_produk vp ON vp.id_produk = p.id_produk AND vp.status_aktif = 1 " +
                "WHERE p.status_produk = 'aktif' " +
                "GROUP BY LOWER(k.nama_kategori)";
            isiKatalog(conn, data, sqlKatalog);
        } catch (SQLException e) {
            System.err.println("Error katalog dashboard: " + e.getMessage());
        }

        try {
            String sqlPerKategori =
                "SELECT " +
                "  LOWER(k.nama_kategori) AS kategori, " +
                "  COALESCE(SUM(dt.jumlah), 0) AS terjual_hari_ini, " +
                "  COALESCE(SUM(dt.sub_total), 0) AS sub_omzet " +
                "FROM detail_transaksi dt " +
                "JOIN transaksi t ON dt.id_transaksi = t.id_transaksi " +
                "JOIN varian_produk vp ON dt.id_varian_produk = vp.id_varian_produk " +
                "JOIN produk p ON vp.id_produk = p.id_produk " +
                "JOIN kategori_produk k ON p.id_kategori_produk = k.id_kategori_produk " +
                "WHERE LOWER(t.status_transaksi) = 'selesai' " +
                "  AND DATE(t.tgl_transaksi) = CURDATE() " +
                "GROUP BY LOWER(k.nama_kategori)";
            isiPenjualanKategori(conn, data, sqlPerKategori);
        } catch (SQLException e) {
            System.err.println("Error penjualan dashboard: " + e.getMessage());
        }

        return data;
    }

    private void isiRingkasanTransaksi(Connection conn, DashboardData data, String sql) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                data.setTotalPendapatanHariIni(rs.getDouble("total_pendapatan"));
                data.setTotalTransaksiSelesai(rs.getInt("total_transaksi"));
                data.setTransaksiQris(rs.getInt("jml_qris"));
                data.setTransaksiTunai(rs.getInt("jml_tunai"));
            }
        }
    }

    private void isiKatalog(Connection conn, DashboardData data, String sql) throws SQLException {
        int totalMenu = 0;
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String kat = rs.getString("kategori");
                int jmlMenu = rs.getInt("jumlah_menu");
                int sisaStok = rs.getInt("total_stok");
                totalMenu += jmlMenu;
                if (kat == null) {
                    continue;
                }
                if (kat.contains("makanan")) {
                    data.setJumlahMenuMakanan(jmlMenu);
                    data.setMakananSisaStok(sisaStok);
                } else if (kat.contains("minuman")) {
                    data.setJumlahMenuMinuman(jmlMenu);
                    data.setMinumanSisaStok(sisaStok);
                } else if (kat.contains("snack")) {
                    data.setJumlahMenuSnack(jmlMenu);
                    data.setSnackSisaStok(sisaStok);
                }
            }
        }
        data.setTotalMenuAktif(totalMenu);
    }

    private void isiPenjualanKategori(Connection conn, DashboardData data, String sql) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String kat = rs.getString("kategori");
                int terjual = rs.getInt("terjual_hari_ini");
                double subOmzet = rs.getDouble("sub_omzet");
                if (kat == null) {
                    continue;
                }
                if (kat.contains("makanan")) {
                    data.setMakananTerjual(terjual);
                    data.setMakananSubOmzet(subOmzet);
                } else if (kat.contains("minuman")) {
                    data.setMinumanTerjual(terjual);
                    data.setMinumanSubOmzet(subOmzet);
                } else if (kat.contains("snack")) {
                    data.setSnackTerjual(terjual);
                    data.setSnackSubOmzet(subOmzet);
                }
            }
        }
    }
}