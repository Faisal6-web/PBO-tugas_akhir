/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package backend;

import java.sql.*;
import java.util.ArrayList;

public class MutasiStok {

    private int idMutasi;
    private int idVarianProduk;
    private String namaProduk;
    private String namaVarian;
    private String jenis;
    private int jumlah;
    private int stokSebelum;
    private int stokSesudah;
    private String petugas;
    private String keterangan;
    private Timestamp waktu;

    // Konstruktor default
    public MutasiStok() {
    }

    // Konstruktor custom
    public MutasiStok(int idVarianProduk, String jenis,
            int jumlah, int stokSebelum, int stokSesudah,
            String petugas, String keterangan) {

        this.idVarianProduk = idVarianProduk;
        this.jenis = jenis;
        this.jumlah = jumlah;
        this.stokSebelum = stokSebelum;
        this.stokSesudah = stokSesudah;
        this.petugas = petugas;
        this.keterangan = keterangan;
    }

    // Getter dan Setter
    public int getIdMutasi() {
        return idMutasi;
    }

    public void setIdMutasi(int idMutasi) {
        this.idMutasi = idMutasi;
    }

    public int getIdVarianProduk() {
        return idVarianProduk;
    }

    public void setIdVarianProduk(int idVarianProduk) {
        this.idVarianProduk = idVarianProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public String getNamaVarian() {
        return namaVarian;
    }

    public void setNamaVarian(String namaVarian) {
        this.namaVarian = namaVarian;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public int getStokSebelum() {
        return stokSebelum;
    }

    public void setStokSebelum(int stokSebelum) {
        this.stokSebelum = stokSebelum;
    }

    public int getStokSesudah() {
        return stokSesudah;
    }

    public void setStokSesudah(int stokSesudah) {
        this.stokSesudah = stokSesudah;
    }

    public String getPetugas() {
        return petugas;
    }

    public void setPetugas(String petugas) {
        this.petugas = petugas;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public Timestamp getWaktu() {
        return waktu;
    }

    public void setWaktu(Timestamp waktu) {
        this.waktu = waktu;
    }

    // Mengamankan teks untuk query SQL
    private static String aman(String teks) {
        if (teks == null) {
            return "";
        }
        return teks.replace("\\", "\\\\").replace("'", "''");
    }

    // Mengambil satu data berdasarkan ID
    public MutasiStok getById(int id) {
        MutasiStok m = new MutasiStok();

        String sql =
            "SELECT ms.*, p.nama_produk, vp.nama_varian " +
            "FROM mutasi_stok ms " +
            "JOIN varian_produk vp ON ms.id_varian_produk = vp.id_varian_produk " +
            "JOIN produk p ON vp.id_produk = p.id_produk " +
            "WHERE ms.id_mutasi = " + id;

        ResultSet rs = Koneksi.selectQuery(sql);

        try {
            if (rs != null && rs.next()) {
                m.setIdMutasi(rs.getInt("id_mutasi"));
                m.setIdVarianProduk(rs.getInt("id_varian_produk"));
                m.setNamaProduk(rs.getString("nama_produk"));
                m.setNamaVarian(rs.getString("nama_varian"));
                m.setJenis(rs.getString("jenis_mutasi"));
                m.setJumlah(rs.getInt("jumlah"));
                m.setStokSebelum(rs.getInt("stok_sebelum"));
                m.setStokSesudah(rs.getInt("stok_sesudah"));
                m.setPetugas(rs.getString("petugas"));
                m.setKeterangan(rs.getString("keterangan"));
                m.setWaktu(rs.getTimestamp("waktu_mutasi"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return m;
    }

    // Mengambil seluruh riwayat mutasi
    public ArrayList<MutasiStok> getAll() {
        ArrayList<MutasiStok> list = new ArrayList<>();

        String sql =
            "SELECT ms.*, p.nama_produk, vp.nama_varian " +
            "FROM mutasi_stok ms " +
            "JOIN varian_produk vp ON ms.id_varian_produk = vp.id_varian_produk " +
            "JOIN produk p ON vp.id_produk = p.id_produk " +
            "ORDER BY ms.waktu_mutasi DESC";

        ResultSet rs = Koneksi.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {
                MutasiStok m = new MutasiStok();

                m.setIdMutasi(rs.getInt("id_mutasi"));
                m.setIdVarianProduk(rs.getInt("id_varian_produk"));
                m.setNamaProduk(rs.getString("nama_produk"));
                m.setNamaVarian(rs.getString("nama_varian"));
                m.setJenis(rs.getString("jenis_mutasi"));
                m.setJumlah(rs.getInt("jumlah"));
                m.setStokSebelum(rs.getInt("stok_sebelum"));
                m.setStokSesudah(rs.getInt("stok_sesudah"));
                m.setPetugas(rs.getString("petugas"));
                m.setKeterangan(rs.getString("keterangan"));
                m.setWaktu(rs.getTimestamp("waktu_mutasi"));

                list.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Mencari riwayat mutasi
    public ArrayList<MutasiStok> search(String keyword) {
        ArrayList<MutasiStok> list = new ArrayList<>();

        String cari = aman(keyword);

        String sql =
            "SELECT ms.*, p.nama_produk, vp.nama_varian " +
            "FROM mutasi_stok ms " +
            "JOIN varian_produk vp ON ms.id_varian_produk = vp.id_varian_produk " +
            "JOIN produk p ON vp.id_produk = p.id_produk " +
            "WHERE p.nama_produk LIKE '%" + cari + "%' " +
            "OR vp.nama_varian LIKE '%" + cari + "%' " +
            "OR ms.jenis_mutasi LIKE '%" + cari + "%' " +
            "OR ms.petugas LIKE '%" + cari + "%' " +
            "OR ms.keterangan LIKE '%" + cari + "%' " +
            "ORDER BY ms.waktu_mutasi DESC";

        ResultSet rs = Koneksi.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {
                MutasiStok m = new MutasiStok();

                m.setIdMutasi(rs.getInt("id_mutasi"));
                m.setIdVarianProduk(rs.getInt("id_varian_produk"));
                m.setNamaProduk(rs.getString("nama_produk"));
                m.setNamaVarian(rs.getString("nama_varian"));
                m.setJenis(rs.getString("jenis_mutasi"));
                m.setJumlah(rs.getInt("jumlah"));
                m.setStokSebelum(rs.getInt("stok_sebelum"));
                m.setStokSesudah(rs.getInt("stok_sesudah"));
                m.setPetugas(rs.getString("petugas"));
                m.setKeterangan(rs.getString("keterangan"));
                m.setWaktu(rs.getTimestamp("waktu_mutasi"));

                list.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Menyimpan catatan mutasi
    public boolean save() {
        String sql =
            "INSERT INTO mutasi_stok " +
            "(id_varian_produk, jenis_mutasi, jumlah, " +
            "stok_sebelum, stok_sesudah, petugas, keterangan) VALUES (" +
            idVarianProduk + ", '" + aman(jenis) + "', " +
            jumlah + ", " + stokSebelum + ", " +
            stokSesudah + ", '" + aman(petugas) + "', '" +
            aman(keterangan) + "')";

        return Koneksi.executeQuery(sql);
    }
}
