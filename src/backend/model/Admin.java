package backend.model;

import java.sql.Timestamp;

public class Admin {
    private long idUser;
    private String username;
    private String email;
    private String password;
    private String nama;
    private String role;
    private String statusAkun;
    private Timestamp createdAt;

    public Admin() {
        this.statusAkun = "aktif";
    }

    public Admin(long idUser, String username, String email, String nama) {
        this.idUser = idUser;
        this.username = username;
        this.email = email;
        this.nama = nama;
        this.statusAkun = "aktif";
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
        if (username == null || !username.trim().matches("[a-zA-Z0-9._-]{3,50}")) {
            throw new IllegalArgumentException("Username hanya boleh huruf, angka, titik, underscore, atau strip (min. 3 karakter)!");
        }
        this.username = username.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = (email == null || email.trim().isEmpty()) ? null : email.trim();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public String getStatusAkun() {
        return statusAkun;
    }

    public void setStatusAkun(String statusAkun) {
        this.statusAkun = statusAkun;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
