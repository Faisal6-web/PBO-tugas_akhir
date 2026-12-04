package backend.model;

import java.sql.Timestamp;

public class ProfilPenjual {
    private long idProfilPenjual;
    private long idUser;
    private String namaUsaha;
    private Long idKategoriPenjual;
    private String noHp;
    private String alamat;
    private Long disetujuiOleh;
    private Timestamp tglKonfirmasi;
    private String catatanPenolakan;

    public long getIdProfilPenjual() { return idProfilPenjual; }
    public void setIdProfilPenjual(long idProfilPenjual) { this.idProfilPenjual = idProfilPenjual; }

    public long getIdUser() { return idUser; }
    public void setIdUser(long idUser) { this.idUser = idUser; }

    public String getNamaUsaha() { return namaUsaha; }
    public void setNamaUsaha(String namaUsaha) {
        if (namaUsaha == null || namaUsaha.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama usaha tidak boleh kosong!");
        }
        this.namaUsaha = namaUsaha.trim();
    }

    public Long getIdKategoriPenjual() { return idKategoriPenjual; }
    public void setIdKategoriPenjual(Long idKategoriPenjual) { this.idKategoriPenjual = idKategoriPenjual; }

    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) {
        if (noHp != null && !noHp.isBlank() && !noHp.matches("\\d{10,15}")) {
            throw new IllegalArgumentException("No. HP harus berupa angka (10-15 digit)!");
        }
        this.noHp = noHp == null ? "" : noHp.trim();
    }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat == null ? "" : alamat.trim(); }

    public Long getDisetujuiOleh() { return disetujuiOleh; }
    public void setDisetujuiOleh(Long disetujuiOleh) { this.disetujuiOleh = disetujuiOleh; }

    public Timestamp getTglKonfirmasi() { return tglKonfirmasi; }
    public void setTglKonfirmasi(Timestamp tglKonfirmasi) { this.tglKonfirmasi = tglKonfirmasi; }

    public String getCatatanPenolakan() { return catatanPenolakan; }
    public void setCatatanPenolakan(String catatanPenolakan) { this.catatanPenolakan = catatanPenolakan; }

    public String getStatusVerifikasi() {
        if (tglKonfirmasi != null && (catatanPenolakan == null || catatanPenolakan.isBlank())) {
            return "DISETUJUI";
        } else if (catatanPenolakan != null && !catatanPenolakan.isBlank()) {
            return "DITOLAK (" + catatanPenolakan + ")";
        }
        return "MENUNGGU VERIFIKASI";
    }
}
