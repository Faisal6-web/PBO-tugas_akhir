package frontend;

import backend.*;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Locale;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class AntrianPesananPanel extends javax.swing.JFrame implements ModulPanel {

    private final PesananDAO dao = new PesananDAO();
    private final PesananService service = new PesananService();
    private ArrayList<Pesanan> semuaPesanan = new ArrayList<>();
    private ArrayList<Pesanan> tampil = new ArrayList<>();
    private StatusPesanan filterStatus = null;
    private boolean sedangMengisiCombo = false;
    private DashboardPengendali pengendali;

    public AntrianPesananPanel() {
        initComponents();
        siapkanTabel();
        btnFilterSemua.setSelected(true);
        cmbSlot.addActionListener(e -> {
            if (!sedangMengisiCombo) {
                terapkanFilter();
            }
        });
        muatData();
    }

    private void siapkanTabel() {
        String[] kolom = {"Antrian", "Kode", "Status", "Ambil", "Pembayaran", "Pembeli", "Waktu", "Total"};
        tblAntrian.setModel(new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int baris, int kolom) {
                return false;
            }
        });
        tblAntrian.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblAntrian.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanDetail();
            }
        });
    }
   

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        lblJudul = new javax.swing.JLabel();
        btnFilterSemua = new javax.swing.JToggleButton();
        btnFilterMenunggu = new javax.swing.JToggleButton();
        btnFilterDiterima = new javax.swing.JToggleButton();
        BtnFilterDibuat = new javax.swing.JToggleButton();
        btnFilterSiap = new javax.swing.JToggleButton();
        cmbSlot = new javax.swing.JComboBox<>();
        lblJumlah = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAntrian = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtDetail = new javax.swing.JTextArea();
        btnAksiUtama = new javax.swing.JButton();
        btnBatalkan = new javax.swing.JButton();
        btnMuatUlang = new javax.swing.JButton();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblJudul.setText("Manajemen Antrean Digital & Pesanan Masuk");

        buttonGroup1.add(btnFilterSemua);
        btnFilterSemua.setText("Semua");
        btnFilterSemua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFilterSemuaActionPerformed(evt);
            }
        });

        buttonGroup1.add(btnFilterMenunggu);
        btnFilterMenunggu.setText("Menunggu");
        btnFilterMenunggu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFilterMenungguActionPerformed(evt);
            }
        });

        buttonGroup1.add(btnFilterDiterima);
        btnFilterDiterima.setText("Diterima");
        btnFilterDiterima.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFilterDiterimaActionPerformed(evt);
            }
        });

        buttonGroup1.add(BtnFilterDibuat);
        BtnFilterDibuat.setText("Dibuat");
        BtnFilterDibuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnFilterDibuatActionPerformed(evt);
            }
        });

        buttonGroup1.add(btnFilterSiap);
        btnFilterSiap.setText("Siap Ambil");
        btnFilterSiap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFilterSiapActionPerformed(evt);
            }
        });

        lblJumlah.setText("jLabel1");

        tblAntrian.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblAntrian);

        txtDetail.setEditable(false);
        txtDetail.setColumns(20);
        txtDetail.setRows(5);
        jScrollPane3.setViewportView(txtDetail);

        btnAksiUtama.setText("Pilih Pesanan");
        btnAksiUtama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAksiUtamaActionPerformed(evt);
            }
        });

        btnBatalkan.setText("Batalkan");
        btnBatalkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalkanActionPerformed(evt);
            }
        });

        btnMuatUlang.setText("Muat Ulang");
        btnMuatUlang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMuatUlangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnFilterSemua)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnFilterMenunggu)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnFilterDiterima)
                                .addGap(18, 18, 18)
                                .addComponent(BtnFilterDibuat)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnFilterSiap))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblJudul)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(cmbSlot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(lblJumlah)))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(btnAksiUtama)
                        .addGap(84, 84, 84)
                        .addComponent(btnBatalkan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 79, Short.MAX_VALUE)
                        .addComponent(btnMuatUlang)
                        .addGap(54, 54, 54)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblJudul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnFilterSemua)
                    .addComponent(btnFilterMenunggu)
                    .addComponent(btnFilterDiterima)
                    .addComponent(BtnFilterDibuat)
                    .addComponent(btnFilterSiap))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbSlot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblJumlah))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAksiUtama)
                    .addComponent(btnBatalkan)
                    .addComponent(btnMuatUlang))
                .addGap(64, 64, 64))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnFilterSemuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterSemuaActionPerformed
        if (btnFilterSemua.isSelected()) {
            filterStatus = null;
            terapkanFilter();
        }
    }//GEN-LAST:event_btnFilterSemuaActionPerformed

    private void btnFilterMenungguActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterMenungguActionPerformed
        if (btnFilterMenunggu.isSelected()) {
            filterStatus = StatusPesanan.MENUNGGU_PEMBAYARAN;
            terapkanFilter();
        }
    }//GEN-LAST:event_btnFilterMenungguActionPerformed

    private void btnFilterDiterimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterDiterimaActionPerformed
        if (btnFilterDiterima.isSelected()) {
            filterStatus = StatusPesanan.DIBAYAR;
            terapkanFilter();
        }
    }//GEN-LAST:event_btnFilterDiterimaActionPerformed

    private void BtnFilterDibuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFilterDibuatActionPerformed
        if (BtnFilterDibuat.isSelected()) {
            filterStatus = StatusPesanan.DIPROSES;
            terapkanFilter();
        }
    }//GEN-LAST:event_BtnFilterDibuatActionPerformed

    private void btnFilterSiapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterSiapActionPerformed
        if (btnFilterSiap.isSelected()) {
            filterStatus = StatusPesanan.SIAP_DIAMBIL;
            terapkanFilter();
        }
    }//GEN-LAST:event_btnFilterSiapActionPerformed

    private void btnAksiUtamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAksiUtamaActionPerformed
        Pesanan p = pesananTerpilih();
        if (p == null) {
            return;
        }
        String aksi = p.getStatus().getAksiBerikutnya();
        if (aksi == null) {
            JOptionPane.showMessageDialog(this, "Pesanan ini tidak punya aksi berikutnya.");
            return;
        }
        jalankanAksi(p, aksi);
    }//GEN-LAST:event_btnAksiUtamaActionPerformed

    private void btnBatalkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalkanActionPerformed
        Pesanan p = pesananTerpilih();
        if (p == null) {
            return;
        }
        if (!p.getStatus().bisaDibatalkan()) {
            JOptionPane.showMessageDialog(this, "Pesanan dengan status ini tidak bisa dibatalkan.");
            return;
        }
        int res = JOptionPane.showConfirmDialog(this,
                "Batalkan pesanan " + p.getKodeTransaksi() + "?",
                "Batalkan pesanan", JOptionPane.YES_NO_OPTION);
        if (res == JOptionPane.YES_OPTION) {
            jalankanAksi(p, "batal");
        }
    }//GEN-LAST:event_btnBatalkanActionPerformed

    private void btnMuatUlangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMuatUlangActionPerformed
        muatData();
    }//GEN-LAST:event_btnMuatUlangActionPerformed

    @Override
    public void setPengendali(DashboardPengendali pengendali) {
        this.pengendali = pengendali;
        if (pengendali != null) {
            pengendali.setBadgeAntrian(semuaPesanan.size());
        }
    }

    @Override
    public void saatDitampilkan() {
        muatData();
    }

    private void muatData() {
        try {
            semuaPesanan = dao.ambilAktif(Sesi.getInstance().getIdProfilPenjual());
        } catch (SQLException ex) {
            semuaPesanan = new ArrayList<>();
            JOptionPane.showMessageDialog(this, "Gagal memuat antrean: " + ex.getMessage(),
                    "Database", JOptionPane.ERROR_MESSAGE);
        }
        isiComboSlot();
        terapkanFilter();
        if (pengendali != null) {
            pengendali.setBadgeAntrian(semuaPesanan.size());
        }
    }

    private void isiComboSlot() {
        String dipilih = cmbSlot.getSelectedItem() == null ? "Semua slot" : cmbSlot.getSelectedItem().toString();
        sedangMengisiCombo = true;
        LinkedHashSet<String> slot = new LinkedHashSet<>();
        for (Pesanan p : semuaPesanan) {
            if (p.getSlot() != null && !p.getSlot().isBlank()) {
                slot.add(p.getSlot());
            }
        }
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("Semua slot");
        for (String s : slot) {
            model.addElement(s);
        }
        cmbSlot.setModel(model);
        cmbSlot.setSelectedItem(dipilih);
        if (cmbSlot.getSelectedIndex() < 0) {
            cmbSlot.setSelectedIndex(0);
        }
        sedangMengisiCombo = false;
    }

    private void terapkanFilter() {
        String slot = cmbSlot.getSelectedItem() == null ? "Semua slot" : cmbSlot.getSelectedItem().toString();
        tampil = new ArrayList<>();
        for (Pesanan p : semuaPesanan) {
            if (filterStatus != null && p.getStatus() != filterStatus) {
                continue;
            }
            if (!"Semua slot".equals(slot) && !slot.equals(p.getSlot())) {
                continue;
            }
            tampil.add(p);
        }

        DefaultTableModel model = (DefaultTableModel) tblAntrian.getModel();
        model.setRowCount(0);
        java.text.NumberFormat rupiah = java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("id", "ID"));
        rupiah.setMaximumFractionDigits(0);
        for (Pesanan p : tampil) {
            model.addRow(new Object[]{
                p.getLabelAntrian(),
                p.getKodeTransaksi(),
                p.getStatus().getLabel(),
                p.getSlot(),
                p.getLabelPembayaran(),
                p.getNamaPembeli(),
                p.getWaktu(),
                rupiah.format(p.getTotal())
            });
        }
        lblJumlah.setText(tampil.size() + " pesanan");
        txtDetail.setText("");
        btnAksiUtama.setText("Pilih Pesanan");
        btnAksiUtama.setEnabled(false);
        btnBatalkan.setEnabled(false);
    }

    private void tampilkanDetail() {
        Pesanan p = pesananTerpilih();
        if (p == null) {
            txtDetail.setText("");
            btnAksiUtama.setText("Pilih Pesanan");
            btnAksiUtama.setEnabled(false);
            btnBatalkan.setEnabled(false);
            return;
        }
        java.text.NumberFormat rupiah = java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("id", "ID"));
        rupiah.setMaximumFractionDigits(0);
        StringBuilder sb = new StringBuilder();
        sb.append(p.getLabelAntrian()).append("  ").append(p.getKodeTransaksi()).append('\n');
        sb.append("Status: ").append(p.getStatus().getLabel()).append('\n');
        sb.append("Pembeli: ").append(p.getNamaPembeli()).append(" (").append(p.getKontak()).append(")\n");
        sb.append("Ambil: ").append(p.getSlot()).append(" | ").append(p.getWaktu()).append('\n');
        sb.append("Pembayaran: ").append(p.getLabelPembayaran()).append('\n');
        if (p.getCatatan() != null && !p.getCatatan().isBlank()) {
            sb.append("Catatan: ").append(p.getCatatan()).append('\n');
        }
        sb.append("\nItem:\n");
        for (ItemPesanan item : p.getItems()) {
            sb.append("- ").append(item.getQty()).append("x ").append(item.getNamaTampil())
                    .append("  ").append(rupiah.format(item.getSubtotal())).append('\n');
        }
        sb.append("\nTotal: ").append(rupiah.format(p.getTotal()));
        txtDetail.setText(sb.toString());

        String label = p.getLabelTombolUtama();
        btnAksiUtama.setText(label == null ? "Tidak ada aksi" : label);
        btnAksiUtama.setEnabled(label != null);
        btnBatalkan.setEnabled(p.getStatus().bisaDibatalkan());
    }

    private Pesanan pesananTerpilih() {
        int baris = tblAntrian.getSelectedRow();
        if (baris < 0 || baris >= tampil.size()) {
            return null;
        }
        return tampil.get(baris);
    }

    private void jalankanAksi(Pesanan p, String kodeAksi) {
        try {
            Sesi sesi = Sesi.getInstance();
            String pesan = service.ubahStatus(sesi.getIdProfilPenjual(), p.getId(), kodeAksi, sesi.getIdUser());
            JOptionPane.showMessageDialog(this, pesan);
            muatData();
        } catch (PesananException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Antrean", JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AntrianPesananPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AntrianPesananPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AntrianPesananPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AntrianPesananPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AntrianPesananPanel().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton BtnFilterDibuat;
    private javax.swing.JButton btnAksiUtama;
    private javax.swing.JButton btnBatalkan;
    private javax.swing.JToggleButton btnFilterDiterima;
    private javax.swing.JToggleButton btnFilterMenunggu;
    private javax.swing.JToggleButton btnFilterSemua;
    private javax.swing.JToggleButton btnFilterSiap;
    private javax.swing.JButton btnMuatUlang;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cmbSlot;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JTable tblAntrian;
    private javax.swing.JTextArea txtDetail;
    // End of variables declaration//GEN-END:variables

}
