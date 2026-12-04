package backend.dao;

import backend.Koneksi;
import backend.model.Admin;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class AdminDAO implements IAdminDAO {
    private String lastError = "";

    public String getLastError() {
        return lastError;
    }

    @Override
    public Admin getById(long idUser) {
        Connection conn = Koneksi.getConnection();
        if (conn == null) return null;

        String sql = "SELECT u.id_user, u.username, u.email, u.status_akun, u.created_at, r.nama_role " +
                     "FROM users u " +
                     "LEFT JOIN user_roles ur ON u.id_user = ur.id_user " +
                     "LEFT JOIN roles r ON ur.id_role = r.id_role " +
                     "WHERE u.id_user = ? LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idUser);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Admin a = new Admin();
                    a.setIdUser(rs.getLong("id_user"));
                    a.setUsername(rs.getString("username"));
                    a.setEmail(rs.getString("email"));
                    a.setNama(rs.getString("username"));
                    a.setStatusAkun(rs.getString("status_akun"));
                    a.setCreatedAt(rs.getTimestamp("created_at"));
                    String role = rs.getString("nama_role");
                    a.setRole(role != null ? role : "penjual");
                    return a;
                }
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean updateDataAkun(long idUser, String username, String email) {
        Connection conn = Koneksi.getConnection();
        if (conn == null) {
            lastError = Koneksi.getLastError();
            return false;
        }

        boolean sudahAda = (getById(idUser) != null);
        String sql = sudahAda
            ? "UPDATE users SET username = ?, email = ? WHERE id_user = ?"
            : "INSERT INTO users (username, email, id_user, password_hash, status_akun) VALUES (?, ?, ?, '12345678', 'aktif')";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            if (email == null || email.isBlank()) {
                ps.setNull(2, Types.VARCHAR);
            } else {
                ps.setString(2, email);
            }
            ps.setLong(3, idUser);
            lastError = "";
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            lastError = e.getMessage();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean cekPassword(long idUser, String passwordSaatIni) {
        Connection conn = Koneksi.getConnection();
        if (conn == null) return false;

        String sql = "SELECT 1 FROM users WHERE id_user = ? AND password_hash = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idUser);
            ps.setString(2, passwordSaatIni);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            lastError = e.getMessage();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updatePassword(long idUser, String passwordBaru) {
        Connection conn = Koneksi.getConnection();
        if (conn == null) return false;

        String sql = "UPDATE users SET password_hash = ? WHERE id_user = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, passwordBaru);
            ps.setLong(2, idUser);
            lastError = "";
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            lastError = e.getMessage();
            e.printStackTrace();
            return false;
        }
    }
}
