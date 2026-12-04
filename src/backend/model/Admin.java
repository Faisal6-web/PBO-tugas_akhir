package backend.model;

/**
 * Konsep PBO - Encapsulation:
 * Seluruh atribut dibuat private agar tidak bisa diubah sembarangan dari luar class.
 */
public class Admin {

    // Encapsulation: data disembunyikan dengan modifier private
    private long idUser;
    private String username;
    private String email;
    private String nama;
    private String role;

    public Admin() {
    }

    public Admin(long idUser, String username, String email, String nama) {
        this.idUser = idUser;
        this.username = username;
        this.email = email;
        this.nama = nama;
    }

    public long getIdUser() {
        return idUser;
    }

    public void setIdUser(long idUser) {
        this.idUser = idUser;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
