package backend;

public enum MenuAdmin {
    DASHBOARD("dashboard", "Dashboard Analitik"),
    POS("pos", "Kasir POS & Scan QR"),
    ANTRIAN("antrian", "Antrean Pesanan"),
    MENU("menu", "Manajemen Menu & Stok"),
    MUTASI("mutasi", "Mutasi Stok"),
    LAPORAN("laporan", "Laporan Transaksi"),
    PENGATURAN("pengaturan", "Pengaturan Stand"),
    PROFIL("profil", "Profil Akun");

    private final String kode;
    private final String judul;

    MenuAdmin(String kode, String judul) {
        this.kode = kode;
        this.judul = judul;
    }

    public String getKode() { return kode; }
    public String getJudul() { return judul; }

    public static MenuAdmin dariKode(String kode) {
        for (MenuAdmin m : values()) {
            if (m.kode.equals(kode)) {
                return m;
            }
        }
        throw new IllegalArgumentException("Menu tidak dikenal: " + kode);
    }
}