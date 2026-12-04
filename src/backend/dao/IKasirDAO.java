package backend.dao;

import backend.model.ItemNotaPOS;
import backend.model.MenuKasir;
import java.util.List;

/**
 * Konsep PBO - Abstraction:
 * Interface ini mendefinisikan kontrak operasi akses data kasir
 * tanpa memaparkan detail implementasi query SQL-nya.
 */
public interface IKasirDAO {
    List<MenuKasir> getDaftarMenuKasir();
    boolean kurangiStokTransaksi(List<ItemNotaPOS> items);
}
