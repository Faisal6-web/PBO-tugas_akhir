package backend.model;

import java.math.BigDecimal;

public class ItemNotaPOS {
    private final MenuKasir menu;
    private int qty;

    public ItemNotaPOS(MenuKasir menu, int qty) {
        this.menu = menu;
        this.qty = qty;
    }

    public MenuKasir getMenu() { return menu; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }

    public BigDecimal getSubtotal() {
        return menu.getHargaSatuan().multiply(BigDecimal.valueOf(qty));
    }
}
