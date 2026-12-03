package backend.dao;

import backend.model.ItemNotaPOS;
import backend.model.MenuKasir;
import java.util.List;

public interface IKasirDAO {
    List<MenuKasir> getDaftarMenuKasir();
    boolean kurangiStokTransaksi(List<ItemNotaPOS> items);
}
