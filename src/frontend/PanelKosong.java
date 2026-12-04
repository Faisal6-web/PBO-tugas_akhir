package frontend;

public class PanelKosong extends javax.swing.JPanel implements ModulPanel {
    public PanelKosong(String judul) {
        setLayout(new java.awt.GridBagLayout());
        add(new javax.swing.JLabel(judul + " (belum dipasang)"));
    }

    @Override
    public void setPengendali(DashboardPengendali pengendali) {
    }

    @Override
    public void saatDitampilkan() {
    }
}