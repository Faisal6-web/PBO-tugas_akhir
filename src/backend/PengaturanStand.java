/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package backend;

public class PengaturanStand {
    private String namaUsaha;
    private String alamat;
    private String jamBuka;
    private String jamTutup;
    private String noHp;
    private String statusStand;

    public PengaturanStand() {
    }

    public PengaturanStand(String namaUsaha, String alamat,
            String jamBuka, String jamTutup,
            String noHp, String statusStand) {
        this.namaUsaha = namaUsaha;
        this.alamat = alamat;
        this.jamBuka = jamBuka;
        this.jamTutup = jamTutup;
        this.noHp = noHp;
        this.statusStand = statusStand;
    }

    public String getNamaUsaha() {
        return namaUsaha;
    }

    public void setNamaUsaha(String namaUsaha) {
        this.namaUsaha = namaUsaha;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getJamBuka() {
        return jamBuka;
    }

    public void setJamBuka(String jamBuka) {
        this.jamBuka = jamBuka;
    }

    public String getJamTutup() {
        return jamTutup;
    }

    public void setJamTutup(String jamTutup) {
        this.jamTutup = jamTutup;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getStatusStand() {
        return statusStand;
    }

    public void setStatusStand(String statusStand) {
        this.statusStand = statusStand;
    }

    public boolean validasi() {
        return namaUsaha != null && !namaUsaha.trim().isEmpty()
                && alamat != null && !alamat.trim().isEmpty()
                && jamBuka != null && !jamBuka.trim().isEmpty()
                && jamTutup != null && !jamTutup.trim().isEmpty()
                && noHp != null && !noHp.trim().isEmpty()
                && statusStand != null && !statusStand.trim().isEmpty();
    }
}

