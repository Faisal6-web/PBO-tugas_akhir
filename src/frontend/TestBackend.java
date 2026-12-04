package frontend;

import backend.Koneksi;
import backend.ManajemenMenu;
import backend.MutasiStok;
import backend.dao.KasirDAO;
import backend.model.MenuKasir;
import backend.service.KasirService;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TestBackend {

    private static int gagal = 0;

    public static void main(String[] args) {

        System.out.println("=========================================");
        System.out.println("       TEST BACKEND GO KANTIN");
        System.out.println("=========================================");

        tesKoneksiDanVersi();
        tesDaftarTabel();
        tesHitungData();
        tesCrudRingan();
        tesBackendKasir();
        tesMenuDanMutasiStok();

        System.out.println("\n=========================================");

        if (gagal == 0) {
            System.out.println("  HASIL: SEMUA TES LULUS");
        } else {
            System.out.println("  HASIL: " + gagal + " TES GAGAL");
        }

        System.out.println("=========================================");
    }

    // 1. Tes koneksi database
    private static void tesKoneksiDanVersi() {

        System.out.println("\n[1] Cek koneksi database...");

        try {
            ResultSet rs = Koneksi.selectQuery(
                "SELECT DATABASE() AS db, VERSION() AS ver"
            );

            if (rs != null && rs.next()) {

                System.out.println("    Database : " + rs.getString("db"));
                System.out.println("    Versi    : " + rs.getString("ver"));
                System.out.println("    -> OK");

                rs.close();

            } else {
                System.out.println("    -> GAGAL: " + Koneksi.getLastError());
                gagal++;
            }

        } catch (Exception e) {
            System.out.println("    -> GAGAL: " + e.getMessage());
            gagal++;
        }
    }

    // 2. Tes daftar tabel (17 tabel wajib termasuk mutasi_stok)
    private static void tesDaftarTabel() {

        System.out.println("\n[2] Cek daftar tabel...");

        try {
            ResultSet rs = Koneksi.selectQuery("SHOW TABLES");

            if (rs == null) {
                System.out.println("    -> GAGAL mengambil tabel");
                gagal++;
                return;
            }

            List<String> tabel = new ArrayList<>();

            while (rs.next()) {
                tabel.add(rs.getString(1));
            }

            rs.close();

            System.out.println("    Jumlah tabel: " + tabel.size());
            System.out.println("    " + tabel);

            String[] wajib = {
                "kategori_penjual", "kategori_produk", "permissions",
                "produk", "profil_penjual", "roles", "role_permissions",
                "users", "user_roles", "varian_produk",
                "keranjang", "detail_keranjang",
                "transaksi", "detail_transaksi",
                "metode_pembayaran", "pembayaran",
                "mutasi_stok"
            };

            boolean lengkap = true;

            for (String t : wajib) {
                if (!tabel.contains(t)) {
                    System.out.println("    ! Tabel hilang: " + t);
                    lengkap = false;
                }
            }

            if (lengkap) {
                System.out.println("    -> OK (17 tabel lengkap)");
            } else {
                System.out.println("    -> GAGAL");
                gagal++;
            }

        } catch (Exception e) {
            System.out.println("    -> GAGAL: " + e.getMessage());
            gagal++;
        }
    }

    // 3. Tes jumlah data
    private static void tesHitungData() {

        System.out.println("\n[3] Hitung isi tabel...");

        String[] tabel = {
            "users", "roles", "kategori_penjual", "kategori_produk",
            "profil_penjual", "produk", "varian_produk",
            "keranjang", "transaksi", "pembayaran", "mutasi_stok"
        };

        try {
            for (String t : tabel) {

                ResultSet rs = Koneksi.selectQuery(
                    "SELECT COUNT(*) FROM " + t
                );

                if (rs != null && rs.next()) {
                    System.out.printf(
                        "    %-18s : %d baris%n",
                        t,
                        rs.getInt(1)
                    );
                    rs.close();
                }
            }

            System.out.println("    -> OK");

        } catch (Exception e) {
            System.out.println("    -> GAGAL: " + e.getMessage());
            gagal++;
        }
    }

    // 4. Tes CRUD ringan
    private static void tesCrudRingan() {

        System.out.println("\n[4] Tes CRUD kategori_penjual...");

        String nama = "__TEST__" + System.currentTimeMillis();

        int id = Koneksi.insertQueryGetId(
            "INSERT INTO kategori_penjual (nama_kategori, deskripsi) " +
            "VALUES ('" + nama + "', 'baris uji otomatis')"
        );

        if (id <= 0) {
            System.out.println("    -> GAGAL insert");
            gagal++;
            return;
        }

        System.out.println("    Insert OK, ID = " + id);

        boolean ok = Koneksi.executeQuery(
            "DELETE FROM kategori_penjual WHERE id_kategori_penjual = " + id
        );

        if (!ok) {
            System.out.println("    -> GAGAL delete");
            gagal++;
            return;
        }

        System.out.println("    Delete OK");
    }

    // 5. Tes backend kasir POS
    private static void tesBackendKasir() {

        System.out.println("\n[5] Tes backend kasir POS...");

        try {
            KasirService service = new KasirService(new KasirDAO());

            List<MenuKasir> menu = service.loadMenuKasir();

            if (menu != null) {
                System.out.println(
                    "    Jumlah menu tersedia: " + menu.size()
                );
                System.out.println("    -> OK");
            } else {
                System.out.println("    -> GAGAL load menu");
                gagal++;
            }

        } catch (Exception e) {
            System.out.println("    -> GAGAL: " + e.getMessage());
            gagal++;
        }
    }

    // 6. Tes Manajemen Menu & Mutasi Stok
    private static void tesMenuDanMutasiStok() {

        System.out.println("\n[6] Tes Manajemen Menu & Mutasi Stok...");

        try {
            ManajemenMenu mm = new ManajemenMenu();
            List<Object[]> daftarProduk = mm.getSemuaProduk();
            System.out.println("    Total baris produk/varian : " + daftarProduk.size());

            MutasiStok ms = new MutasiStok();
            ArrayList<MutasiStok> riwayatMutasi = ms.getAll();
            System.out.println("    Total riwayat mutasi stok : " + riwayatMutasi.size());
            System.out.println("    -> OK");

        } catch (Exception e) {
            System.out.println("    -> GAGAL: " + e.getMessage());
            gagal++;
        }
    }
}