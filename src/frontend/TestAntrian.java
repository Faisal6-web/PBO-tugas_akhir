package frontend;

import backend.*;

public class TestAntrian {
    public static void main(String[] args) throws Exception {
        int idProfil = 1;   // sesuaikan dengan id_profil_penjual di databasemu
        PesananDAO dao = new PesananDAO();

        for (Pesanan p : dao.ambilAktif(idProfil)) {
            System.out.println(p + " | ambil: " + p.getSlot() + " | " + p.getLabelPembayaran()
                    + " | tombol: " + p.getLabelTombolUtama());
        }

        // Uji ubah status: ganti id transaksi dan aksi sesuai data ujimu
        // System.out.println(new PesananService().ubahStatus(idProfil, 1, "konfirmasi", 1));
    }
}