package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardBackend {

    public DashboardData getRingkasanHariIni() {
        DashboardData data = new DashboardData();
        Koneksi.bukaKoneksi();
        Koneksi.bukaKoneksi();
        Connection conn = Koneksi.koneksi;

        if (conn == null) {
            System.err.println("Koneksi database gagal!");
            return data;
        }

        try {
            // 1. TOTAL PENDAPATAN & TRANSAKSI SELESAI (HARI INI)
            // Mengambil transaksi berstatus 'selesai' pada tanggal hari ini (CURDATE())
            String sqlTransaksi =
                "SELECT " +
                "  COALESCE(SUM(t.total_harga), 0) AS total_pendapatan, " +
                "  COUNT(t.id_transaksi) AS total_transaksi, " +
                "  COALESCE(SUM(CASE WHEN LOWER(mp.nama_metode) = 'qris' THEN 1 ELSE 0 END), 0) AS jml_qris, " +
                "  COALESCE(SUM(CASE WHEN LOWER(mp.nama_metode) = 'tunai' THEN 1 ELSE 0 END), 0) AS jml_tunai " +
                "FROM transaksi t " +
                "LEFT JOIN pembayaran p ON p.id_transaksi = t.id_transaksi " +
                "LEFT JOIN metode_pembayaran mp ON mp.id_metode = p.id_metode " +
                "WHERE LOWER(t.status_transaksi) = 'selesai' " +
                "  AND DATE(t.tanggal_transaksi) = CURDATE()";

            try (PreparedStatement ps = conn.prepareStatement(sqlTransaksi);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    data.setTotalPendapatanHariIni(rs.getDouble("total_pendapatan"));
                    data.setTotalTransaksiSelesai(rs.getInt("total_transaksi"));
                    data.setTransaksiQris(rs.getInt("jml_qris"));
                    data.setTransaksiTunai(rs.getInt("jml_tunai"));
                }
            }

            // 2. TOTAL KATALOG MENU & SISA STOK PER JENIS (Makanan, Minuman, Snack)
            // Catatan: Jika stok berada di tabel varian_menu, ganti SUM(m.stok) menjadi SUM(vm.stok) dengan JOIN varian_menu
            String sqlKatalog =
                "SELECT " +
                "  LOWER(k.nama_kategori) AS kategori, " +
                "  COUNT(DISTINCT m.id_menu) AS jumlah_menu, " +
                "  COALESCE(SUM(vm.stok), 0) AS total_stok " +
                "FROM menu m " +
                "JOIN kategori k ON m.id_kategori = k.id_kategori " +
                "LEFT JOIN varian_menu vm ON vm.id_menu = m.id_menu " +
                "GROUP BY LOWER(k.nama_kategori)";

            int totalMenu = 0;
            try (PreparedStatement ps = conn.prepareStatement(sqlKatalog);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String kat = rs.getString("kategori");
                    int jmlMenu = rs.getInt("jumlah_menu");
                    int sisaStok = rs.getInt("total_stok");
                    totalMenu += jmlMenu;

                    if ("makanan".equals(kat)) {
                        data.setJumlahMenuMakanan(jmlMenu);
                        data.setMakananSisaStok(sisaStok);
                    } else if ("minuman".equals(kat)) {
                        data.setJumlahMenuMinuman(jmlMenu);
                        data.setMinumanSisaStok(sisaStok);
                    } else if ("snack".equals(kat)) {
                        data.setJumlahMenuSnack(jmlMenu);
                        data.setSnackSisaStok(sisaStok);
                    }
                }
            }
            data.setTotalMenuAktif(totalMenu);

            // 3. TERJUAL HARI INI & SUB-OMZET PER KATEGORI
            String sqlPerKategori =
                "SELECT " +
                "  LOWER(k.nama_kategori) AS kategori, " +
                "  COALESCE(SUM(dt.jumlah), 0) AS terjual_hari_ini, " +
                "  COALESCE(SUM(dt.subtotal), 0) AS sub_omzet " +
                "FROM detail_transaksi dt " +
                "JOIN transaksi t ON dt.id_transaksi = t.id_transaksi " +
                "JOIN varian_menu vm ON dt.id_varian = vm.id_varian " +
                "JOIN menu m ON vm.id_menu = m.id_menu " +
                "JOIN kategori k ON m.id_kategori = k.id_kategori " +
                "WHERE LOWER(t.status_transaksi) = 'selesai' " +
                "  AND DATE(t.tanggal_transaksi) = CURDATE() " +
                "GROUP BY LOWER(k.nama_kategori)";

            try (PreparedStatement ps = conn.prepareStatement(sqlPerKategori);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String kat = rs.getString("kategori");
                    int terjual = rs.getInt("terjual_hari_ini");
                    double subOmzet = rs.getDouble("sub_omzet");

                    if ("makanan".equals(kat)) {
                        data.setMakananTerjual(terjual);
                        data.setMakananSubOmzet(subOmzet);
                    } else if ("minuman".equals(kat)) {
                        data.setMinumanTerjual(terjual);
                        data.setMinumanSubOmzet(subOmzet);
                    } else if ("snack".equals(kat)) {
                        data.setSnackTerjual(terjual);
                        data.setSnackSubOmzet(subOmzet);
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Error saat memuat data Dashboard Analitik: " + e.getMessage());
            e.printStackTrace();
        }

        return data;
    }
}