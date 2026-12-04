package backend.model;

import java.math.BigDecimal;

/**
 * Konsep PBO - Composition & Encapsulation:
 * Class ini membungkus (has-a) objek MenuKasir bersama jumlah pembeliannya (qty)
 * serta menghitung subtotal secara mandiri melalui method getSubtotal().
 */
public class ItemNotaPOS {

    // Composition (has-a): ItemNotaPOS memiliki objek MenuKasir
    private final MenuKasir menu;
    // Encapsulation: atribut qty bersifat private
    private int qty;

    public ItemNotaPOS(MenuKasir menu, int qty) {
        this.menu = menu;
        this.qty = qty;
    }

    public MenuKasir getMenu() {
        return menu;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public BigDecimal getSubtotal() {
        return menu.getHargaSatuan().multiply(BigDecimal.valueOf(qty));
    }
}
