package backend.dao;

import java.util.List;
import backend.model.ProfilPenjual;
import backend.model.KategoriPenjual;

public interface IProfilPenjualDAO {
    ProfilPenjual getByUserId(long idUser);
    List<KategoriPenjual> getAllKategoriPenjual();
    boolean simpanAtauUpdate(ProfilPenjual profil);
}
