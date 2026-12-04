package backend;

import java.util.ArrayList;

public class Pesanan {

    private int id;
    private String kodeTransaksi;
    private int nomorAntrian;
    private StatusPesanan status;
    private String slot = "Segera";
    private String metode = "tunai";        // "tunai" atau "qris"
    private String statusBayar = "pending";
    private String namaPembeli;
    private String kontak;
    private String waktu;                   // "HH:mm"
    private double total;
    private String catatan = "";
    private ArrayList<ItemPesanan> items = new ArrayList<>();

    public Pesanan() {
    }

    public Pesanan(int id, String kodeTransaksi, StatusPesanan status) {
        this.id = id;
        this.kodeTransaksi = kodeTransaksi;
        this.status = status;
    }

    // getter & setter ...
    public void tambahItem(ItemPesanan item) {
        items.add(item);
    }

    public boolean isQris() {
        return metode.equals("qris");
    }

    public String getLabelAntrian() {
        return String.format("A-%03d", nomorAntrian);
    }

    // Catatan mentah dari DB: "[Ambil 12.00-12.30] tanpa pedas" dipecah jadi slot + catatan
    public void setCatatanMentah(String mentah) {
        slot = "Segera";
        catatan = (mentah == null) ? "" : mentah;
        if (catatan.startsWith("[Ambil ")) {
            int akhir = catatan.indexOf(']');
            if (akhir > 0) {
                slot = catatan.substring(7, akhir);
                catatan = catatan.substring(akhir + 1).trim();
            }
        }
    }

    public String getLabelPembayaran() {
        if (isQris()) {
            switch (statusBayar) {
                case "dibayar":
                    return "QRIS - Terverifikasi";
                case "dikembalikan":
                    return "QRIS - Perlu dikembalikan";
                case "dibatalkan":
                    return "QRIS - Dibatalkan";
                default:
                    return "QRIS - Menunggu verifikasi";
            }
        }
        switch (statusBayar) {
            case "dibayar":
                return "Tunai - Lunas";
            case "dibatalkan":
            case "dikembalikan":
                return "Tunai - Dibatalkan";
            default:
                return "Tunai - Bayar saat ambil";
        }
    }

    // Label tombol utama di panel. null = tidak ada aksi (selesai/dibatalkan)
    public String getLabelTombolUtama() {
        switch (status) {
            case MENUNGGU_PEMBAYARAN:
                return isQris() ? "Verifikasi Pembayaran QRIS" : "Terima Pesanan";
            case DIBAYAR:
                return "Mulai Siapkan Makanan";
            case DIPROSES:
                return "Tandai Siap Ambil";
            case SIAP_DIAMBIL:
                return isQris() ? "Serahkan & Selesai" : "Terima Tunai & Selesai";
            default:
                return null;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKodeTransaksi() {
        return kodeTransaksi;
    }

    public void setKodeTransaksi(String kodeTransaksi) {
        this.kodeTransaksi = kodeTransaksi;
    }

    public int getNomorAntrian() {
        return nomorAntrian;
    }

    public void setNomorAntrian(int nomorAntrian) {
        this.nomorAntrian = nomorAntrian;
    }

    public StatusPesanan getStatus() {
        return status;
    }

    public void setStatus(StatusPesanan status) {
        this.status = status;
    }

    public String getSlot() {
        return slot;
    }

    public void setSlot(String slot) {
        this.slot = slot;
    }

    public String getMetode() {
        return metode;
    }

    public void setMetode(String metode) {
        this.metode = metode;
    }

    public String getStatusBayar() {
        return statusBayar;
    }

    public void setStatusBayar(String statusBayar) {
        this.statusBayar = statusBayar;
    }

    public String getNamaPembeli() {
        return namaPembeli;
    }

    public void setNamaPembeli(String namaPembeli) {
        this.namaPembeli = namaPembeli;
    }

    public String getKontak() {
        return kontak;
    }

    public void setKontak(String kontak) {
        this.kontak = kontak;
    }

    public String getWaktu() {
        return waktu;
    }

    public void setWaktu(String waktu) {
        this.waktu = waktu;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public ArrayList<ItemPesanan> getItems() {
        return items;
    }

    public void setItems(ArrayList<ItemPesanan> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        return getLabelAntrian() + " #" + kodeTransaksi + " [" + status.getLabel() + "]";
    }
}
