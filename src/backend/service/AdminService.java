package backend.service;

import backend.dao.IAdminDAO;
import backend.model.Admin;

public class AdminService {
    private final IAdminDAO dao;

    public AdminService(IAdminDAO dao) {
        this.dao = dao;
    }

    public Admin loadAkun(long idUser) {
        return dao.getById(idUser);
    }

    public boolean simpanDataAkun(long idUser, String username, String email) {
        if (username == null || !username.trim().matches("[a-zA-Z0-9._-]{3,50}")) {
            throw new IllegalArgumentException("Username hanya boleh huruf, angka, titik, underscore, atau strip (min. 3 karakter)!");
        }
        String cleanEmail = (email == null || email.trim().isEmpty()) ? null : email.trim();
        return dao.updateDataAkun(idUser, username.trim(), cleanEmail);
    }

    public boolean gantiPassword(long idUser, String passSaatIni, String passBaru, String konfirmasi) {
        if (passSaatIni == null || passSaatIni.isEmpty()) {
            throw new IllegalArgumentException("Password saat ini wajib diisi!");
        }
        if (passBaru == null || passBaru.length() < 8) {
            throw new IllegalArgumentException("Password baru minimal 8 karakter!");
        }
        if (!passBaru.equals(konfirmasi)) {
            throw new IllegalArgumentException("Konfirmasi password baru tidak cocok!");
        }
        if (!dao.cekPassword(idUser, passSaatIni)) {
            throw new IllegalArgumentException("Password saat ini tidak sesuai!");
        }
        return dao.updatePassword(idUser, passBaru);
    }
}
