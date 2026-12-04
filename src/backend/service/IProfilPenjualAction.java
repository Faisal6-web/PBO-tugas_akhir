package backend.service;

import backend.model.KategoriPenjual;
import backend.model.ProfilPenjual;
import java.util.List;

public interface IProfilPenjualAction {
    ProfilPenjual loadProfil(long idUser);
    List<KategoriPenjual> loadKategori();
    boolean simpanProfil(ProfilPenjual profil);
}
