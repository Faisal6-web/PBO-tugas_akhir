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
}