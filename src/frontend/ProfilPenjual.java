package frontend;

import backend.dao.ProfilPenjualDAO;
import backend.model.*;
import backend.service.ProfilPenjualService;
import java.awt.*;
import java.util.List;
import javax.swing.*;

public class ProfilPenjual extends JPanel {
    private final Admin adminLogin;
    private final ProfilPenjualService service;

    private JTextField txtNamaUsaha, txtNoHp;
    private JTextArea txtAlamat;
    private JComboBox<KategoriPenjual> cmbKategori;
    private JLabel lblStatus, lblUsername;

    public ProfilPenjual(Admin adminLogin) {
        this.adminLogin = adminLogin;
        this.service = new ProfilPenjualService(new ProfilPenjualDAO());
        initUI();
        loadData();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitle = new JLabel("Profil Penjual / Stand Kantin");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(lblTitle, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        lblUsername = new JLabel(adminLogin.getUsername() + " (" + adminLogin.getEmail() + ")");
        txtNamaUsaha = new JTextField(25);
        cmbKategori = new JComboBox<>();
        txtNoHp = new JTextField(25);
        txtAlamat = new JTextArea(4, 25);
        txtAlamat.setLineWrap(true);
        lblStatus = new JLabel("-");
        lblStatus.setFont(new Font("SansSerif", Font.BOLD, 12));

        addRow(form, gbc, 0, "Akun Admin:", lblUsername);
        addRow(form, gbc, 1, "Nama Usaha:", txtNamaUsaha);
        addRow(form, gbc, 2, "Kategori Stand:", cmbKategori);
        addRow(form, gbc, 3, "No. HP:", txtNoHp);
        addRow(form, gbc, 4, "Alamat / Lokasi:", new JScrollPane(txtAlamat));
        addRow(form, gbc, 5, "Status Verifikasi:", lblStatus);

        add(form, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnReset = new JButton("Muat Ulang");
        JButton btnSimpan = new JButton("Simpan Perubahan");

        btnReset.addActionListener(e -> loadData());
        btnSimpan.addActionListener(e -> simpanData());

        btnPanel.add(btnReset);
        btnPanel.add(btnSimpan);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, Component comp) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.2;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1; gbc.weightx = 0.8;
        panel.add(comp, gbc);
    }

    private void loadData() {
        cmbKategori.removeAllItems();
        List<KategoriPenjual> kategoriList = service.loadKategori();
        for (KategoriPenjual k : kategoriList) {
            cmbKategori.addItem(k);
        }

        backend.model.ProfilPenjual profil = service.loadProfil(adminLogin.getIdUser());
        if (profil != null) {
            txtNamaUsaha.setText(profil.getNamaUsaha());
            txtNoHp.setText(profil.getNoHp());
            txtAlamat.setText(profil.getAlamat());
            lblStatus.setText(profil.getStatusVerifikasi());

            if (profil.getIdKategoriPenjual() != null) {
                for (int i = 0; i < cmbKategori.getItemCount(); i++) {
                    if (cmbKategori.getItemAt(i).getIdKategoriPenjual() == profil.getIdKategoriPenjual()) {
                        cmbKategori.setSelectedIndex(i);
                        break;
                    }
                }
            }
        } else {
            lblStatus.setText("BELUM MENGISI PROFIL");
        }
    }

    private void simpanData() {
        try {
            backend.model.ProfilPenjual profil = new backend.model.ProfilPenjual();
            profil.setIdUser(adminLogin.getIdUser());
            profil.setNamaUsaha(txtNamaUsaha.getText());
            profil.setNoHp(txtNoHp.getText());
            profil.setAlamat(txtAlamat.getText());

            KategoriPenjual selectedKat = (KategoriPenjual) cmbKategori.getSelectedItem();
            if (selectedKat != null) {
                profil.setIdKategoriPenjual(selectedKat.getIdKategoriPenjual());
            }

            if (service.simpanProfil(profil)) {
                JOptionPane.showMessageDialog(this, "Profil penjual berhasil disimpan!");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan profil.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        }
    }
}
