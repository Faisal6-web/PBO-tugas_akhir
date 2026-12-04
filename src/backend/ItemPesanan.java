package backend;

public class ItemPesanan {

    private int qty;
    private String namaProduk;
    private String namaVarian;
    private double hargaSatuan;

    public ItemPesanan() {
    }

    public ItemPesanan(int qty, String namaProduk, String namaVarian, double hargaSatuan) {
        this.qty = qty;
        this.namaProduk = namaProduk;
        this.namaVarian = namaVarian;
        this.hargaSatuan = hargaSatuan;
    }

    // getter & setter ...
    // varian "Reguler" tidak ditampilkan, sama seperti aplikasi asli
    public String getNamaTampil() {
        return namaVarian.equalsIgnoreCase("reguler") ? namaProduk : namaProduk + " - " + namaVarian;
    }

    public double getSubtotal() {
        return qty * hargaSatuan;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public String getNamaVarian() {
        return namaVarian;
    }

    public void setNamaVarian(String namaVarian) {
        this.namaVarian = namaVarian;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(double hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
    }
}
