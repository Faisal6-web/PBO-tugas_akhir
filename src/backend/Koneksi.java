package backend;

import java.sql.*;
public class Koneksi {
    private static Connection koneksi;

    public static void bukaKoneksi() {
        if (koneksi == null) {
            try {
                String url = "jdbc:mariadb://localhost:3306/db_pbo_tugasakhir";
                String user = "root";
                String password = "pbo123";

                Class.forName("org.mariadb.jdbc.Driver");
                koneksi = DriverManager.getConnection(url, user, password);

                System.out.println("Koneksi database berhasil!");

            } catch (ClassNotFoundException e) {
                System.out.println("Driver MySQL tidak ditemukan!");
                e.printStackTrace();

            } catch (SQLException e) {
                System.out.println("Koneksi ke database gagal!");
                e.printStackTrace();
            }
        }
    }

    public static int insertQueryGetId(String query) {
        bukaKoneksi();

        if (koneksi == null) return -1;

        int result = -1;

        try {
            Statement stmt = koneksi.createStatement();
            stmt.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                result = rs.getInt(1);
            }

            rs.close();
            stmt.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public static boolean executeQuery(String query) {
        bukaKoneksi();

        if (koneksi == null) return false;

        boolean result = false;

        try {
            Statement stmt = koneksi.createStatement();
            stmt.executeUpdate(query);

            result = true;
            stmt.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public static ResultSet selectQuery(String query) {
        bukaKoneksi();

        if (koneksi == null) return null;

        ResultSet rs = null;

        try {
            Statement stmt = koneksi.createStatement();
            rs = stmt.executeQuery(query);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rs;
    }
    public static Connection getConnection() {
    bukaKoneksi();
    return koneksi;
}
}
