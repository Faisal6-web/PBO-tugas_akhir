/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

import backend.config.DBHelper;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ManajemenTransaksi {

    // ==========================================================
    //  NESTED POJO: Transaksi
    // ==========================================================
    public static class Transaksi {
        private long idTransaksi;
        private String kodeTransaksi;
        private long idPembeli;
        private String namaPembeli;
        private long idProfilPenjual;
        private LocalDateTime tglTransaksi;
        private int totalProduk;
        private BigDecimal subtotal;
        private BigDecimal biayaLayanan;
        private BigDecimal totalHarga;
        private String statusTransaksi;
        private String catatanPembeli;

        public long getIdTransaksi() { return idTransaksi; }
        public void setIdTransaksi(long v) { this.idTransaksi = v; }
        public String getKodeTransaksi() { return kodeTransaksi; }
        public void setKodeTransaksi(String v) { this.kodeTransaksi = v; }
        public long getIdPembeli() { return idPembeli; }
        public void setIdPembeli(long v) { this.idPembeli = v; }
        public String getNamaPembeli() { return namaPembeli; }
        public void setNamaPembeli(String v) { this.namaPembeli = v; }
        public long getIdProfilPenjual() { return idProfilPenjual; }
        public void setIdProfilPenjual(long v) { this.idProfilPenjual = v; }
        public LocalDateTime getTglTransaksi() { return tglTransaksi; }
        public void setTglTransaksi(LocalDateTime v) { this.tglTransaksi = v; }
        public int getTotalProduk() { return totalProduk; }
        public void setTotalProduk(int v) { this.totalProduk = v; }
        public BigDecimal getSubtotal() { return subtotal; }
        public void setSubtotal(BigDecimal v) { this.subtotal = v; }
        public BigDecimal getBiayaLayanan() { return biayaLayanan; }
        public void setBiayaLayanan(BigDecimal v) { this.biayaLayanan = v; }
        public BigDecimal getTotalHarga() { return totalHarga; }
        public void setTotalHarga(BigDecimal v) { this.totalHarga = v; }
        public String getStatusTransaksi() { return statusTransaksi; }
        public void setStatusTransaksi(String v) { this.statusTransaksi = v; }
        public String getCatatanPembeli() { return catatanPembeli; }
        public void setCatatanPembeli(String v) { this.catatanPembeli = v; }
    }

    // ==========================================================
    //  NESTED POJO: DetailTransaksi
    // ==========================================================
    public static class DetailTransaksi {
        private long idDetailTransaksi;
        private long idTransaksi;
        private long idVarianProduk;
        private String namaProdukSnapshot;
        private String namaVarianSnapshot;
        private int jumlah;
        private BigDecimal hargaSatuan;
        private BigDecimal subTotal;

        public long getIdDetailTransaksi() { return idDetailTransaksi; }
        public void setIdDetailTransaksi(long v) { this.idDetailTransaksi = v; }
        public long getIdTransaksi() { return idTransaksi; }
        public void setIdTransaksi(long v) { this.idTransaksi = v; }
        public long getIdVarianProduk() { return idVarianProduk; }
        public void setIdVarianProduk(long v) { this.idVarianProduk = v; }
        public String getNamaProdukSnapshot() { return namaProdukSnapshot; }
        public void setNamaProdukSnapshot(String v) { this.namaProdukSnapshot = v; }
        public String getNamaVarianSnapshot() { return namaVarianSnapshot; }
        public void setNamaVarianSnapshot(String v) { this.namaVarianSnapshot = v; }
        public int getJumlah() { return jumlah; }
        public void setJumlah(int v) { this.jumlah = v; }
        public BigDecimal getHargaSatuan() { return hargaSatuan; }
        public void setHargaSatuan(BigDecimal v) { this.hargaSatuan = v; }
        public BigDecimal getSubTotal() { return subTotal; }
        public void setSubTotal(BigDecimal v) { this.subTotal = v; }
    }

    // ==========================================================
    //  DAO METHODS
    // ==========================================================

    public List<Transaksi> findByFilter(Long idProfilPenjual,
                                        LocalDate from,
                                        LocalDate to,
                                        String status) throws SQLException {

        StringBuilder sql = new StringBuilder(
            "SELECT t.id_transaksi, t.kode_transaksi, t.id_pembeli, " +
            "       u.username AS nama_pembeli, " +
            "       t.id_profil_penjual, t.tgl_transaksi, t.total_produk, " +
            "       t.subtotal, t.biaya_layanan, t.total_harga, " +
            "       t.status_transaksi, t.catatan_pembeli " +
            "FROM transaksi t " +
            "JOIN users u ON u.id_user = t.id_pembeli " +
            "WHERE 1=1 "
        );

        List<Object> params = new ArrayList<>();
        if (idProfilPenjual != null) {
            sql.append(" AND t.id_profil_penjual = ?");
            params.add(idProfilPenjual);
        }
        if (from != null) {
            sql.append(" AND DATE(t.tgl_transaksi) >= ?");
            params.add(Date.valueOf(from));
        }
        if (to != null) {
            sql.append(" AND DATE(t.tgl_transaksi) <= ?");
            params.add(Date.valueOf(to));
        }
        if (status != null && !status.isEmpty() && !"SEMUA".equalsIgnoreCase(status)) {
            sql.append(" AND t.status_transaksi = ?");
            params.add(status);
        }
        sql.append(" ORDER BY t.tgl_transaksi DESC");

        List<Transaksi> list = new ArrayList<>();
        try (Connection c = DBHelper.getConnection();
             PreparedStatement ps = c.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Transaksi t = new Transaksi();
                    t.setIdTransaksi(rs.getLong("id_transaksi"));
                    t.setKodeTransaksi(rs.getString("kode_transaksi"));
                    t.setIdPembeli(rs.getLong("id_pembeli"));
                    t.setNamaPembeli(rs.getString("nama_pembeli"));
                    t.setIdProfilPenjual(rs.getLong("id_profil_penjual"));

                    Timestamp ts = rs.getTimestamp("tgl_transaksi");
                    t.setTglTransaksi(ts != null ? ts.toLocalDateTime() : null);

                    t.setTotalProduk(rs.getInt("total_produk"));
                    t.setSubtotal(nz(rs.getBigDecimal("subtotal")));
                    t.setBiayaLayanan(nz(rs.getBigDecimal("biaya_layanan")));
                    t.setTotalHarga(nz(rs.getBigDecimal("total_harga")));
                    t.setStatusTransaksi(rs.getString("status_transaksi"));
                    t.setCatatanPembeli(rs.getString("catatan_pembeli"));
                    list.add(t);
                }
            }
        }
        return list;
    }

    public List<DetailTransaksi> findDetail(long idTransaksi) throws SQLException {
        String sql = "SELECT id_detail_transaksi, id_transaksi, id_varian_produk, " +
                     "       nama_produk_snapshot, nama_varian_snapshot, " +
                     "       jumlah, harga_satuan, sub_total " +
                     "FROM detail_transaksi WHERE id_transaksi = ? " +
                     "ORDER BY id_detail_transaksi";

        List<DetailTransaksi> list = new ArrayList<>();
        try (Connection c = DBHelper.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, idTransaksi);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DetailTransaksi d = new DetailTransaksi();
                    d.setIdDetailTransaksi(rs.getLong("id_detail_transaksi"));
                    d.setIdTransaksi(rs.getLong("id_transaksi"));
                    d.setIdVarianProduk(rs.getLong("id_varian_produk"));
                    d.setNamaProdukSnapshot(rs.getString("nama_produk_snapshot"));
                    d.setNamaVarianSnapshot(rs.getString("nama_varian_snapshot"));
                    d.setJumlah(rs.getInt("jumlah"));
                    d.setHargaSatuan(rs.getBigDecimal("harga_satuan"));
                    d.setSubTotal(rs.getBigDecimal("sub_total"));
                    list.add(d);
                }
            }
        }
        return list;
    }

    private BigDecimal nz(BigDecimal v) { return v != null ? v : BigDecimal.ZERO; }
}