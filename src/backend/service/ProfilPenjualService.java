package backend.service;

import backend.dao.IProfilPenjualDAO;
import backend.model.KategoriPenjual;
import backend.model.ProfilPenjual;
import java.util.List;

public class ProfilPenjualService implements IProfilPenjualAction {
    private final IProfilPenjualDAO dao;

    public ProfilPenjualService(IProfilPenjualDAO dao) {
        this.dao = dao;
    }

    @Override
    public ProfilPenjual loadProfil(long idUser) {
        return dao.getByUserId(idUser);
    }

    @Override
    public List<KategoriPenjual> loadKategori() {
        return dao.getAllKategoriPenjual();
    }

    @Override
    public boolean simpanProfil(ProfilPenjual profil) {
        return dao.simpanAtauUpdate(profil);
    }
}
