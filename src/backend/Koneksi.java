package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Koneksi {

    private static Connection koneksi;
    private static String lastError = "";

    // KONEKSI DATABASE
    public static void bukaKoneksi() {
        try {
            if (koneksi == null || koneksi.isClosed()) {

                String url = "jdbc:mysql://localhost:3306/db_pbo_tugasakhir?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
                String user = "root";
                String password = "pbo123";

                Class.forName("com.mysql.cj.jdbc.Driver");
                koneksi = DriverManager.getConnection(url, user, password);

                lastError = "";
                System.out.println("Koneksi database berhasil!");
            }

        } catch (ClassNotFoundException e) {
            lastError = "Driver MySQL tidak ditemukan!";
            koneksi = null;
            e.printStackTrace();

        } catch (SQLException e) {
            lastError = "Koneksi ke database gagal: " + e.getMessage();
            koneksi = null;
            e.printStackTrace();
        }
    }

    // CEK KONEKSI
    public static boolean isTerkoneksi() {
        bukaKoneksi();

        try {
            return koneksi != null && !koneksi.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    public static String getLastError() {
        return lastError;
    }

    // INSERT + AMBIL ID
    public static int insertQueryGetId(String query) {
        bukaKoneksi();

        if (koneksi == null) {
            return -1;
        }

        try (Statement stmt = koneksi.createStatement()) {

            stmt.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    // INSERT, UPDATE, DELETE
    public static boolean executeQuery(String query) {
        bukaKoneksi();

        if (koneksi == null) {
            return false;
        }

        try (Statement stmt = koneksi.createStatement()) {
            stmt.executeUpdate(query);
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // SELECT
    public static ResultSet selectQuery(String query) {
        bukaKoneksi();

        if (koneksi == null) {
            return null;
        }

        try {
            Statement stmt = koneksi.createStatement();
            return stmt.executeQuery(query);

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // GET CONNECTION
    public static Connection getConnection() {
        bukaKoneksi();
        return koneksi;
    }

    public static Connection getKoneksi() {
        return getConnection();
    }
}