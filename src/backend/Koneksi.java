
package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class Koneksi {

    private static Connection koneksi;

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
