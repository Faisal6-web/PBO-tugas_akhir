package backend;

public class InfoStand {
    private String nama = "Stand";
    private String lokasi = "";
    private String jamBuka = "08:00";
    private String jamTutup = "15:00";
    private boolean statusBuka = true;

    public InfoStand() {
    }

    public InfoStand(String nama, String lokasi, String jamBuka, String jamTutup, boolean statusBuka) {
        this.nama = nama;
        this.lokasi = lokasi;
        this.jamBuka = jamBuka;
        this.jamTutup = jamTutup;
        this.statusBuka = statusBuka;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }

    public String getJamBuka() { return jamBuka; }
    public void setJamBuka(String jamBuka) { this.jamBuka = jamBuka; }

    public String getJamTutup() { return jamTutup; }
    public void setJamTutup(String jamTutup) { this.jamTutup = jamTutup; }

    public boolean isStatusBuka() { return statusBuka; }
    public void setStatusBuka(boolean statusBuka) { this.statusBuka = statusBuka; }

    public String getJamTampil() {
        return jamBuka.replace(':', '.') + " - " + jamTutup.replace(':', '.') + " WIB";
    }

    public String getLabelStatus() {
        return statusBuka ? "Buka" : "Tutup";
    }
}