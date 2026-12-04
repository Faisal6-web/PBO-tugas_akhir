package backend;

import java.util.ArrayList;
import java.util.List;

public class Sesi {
    private static Sesi instance;

    // Nilai default sementara agar AntrianPesananPanel bisa diuji langsung tanpa FrmLogin
    private int idUser = 1;
    private int idProfilPenjual = 1;
    private String username = "penjual";
    private List<String> roles = new ArrayList<>();

    private Sesi() {
        roles.add("penjual");
    }

    public static Sesi getInstance() {
        if (instance == null) {
            instance = new Sesi();
        }
        return instance;
    }

    public void setSesi(int idUser, int idProfilPenjual, String username, List<String> roles) {
        this.idUser = idUser;
        this.idProfilPenjual = idProfilPenjual;
        this.username = username;
        this.roles = (roles != null) ? roles : new ArrayList<>();
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public int getIdProfilPenjual() {
        return idProfilPenjual;
    }

    public void setIdProfilPenjual(int idProfilPenjual) {
        this.idProfilPenjual = idProfilPenjual;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public void bersihkan() {
        this.idUser = 0;
        this.idProfilPenjual = 0;
        this.username = "";
        this.roles.clear();
    }
}