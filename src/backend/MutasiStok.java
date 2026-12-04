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

    private static final String SQL_RIWAYAT =
            "SELECT id_mutasi, id_varian_produk, nama_produk, nama_varian, jenis_mutasi, jumlah, "
          + "stok_sebelum, stok_sesudah, petugas, keterangan, waktu_mutasi FROM ("
          + " SELECT ms.id_mutasi, ms.id_varian_produk, p.nama_produk, vp.nama_varian, "
          + " ms.jenis_mutasi, ms.jumlah, ms.stok_sebelum, ms.stok_sesudah, "
          + " ms.petugas, ms.keterangan, ms.waktu_mutasi "
          + " FROM mutasi_stok ms "
          + " JOIN varian_produk vp ON ms.id_varian_produk = vp.id_varian_produk "
          + " JOIN produk p ON vp.id_produk = p.id_produk "
          + " UNION ALL "
          + " SELECT dt.id_detail_transaksi, dt.id_varian_produk, "
          + " dt.nama_produk_snapshot, dt.nama_varian_snapshot, "
          + " 'Keluar', dt.jumlah, -1, -1, 'Kasir', "
          + " CONCAT('Penjualan ', t.kode_transaksi), t.tgl_transaksi "
          + " FROM detail_transaksi dt "
          + " JOIN transaksi t ON t.id_transaksi = dt.id_transaksi "
          + " WHERE t.status_transaksi <> 'dibatalkan' "
          + " AND NOT EXISTS (SELECT 1 FROM mutasi_stok ms2 "
          + "   WHERE ms2.keterangan = CONCAT('Penjualan ', t.kode_transaksi))"
          + ") riwayat ";

    // Mengambil seluruh riwayat mutasi, termasuk penjualan yang sudah tersimpan di transaksi
    public ArrayList<MutasiStok> getAll() {
        return ambilRiwayat(SQL_RIWAYAT + "ORDER BY waktu_mutasi DESC");
    }

    // Mencari riwayat mutasi
    public ArrayList<MutasiStok> search(String keyword) {
        String cari = aman(keyword);
        String sql = SQL_RIWAYAT
                + "WHERE nama_produk LIKE '%" + cari + "%' "
                + "OR nama_varian LIKE '%" + cari + "%' "
                + "OR jenis_mutasi LIKE '%" + cari + "%' "
                + "OR petugas LIKE '%" + cari + "%' "
                + "OR keterangan LIKE '%" + cari + "%' "
                + "ORDER BY waktu_mutasi DESC";
        return ambilRiwayat(sql);
    }

    private ArrayList<MutasiStok> ambilRiwayat(String sql) {
        ArrayList<MutasiStok> list = new ArrayList<>();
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

    // Mencatat mutasi dan mengubah stok varian dalam satu transaksi.
    // Penyesuaian: jumlah adalah stok hasil hitung. Mutasi lain: jumlah adalah perubahan.
    public String simpanDanUbahStok() throws SQLException {
        Connection c = Koneksi.getConnection();
        if (c == null) {
            throw new SQLException(Koneksi.getLastError().isEmpty()
                    ? "Koneksi database gagal." : Koneksi.getLastError());
        }

        boolean autoCommit = c.getAutoCommit();
        try {
            c.setAutoCommit(false);

            int sebelum;
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT stok FROM varian_produk WHERE id_varian_produk = ? FOR UPDATE")) {
                ps.setLong(1, idVarianProduk);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Varian produk tidak ditemukan.");
                    }
                    sebelum = rs.getInt("stok");
                }
            }

            String jenisNormal = jenis == null ? "" : jenis.trim().toLowerCase();
            int sesudah;
            int jumlahCatat = jumlah;
            switch (jenisNormal) {
                case "masuk":
                case "pembatalan":
                    sesudah = sebelum + jumlah;
                    break;
                case "keluar":
                    sesudah = sebelum - jumlah;
                    break;
                case "penyesuaian":
                    sesudah = jumlah;
                    jumlahCatat = Math.abs(sesudah - sebelum);
                    break;
                default:
                    throw new SQLException("Jenis mutasi tidak dikenal.");
            }

            if (sesudah < 0) {
                throw new SQLException("Stok tidak cukup. Stok saat ini: " + sebelum + ".");
            }
            if (sesudah == sebelum) {
                throw new SQLException("Stok tidak berubah.");
            }

            try (PreparedStatement ps = c.prepareStatement(
                    "UPDATE varian_produk SET stok = ? WHERE id_varian_produk = ?")) {
                ps.setInt(1, sesudah);
                ps.setLong(2, idVarianProduk);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO mutasi_stok (id_varian_produk, jenis_mutasi, jumlah, "
                    + "stok_sebelum, stok_sesudah, petugas, keterangan) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)")) {
                ps.setLong(1, idVarianProduk);
                ps.setString(2, jenis);
                ps.setInt(3, jumlahCatat);
                ps.setInt(4, sebelum);
                ps.setInt(5, sesudah);
                ps.setString(6, petugas);
                ps.setString(7, keterangan);
                ps.executeUpdate();
            }

            c.commit();
            stokSebelum = sebelum;
            stokSesudah = sesudah;
            jumlah = jumlahCatat;
            return "Stok berubah dari " + sebelum + " menjadi " + sesudah + ".";
        } catch (SQLException e) {
            try {
                c.rollback();
            } catch (SQLException ignore) {
            }
            throw e;
        } finally {
            try {
                c.setAutoCommit(autoCommit);
            } catch (SQLException ignore) {
            }
        }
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
