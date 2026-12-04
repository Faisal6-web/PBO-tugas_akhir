package frontend;

import backend.Koneksi;
import backend.dao.AdminDAO;
import backend.dao.ProfilPenjualDAO;
import backend.model.Admin;
import backend.service.AdminService;
import backend.service.ProfilPenjualService;

public class TestBackend {
    public static void main(String[] args) {
        System.out.println("Menguji koneksi MySQL...");
        if (Koneksi.isTerkoneksi()) {
            System.out.println("[OK] Berhasil terhubung ke database db_pbo_tugasakhir!");
            ProfilPenjualService profilService = new ProfilPenjualService(new ProfilPenjualDAO());
            System.out.println("Jumlah kategori penjual: " + profilService.loadKategori().size());

            AdminService adminService = new AdminService(new AdminDAO());
            Admin a = adminService.loadAkun(2);
            System.out.println("User ID 2: " + (a != null ? a.getUsername() : "belum ada di tabel users"));
        } else {
            System.out.println("[INFO] Gagal terhubung: " + Koneksi.getLastError());
        }
    }
}
