package backend.model;

public class KategoriPenjual {
    private long idKategoriPenjual;
    private String namaKategori;

    public KategoriPenjual(long idKategoriPenjual, String namaKategori) {
        this.idKategoriPenjual = idKategoriPenjual;
        this.namaKategori = namaKategori;
    }

    public long getIdKategoriPenjual() { return idKategoriPenjual; }
    public String getNamaKategori() { return namaKategori; }

    @Override
    public String toString() {
        return namaKategori;
    }
}
