package backend.dao;

import backend.Koneksi;
import backend.model.KategoriPenjual;
import backend.model.ProfilPenjual;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProfilPenjualDAO implements IProfilPenjualDAO {

    @Override
    public ProfilPenjual getByUserId(long idUser) {
        Connection conn = Koneksi.getConnection();
        if (conn == null) return null;

        String sql = "SELECT * FROM profil_penjual WHERE id_user = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idUser);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ProfilPenjual p = new ProfilPenjual();
                    p.setIdProfilPenjual(rs.getLong("id_profil_penjual"));
                    p.setIdUser(rs.getLong("id_user"));
                    p.setNamaUsaha(rs.getString("nama_usaha"));
                    long idKat = rs.getLong("id_kategori_penjual");
                    p.setIdKategoriPenjual(rs.wasNull() ? null : idKat);
                    p.setNoHp(rs.getString("no_hp"));
                    p.setAlamat(rs.getString("alamat"));
                    long disetujui = rs.getLong("disetujui_oleh");
                    p.setDisetujuiOleh(rs.wasNull() ? null : disetujui);
                    p.setTglKonfirmasi(rs.getTimestamp("tgl_konfirmasi"));
                    p.setCatatanPenolakan(rs.getString("catatan_penolakan"));
                    return p;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<KategoriPenjual> getAllKategoriPenjual() {
        List<KategoriPenjual> list = new ArrayList<>();
        Connection conn = Koneksi.getConnection();
        if (conn == null) return list;

        String sql = "SELECT id_kategori_penjual, nama_kategori FROM kategori_penjual ORDER BY nama_kategori ASC";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new KategoriPenjual(
                    rs.getLong("id_kategori_penjual"),
                    rs.getString("nama_kategori")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean simpanAtauUpdate(ProfilPenjual profil) {
        Connection conn = Koneksi.getConnection();
        if (conn == null) return false;

        boolean sudahAda = (getByUserId(profil.getIdUser()) != null);
        String sql = sudahAda
            ? "UPDATE profil_penjual SET nama_usaha = ?, id_kategori_penjual = ?, no_hp = ?, alamat = ? WHERE id_user = ?"
            : "INSERT INTO profil_penjual (nama_usaha, id_kategori_penjual, no_hp, alamat, id_user) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, profil.getNamaUsaha());
            if (profil.getIdKategoriPenjual() != null) {
                ps.setLong(2, profil.getIdKategoriPenjual());
            } else {
                ps.setNull(2, Types.BIGINT);
            }
            ps.setString(3, profil.getNoHp());
            ps.setString(4, profil.getAlamat());
            ps.setLong(5, profil.getIdUser());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
