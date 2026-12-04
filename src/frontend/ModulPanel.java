package frontend;

public interface ModulPanel {
    void setPengendali(DashboardPengendali pengendali);
    void saatDitampilkan();   // dipanggil tiap kali menu dibuka: muat ulang data di sini
}