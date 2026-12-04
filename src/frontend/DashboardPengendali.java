package frontend;

public interface DashboardPengendali {
    void bukaMenu(String kodeMenu);     // pindah ke menu lain, mis. "pengaturan"
    void setBadgeAntrian(int jumlah);   // dipanggil panel Antrean setelah datanya berubah
    void segarkanInfoStand();           // dipanggil Pengaturan Stand setelah menyimpan
    void segarkanPengguna();            // dipanggil Profil Akun setelah username berubah
}