
package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
<<<<<<< HEAD
import java.sql.SQLException;
import java.sql.Statement;
=======
import java.sql.Statement;
import java.sql.SQLException;
>>>>>>> feat/manajemen-menu

public class Koneksi {

    private static Connection koneksi;
    private static String lastError = "";

<<<<<<< HEAD
    public static void bukaKoneksi() {
        try {
            if (koneksi == null || koneksi.isClosed()) {
                String url = "jdbc:mysql://localhost:3306/db_pbo_tugasakhir?useSSL=false&serverTimezone=Asia/Jakarta";
                String user = "root";
                String password = "pbo123";
                Class.forName("com.mysql.cj.jdbc.Driver");
                koneksi = DriverManager.getConnection(url, user, password);
                lastError = "";
            }
        } catch (ClassNotFoundException e) {
            lastError = "Driver MySQL tidak ditemukan!";
            koneksi = null;
        } catch (SQLException e) {
            lastError = "Koneksi ke database gagal: " + e.getMessage();
            koneksi = null;
        }
    }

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

    public static int insertQueryGetId(String query) {
        bukaKoneksi();
        if (koneksi == null) {
            return -1;
        }
        int result = -1;
        try (Statement stmt = koneksi.createStatement()) {
            stmt.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    result = rs.getInt(1);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            result = -1;
        }
        return result;
    }

    public static boolean executeQuery(String query) {
        bukaKoneksi();
        if (koneksi == null) {
            return false;
        }
        try (Statement stmt = koneksi.createStatement()) {
            stmt.executeUpdate(query);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static ResultSet selectQuery(String query) {
        bukaKoneksi();
        if (koneksi == null) {
            return null;
        }
        try {
            Statement stmt = koneksi.createStatement();
            return stmt.executeQuery(query);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Connection getConnection() {
        bukaKoneksi();
        return koneksi;
    }
}
=======
    // ===============================
    // KONEKSI DATABASE
    // ===============================
    public static void bukaKoneksi() {
        try {
            if (koneksi == null || koneksi.isClosed()) {

                String url = "jdbc:mysql://localhost:3306/db_pbo_go-kantin";
                String user = "root";
                String password = "pbo123";

                Class.forName("com.mysql.cj.jdbc.Driver");

                koneksi = DriverManager.getConnection(
                    url, user, password
                );

                System.out.println("Koneksi database berhasil!");
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Koneksi database gagal!");
            e.printStackTrace();
        }
    }

    // ===============================
    // INSERT, UPDATE, DELETE
    // ===============================
    public static boolean executeQuery(String query) {
        bukaKoneksi();

        if (koneksi == null) return false;

        try (Statement stmt = koneksi.createStatement()) {

            stmt.executeUpdate(query);
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ===============================
    // SELECT
    // ===============================
    public static ResultSet selectQuery(String query) {
        bukaKoneksi();

        if (koneksi == null) return null;

        try {
            Statement stmt = koneksi.createStatement();
            return stmt.executeQuery(query);

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // ===============================
    // INSERT + AMBIL ID OTOMATIS
    // ===============================
    public static int insertQueryGetId(String query) {
        bukaKoneksi();

        if (koneksi == null) return -1;

        try (Statement stmt = koneksi.createStatement()) {

            stmt.executeUpdate(
                query,
                Statement.RETURN_GENERATED_KEYS
            );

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

    // ===============================
    // GET CONNECTION
    // ===============================
    public static Connection getConnection() {
        bukaKoneksi();
        return koneksi;
    }
}
>>>>>>> feat/manajemen-menu
