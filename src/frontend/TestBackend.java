package frontend;

import backend.Koneksi;
import backend.dao.KasirDAO;
import backend.model.MenuKasir;
import backend.service.KasirService;
import java.util.List;

public class TestBackend {

    public static void main(String[] args) {
        System.out.println("=== TEST BACKEND KASIR POS ===");
        KasirService service = new KasirService(new KasirDAO());
        List<MenuKasir> menu = service.loadMenuKasir();
        System.out.println("Jumlah menu tersedia: " + menu.size());
        if (Koneksi.isTerkoneksi()) {
            System.out.println("[OK] Koneksi MySQL aktif.");
        } else {
            System.out.println("[INFO] Mode sample menu (" + Koneksi.getLastError() + ")");
        }
    }
}
