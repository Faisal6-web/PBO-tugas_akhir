package frontend;

import backend.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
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
        tblAntrian.getColumnModel().getColumn(2).setCellRenderer(new StatusCellRenderer());
        tblAntrian.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanDetail();
                aturTombol();
            }
        });

        btnFilterSemua.setSelected(true);
        cmbSlot.addActionListener(e -> {
            if (!sedangMengisiCombo) {
                terapkanFilter();
            }
        });
    }

    @SuppressWarnings("unchecked")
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
                new Object[][]{
                    {null, null, null, null},
                    {null, null, null, null},
                    {null, null, null, null},
                    {null, null, null, null}
                },
                new String[]{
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
    }// </editor-fold>  

    @Override
    public void setPengendali(DashboardPengendali pengendali) {
        this.pengendali = pengendali;
    }

    @Override
    public void saatDitampilkan() {
        muatData();
    }

    public void muatData() {
        try {
            semuaPesanan = dao.ambilAktif(Sesi.getInstance().getIdProfilPenjual());
            isiComboSlot();
            terapkanFilter();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Antrian pesanan tidak dapat dimuat: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void isiComboSlot() {
        Object terpilih = cmbSlot.getSelectedItem();
        LinkedHashSet<String> slots = new LinkedHashSet<>();
        for (Pesanan p : semuaPesanan) {
            slots.add(p.getSlot());
        }
        sedangMengisiCombo = true;
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("Semua slot jam");
        for (String s : slots) {
            model.addElement(s);
        }
        if (terpilih != null && model.getIndexOf(terpilih) >= 0) {
            model.setSelectedItem(terpilih);
        }
        cmbSlot.setModel(model);
        sedangMengisiCombo = false;
    }

    private void terapkanFilter() {
        String slot = cmbSlot.getSelectedIndex() <= 0 ? null : (String) cmbSlot.getSelectedItem();
        tampil.clear();
        for (Pesanan p : semuaPesanan) {
            if (filterStatus != null && p.getStatus() != filterStatus) {
                continue;
            }
            if (slot != null && !slot.equals(p.getSlot())) {
                continue;
            }
            tampil.add(p);
        }

        DefaultTableModel model = (DefaultTableModel) tblAntrian.getModel();
        model.setRowCount(0);
        for (Pesanan p : tampil) {
            model.addRow(new Object[]{p.getLabelAntrian(), "#" + p.getKodeTransaksi(),
                p.getStatus().getLabel(), p.getSlot(), p.getLabelPembayaran(),
                p.getNamaPembeli(), p.getWaktu(), rupiah(p.getTotal())});
        }
        lblJumlah.setText(tampil.size() + " pesanan");
        if (pengendali != null) {
            pengendali.setBadgeAntrian(semuaPesanan.size());
        }
        tampilkanDetail();
        aturTombol();
    }

    private Pesanan getPesananTerpilih() {
        int baris = tblAntrian.getSelectedRow();
        return (baris >= 0 && baris < tampil.size()) ? tampil.get(baris) : null;
    }

    private void tampilkanDetail() {
        Pesanan p = getPesananTerpilih();
        if (p == null) {
            txtDetail.setText("");
            return;
        }
        String br = System.lineSeparator();
        StringBuilder sb = new StringBuilder();
        sb.append(p.getNamaPembeli()).append(" - ").append(p.getKontak()).append(br);
        sb.append("Dipesan pukul ").append(p.getWaktu()).append(" WIB").append(br).append(br);
        for (ItemPesanan it : p.getItems()) {
            sb.append(it.getQty()).append("x ").append(it.getNamaTampil())
                    .append(" (").append(rupiah(it.getHargaSatuan())).append(")").append(br);
        }
        if (!p.getCatatan().isEmpty()) {
            sb.append(br).append("Catatan: ").append(p.getCatatan());
        }
        txtDetail.setText(sb.toString());
    }

    private void aturTombol() {
        Pesanan p = getPesananTerpilih();
        String label = (p == null) ? null : p.getLabelTombolUtama();
        btnAksiUtama.setEnabled(label != null);
        btnAksiUtama.setText(label != null ? label : "Pilih pesanan");
        btnBatalkan.setEnabled(p != null && p.getStatus().bisaDibatalkan());
    }

    private String rupiah(double nilai) {
        return String.format("Rp %,.0f", nilai).replace(',', '.');
    }

    private void jalankanAksi(Pesanan p, String kodeAksi) {
        try {
            Sesi s = Sesi.getInstance();
            String pesan = service.ubahStatus(s.getIdProfilPenjual(), p.getId(), kodeAksi, s.getIdUser());
            JOptionPane.showMessageDialog(this, pesan);
        } catch (PesananException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Gagal", JOptionPane.WARNING_MESSAGE);
        }
        muatData();
    }

    private void setFilter(StatusPesanan status) {
        filterStatus = status;
        terapkanFilter();
    }

    private void btnFilterSemuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterSemuaActionPerformed
        setFilter(null);
    }//GEN-LAST:event_btnFilterSemuaActionPerformed

    private void btnFilterMenungguActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterMenungguActionPerformed
        setFilter(StatusPesanan.MENUNGGU_PEMBAYARAN);    }//GEN-LAST:event_btnFilterMenungguActionPerformed

    private void btnFilterDiterimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterDiterimaActionPerformed
        setFilter(StatusPesanan.DIBAYAR);    }//GEN-LAST:event_btnFilterDiterimaActionPerformed

    private void BtnFilterDibuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFilterDibuatActionPerformed
        setFilter(StatusPesanan.DIPROSES);    }//GEN-LAST:event_BtnFilterDibuatActionPerformed

    private void btnFilterSiapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterSiapActionPerformed
        setFilter(StatusPesanan.SIAP_DIAMBIL);    }//GEN-LAST:event_btnFilterSiapActionPerformed

    private void btnAksiUtamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAksiUtamaActionPerformed
        Pesanan p = getPesananTerpilih();
        if (p != null && p.getStatus().getAksiBerikutnya() != null) {
            jalankanAksi(p, p.getStatus().getAksiBerikutnya());
        }    }//GEN-LAST:event_btnAksiUtamaActionPerformed

    private void btnBatalkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalkanActionPerformed
        Pesanan p = getPesananTerpilih();
        if (p == null) {
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Batalkan pesanan ini? Stok akan dikembalikan.", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            jalankanAksi(p, "batal");
        }    }//GEN-LAST:event_btnBatalkanActionPerformed

    private void btnMuatUlangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMuatUlangActionPerformed
        muatData();    }//GEN-LAST:event_btnMuatUlangActionPerformed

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
