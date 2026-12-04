package backend.service;

import backend.Koneksi;
import backend.dao.IKasirDAO;
import backend.model.ItemNotaPOS;
import backend.model.MenuKasir;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Konsep PBO - Separation of Concerns & Dependency Injection:
 * Memisahkan logika bisnis/validasi transaksi dari layer UI dan DAO.
 * Bergantung pada abstraksi IKasirDAO (bukan implementasi langsung)
 * sehingga mudah diganti atau diuji (loose coupling).
 */
public class KasirService {

    // Abstraction & Dependency Inversion: bergantung pada interface IKasirDAO, bukan class konkret
    private final IKasirDAO dao;

    // Dependency Injection melalui konstruktor
    public KasirService(IKasirDAO dao) {
        this.dao = dao;
    }

    public List<MenuKasir> loadMenuKasir() {
        List<MenuKasir> list = dao.getDaftarMenuKasir();
        if (list.isEmpty()) {
            return createSampleMenu();
        }
        return list;
    }

    public boolean prosesTransaksi(List<ItemNotaPOS> items, String metodeBayar, BigDecimal uangDiterima) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Nota POS masih kosong!");
        }

        BigDecimal total = BigDecimal.ZERO;
        for (ItemNotaPOS item : items) {
            if (item.getQty() <= 0) {
                throw new IllegalArgumentException("Jumlah item tidak valid!");
            }
            if (item.getQty() > item.getMenu().getStok()) {
                throw new IllegalArgumentException("Stok \"" + item.getMenu().getNamaMenu() + "\" tidak mencukupi!");
            }
            total = total.add(item.getSubtotal());
        }

        if ("Tunai (Cash)".equals(metodeBayar) && uangDiterima.compareTo(total) < 0) {
            throw new IllegalArgumentException("Uang diterima kurang dari total belanja!");
        }

        if (Koneksi.isTerkoneksi() && !dao.getDaftarMenuKasir().isEmpty()) {
            boolean ok = dao.kurangiStokTransaksi(items);
            if (!ok) {
                throw new IllegalStateException("Gagal memperbarui stok di database!");
            }
        }

        for (ItemNotaPOS item : items) {
            item.getMenu().setStok(item.getMenu().getStok() - item.getQty());
        }
        return true;
    }

    private List<MenuKasir> createSampleMenu() {
        List<MenuKasir> sample = new ArrayList<>();
        sample.add(new MenuKasir(1, 1, "Nasi Goreng Spesial", "Makanan", BigDecimal.valueOf(15000), 47));
        sample.add(new MenuKasir(2, 2, "Mie Ayam Bakso", "Makanan", BigDecimal.valueOf(13000), 49));
        sample.add(new MenuKasir(3, 3, "Ayam Geprek", "Makanan", BigDecimal.valueOf(14000), 40));
        sample.add(new MenuKasir(4, 4, "Soto Ayam", "Makanan", BigDecimal.valueOf(12000), 30));
        sample.add(new MenuKasir(5, 5, "Tahu Isi Pedas", "Makanan", BigDecimal.valueOf(9000), 40));
        sample.add(new MenuKasir(6, 6, "Es Teh Manis", "Minuman", BigDecimal.valueOf(4000), 100));
        sample.add(new MenuKasir(7, 7, "Kopi Susu", "Minuman", BigDecimal.valueOf(8000), 60));
        sample.add(new MenuKasir(8, 8, "Air Mineral", "Minuman", BigDecimal.valueOf(4000), 100));
        sample.add(new MenuKasir(9, 9, "Jus Jeruk", "Minuman", BigDecimal.valueOf(8000), 40));
        sample.add(new MenuKasir(10, 10, "Keju Goreng Madu", "Snack", BigDecimal.valueOf(14000), 30));
        sample.add(new MenuKasir(11, 11, "Pisang Goreng", "Snack", BigDecimal.valueOf(5000), 50));
        sample.add(new MenuKasir(12, 12, "Oreo Soft Cake", "Snack", BigDecimal.valueOf(3000), 40));
        return sample;
    }
}
