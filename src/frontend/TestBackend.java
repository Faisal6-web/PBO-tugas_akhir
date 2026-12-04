package frontend;

<<<<<<< HEAD
import backend.Koneksi;
import backend.dao.KasirDAO;
import backend.model.MenuKasir;
import backend.service.KasirService;
import java.util.List;

public class TestBackend {
    public static void main(String[] args) {
        System.out.println("=== TEST BACKEND KASIR POS ===");
        KasirService service = new KasirService(new KasirDAO());
        List<MenuKasir> menu = service.loadMenuKasir();
        System.out.println("Jumlah menu tersedia: " + menu.size());
        if (Koneksi.isTerkoneksi()) {
            System.out.println("[OK] Koneksi MySQL aktif.");
        } else {
            System.out.println("[INFO] Mode sample menu (" + Koneksi.getLastError() + ")");
        }
    }
}
=======
/**
 *
 * @author FAISAL
 */

import backend.Koneksi;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TestBackend {

    private static int gagal = 0;

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("  TEST BACKEND - Go Kantin");
        System.out.println("=========================================");

        tesKoneksiDanVersi();
        tesDaftarTabel();
        tesHitungData();
        tesCrudRingan();

        System.out.println("\n=========================================");
        if (gagal == 0) {
            System.out.println("  HASIL: SEMUA TES LULUS");
        } else {
            System.out.println("  HASIL: " + gagal + " TES GAGAL");
        }
        System.out.println("=========================================");
    }

    // ---------- [1] Koneksi + versi DB ----------
    private static void tesKoneksiDanVersi() {
        System.out.println("\n[1] Cek koneksi & versi database...");
        try {
            ResultSet rs = Koneksi.selectQuery(
                    "SELECT DATABASE() AS db, VERSION() AS ver");
            if (rs != null && rs.next()) {
                System.out.println("    Database : " + rs.getString("db"));
                System.out.println("    Versi    : " + rs.getString("ver"));
                System.out.println("    -> OK");
            } else {
                System.out.println("    -> GAGAL: hasil query kosong (cek password/user di Koneksi.java)");
                gagal++;
            }
            if (rs != null) rs.close();
        } catch (Exception e) {
            System.out.println("    -> GAGAL: " + e.getMessage());
            gagal++;
        }
    }

    // ---------- [2] Tabel harus lengkap ----------
    private static void tesDaftarTabel() {
        System.out.println("\n[2] Cek daftar tabel...");
        try {
            ResultSet rs = Koneksi.selectQuery("SHOW TABLES");
            List<String> tabel = new ArrayList<>();
            while (rs.next()) tabel.add(rs.getString(1));
            rs.close();

            System.out.println("    Jumlah tabel ditemukan: " + tabel.size());
            System.out.println("    " + tabel);

            String[] wajib = {
                "kategori_penjual", "kategori_produk", "permissions",
                "produk", "profil_penjual", "roles", "role_permissions",
                "users", "user_roles", "varian_produk",
                "keranjang", "detail_keranjang",
                "transaksi", "detail_transaksi",
                "metode_pembayaran", "pembayaran"
            };
            boolean lengkap = true;
            for (String t : wajib) {
                if (!tabel.contains(t)) {
                    System.out.println("    ! Tabel hilang: " + t);
                    lengkap = false;
                }
            }
            System.out.println(lengkap
                    ? "    -> OK (16 tabel lengkap)"
                    : "    -> GAGAL");
            if (!lengkap) gagal++;
        } catch (Exception e) {
            System.out.println("    -> GAGAL: " + e.getMessage());
            gagal++;
        }
    }

    // ---------- [3] Hitung isi tabel utama ----------
    private static void tesHitungData() {
        System.out.println("\n[3] Hitung isi tabel utama...");
        String[] tabel = {
            "users", "roles", "kategori_penjual", "kategori_produk",
            "profil_penjual", "produk", "varian_produk",
            "keranjang", "transaksi", "pembayaran"
        };
        try {
            for (String t : tabel) {
                ResultSet rs = Koneksi.selectQuery("SELECT COUNT(*) FROM " + t);
                if (rs != null && rs.next()) {
                    System.out.printf("    %-18s : %d baris%n", t, rs.getInt(1));
                }
                if (rs != null) rs.close();
            }
            System.out.println("    -> OK");
        } catch (Exception e) {
            System.out.println("    -> GAGAL: " + e.getMessage());
            gagal++;
        }
    }

    // ---------- [4] Tes CRUD ringan (insert lalu hapus) ----------
    private static void tesCrudRingan() {
        System.out.println("\n[4] Tes CRUD ringan pada kategori_penjual...");
        String nama = "__TEST__" + System.currentTimeMillis();

        int id = Koneksi.insertQueryGetId(
                "INSERT INTO kategori_penjual (nama_kategori, deskripsi) "
              + "VALUES ('" + nama + "', 'baris uji otomatis')");

        if (id <= 0) {
            System.out.println("    -> GAGAL insert (id=" + id + ")");
            gagal++;
            return;
        }
        System.out.println("    Insert OK, id baru = " + id);

        boolean ok = Koneksi.executeQuery(
                "DELETE FROM kategori_penjual WHERE id_kategori_penjual = " + id);
        if (!ok) {
            System.out.println("    -> GAGAL delete");
            gagal++;
            return;
        }
        System.out.println("    Delete OK");

        ResultSet rs = Koneksi.selectQuery(
                "SELECT COUNT(*) FROM kategori_penjual WHERE id_kategori_penjual = " + id);
        try {
            if (rs != null && rs.next() && rs.getInt(1) == 0) {
                System.out.println("    -> OK (insertQueryGetId & executeQuery bekerja)");
            } else {
                System.out.println("    -> GAGAL verifikasi delete");
                gagal++;
            }
            if (rs != null) rs.close();
        } catch (SQLException e) {
            System.out.println("    -> GAGAL: " + e.getMessage());
            gagal++;
        }
    }
}
>>>>>>> feat/manajemen-menu
