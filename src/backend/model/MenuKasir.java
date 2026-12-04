package backend.model;

import java.math.BigDecimal;

/**
 * Konsep PBO - Encapsulation:
 * Atribut dibuat private dan hanya diakses/diubah melalui getter dan setter
 * dengan validasi (misal stok tidak boleh bernilai negatif).
 */
public class MenuKasir {

    // Encapsulation: atribut private hanya diakses lewat getter & setter
    private long idProduk;
    private long idVarianProduk;
    private String namaMenu;
    private String namaKategori;
    private BigDecimal hargaSatuan;
    private int stok;

    public MenuKasir(long idProduk, long idVarianProduk, String namaMenu, String namaKategori, BigDecimal hargaSatuan, int stok) {
        this.idProduk = idProduk;
        this.idVarianProduk = idVarianProduk;
        this.namaMenu = namaMenu;
        this.namaKategori = namaKategori;
        this.hargaSatuan = hargaSatuan;
        this.stok = stok;
    }

    public long getIdProduk() {
        return idProduk;
    }

    public long getIdVarianProduk() {
        return idVarianProduk;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public BigDecimal getHargaSatuan() {
        return hargaSatuan;
    }

    public int getStok() {
        return stok;
    }

    // Encapsulation: setter dengan validasi agar stok tetap valid (>= 0)
    public void setStok(int stok) {
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif!");
        }
        this.stok = stok;
    }
}
