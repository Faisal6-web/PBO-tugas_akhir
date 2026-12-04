package backend;

public class DashboardData {
    // Kartu 1: Total Pendapatan Hari Ini
    private double totalPendapatanHariIni;

    // Kartu 2: Total Transaksi Selesai Hari Ini
    private int totalTransaksiSelesai;
    private int transaksiQris;
    private int transaksiTunai;

    // Kartu 3: Total Katalog Menu Aktif
    private int totalMenuAktif;
    private int jumlahMenuMakanan;
    private int jumlahMenuMinuman;
    private int jumlahMenuSnack;

    // Kartu Rincian per Kategori (Makanan, Minuman, Snack)
    private int makananTerjual;
    private int makananSisaStok;
    private double makananSubOmzet;

    private int minumanTerjual;
    private int minumanSisaStok;
    private double minumanSubOmzet;

    private int snackTerjual;
    private int snackSisaStok;
    private double snackSubOmzet;

    // Getter & Setter
    public double getTotalPendapatanHariIni() { return totalPendapatanHariIni; }
    public void setTotalPendapatanHariIni(double totalPendapatanHariIni) { this.totalPendapatanHariIni = totalPendapatanHariIni; }

    public int getTotalTransaksiSelesai() { return totalTransaksiSelesai; }
    public void setTotalTransaksiSelesai(int totalTransaksiSelesai) { this.totalTransaksiSelesai = totalTransaksiSelesai; }

    public int getTransaksiQris() { return transaksiQris; }
    public void setTransaksiQris(int transaksiQris) { this.transaksiQris = transaksiQris; }

    public int getTransaksiTunai() { return transaksiTunai; }
    public void setTransaksiTunai(int transaksiTunai) { this.transaksiTunai = transaksiTunai; }

    public int getTotalMenuAktif() { return totalMenuAktif; }
    public void setTotalMenuAktif(int totalMenuAktif) { this.totalMenuAktif = totalMenuAktif; }

    public int getJumlahMenuMakanan() { return jumlahMenuMakanan; }
    public void setJumlahMenuMakanan(int jumlahMenuMakanan) { this.jumlahMenuMakanan = jumlahMenuMakanan; }

    public int getJumlahMenuMinuman() { return jumlahMenuMinuman; }
    public void setJumlahMenuMinuman(int jumlahMenuMinuman) { this.jumlahMenuMinuman = jumlahMenuMinuman; }

    public int getJumlahMenuSnack() { return jumlahMenuSnack; }
    public void setJumlahMenuSnack(int jumlahMenuSnack) { this.jumlahMenuSnack = jumlahMenuSnack; }

    public int getMakananTerjual() { return makananTerjual; }
    public void setMakananTerjual(int makananTerjual) { this.makananTerjual = makananTerjual; }

    public int getMakananSisaStok() { return makananSisaStok; }
    public void setMakananSisaStok(int makananSisaStok) { this.makananSisaStok = makananSisaStok; }

    public double getMakananSubOmzet() { return makananSubOmzet; }
    public void setMakananSubOmzet(double makananSubOmzet) { this.makananSubOmzet = makananSubOmzet; }

    public int getMinumanTerjual() { return minumanTerjual; }
    public void setMinumanTerjual(int minumanTerjual) { this.minumanTerjual = minumanTerjual; }

    public int getMinumanSisaStok() { return minumanSisaStok; }
    public void setMinumanSisaStok(int minumanSisaStok) { this.minumanSisaStok = minumanSisaStok; }

    public double getMinumanSubOmzet() { return minumanSubOmzet; }
    public void setMinumanSubOmzet(double minumanSubOmzet) { this.minumanSubOmzet = minumanSubOmzet; }

    public int getSnackTerjual() { return snackTerjual; }
    public void setSnackTerjual(int snackTerjual) { this.snackTerjual = snackTerjual; }

    public int getSnackSisaStok() { return snackSisaStok; }
    public void setSnackSisaStok(int snackSisaStok) { this.snackSisaStok = snackSisaStok; }

    public double getSnackSubOmzet() { return snackSubOmzet; }
    public void setSnackSubOmzet(double snackSubOmzet) { this.snackSubOmzet = snackSubOmzet; }
}