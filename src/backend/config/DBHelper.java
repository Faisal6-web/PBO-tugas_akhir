/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend.config;

/**
 *
 * @author SARANA
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Helper koneksi JDBC ke db_pbo_tugasakhir (XAMPP MySQL/MariaDB).
 * Sesuaikan URL / USER / PASS dengan konfigurasi lokal.
 */
public class DBHelper {

    private static final String URL =
        "jdbc:mysql://localhost:3306/db_pbo_go-kantin"
        + "?useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true";

    private static final String USER = "root";
    private static final String PASS = "pbo123";   // XAMPP default kosong

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                "Driver MySQL tidak ditemukan. Tambahkan mysql-connector-j ke Libraries.", e);
        }
    }

    /** Return koneksi baru. Caller wajib close() via try-with-resources. */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /** Test koneksi cepat (opsional, untuk debugging). */
    public static void main(String[] args) {
        try (Connection c = getConnection()) {
            System.out.println("Koneksi OK: " + c.getMetaData().getURL());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
