package backend;

public enum StatusPesanan {
    MENUNGGU_PEMBAYARAN("menunggu_pembayaran", "Menunggu Konfirmasi", "konfirmasi"),
    DIBAYAR("dibayar", "Diterima", "proses"),
    DIPROSES("diproses", "Dibuat", "siap"),
    SIAP_DIAMBIL("siap_diambil", "Siap Ambil", "selesai"),
    SELESAI("selesai", "Selesai", null),
    DIBATALKAN("dibatalkan", "Dibatalkan", null);

    private final String kodeDb;
    private final String label;
    private final String aksiBerikutnya;

    StatusPesanan(String kodeDb, String label, String aksiBerikutnya) {
        this.kodeDb = kodeDb;
        this.label = label;
        this.aksiBerikutnya = aksiBerikutnya;
    }

    public String getKodeDb() { return kodeDb; }
    public String getLabel() { return label; }
    public String getAksiBerikutnya() { return aksiBerikutnya; }

    public boolean bisaDibatalkan() {
        return this == MENUNGGU_PEMBAYARAN || this == DIBAYAR || this == DIPROSES;
    }

    public static StatusPesanan dariKodeDb(String kode) {
        for (StatusPesanan s : values()) {
            if (s.kodeDb.equals(kode)) {
                return s;
            }
        }
        throw new IllegalArgumentException("Status tidak dikenal: " + kode);
    }
}