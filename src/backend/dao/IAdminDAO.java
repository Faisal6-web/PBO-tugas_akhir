package backend.dao;

import backend.model.Admin;

public interface IAdminDAO {
    Admin getById(long idUser);
    boolean updateDataAkun(long idUser, String username, String email);
    boolean cekPassword(long idUser, String passwordSaatIni);
    boolean updatePassword(long idUser, String passwordBaru);
}
