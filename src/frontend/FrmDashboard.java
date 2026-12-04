package frontend;

import backend.*;
import java.sql.SQLException;
import java.util.EnumMap;
import java.util.prefs.Preferences;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;

public class FrmDashboard extends javax.swing.JFrame implements DashboardPengendali {

    private final DashboardDAO dao = new DashboardDAO();
    private final java.awt.CardLayout kartu = new java.awt.CardLayout();
    private final EnumMap<MenuAdmin, JToggleButton> tombolMenu = new EnumMap<>(MenuAdmin.class);
    private final EnumMap<MenuAdmin, JPanel> panelModul = new EnumMap<>(MenuAdmin.class);
    private final ButtonGroup grupMenu = new ButtonGroup();
    private final Preferences pref = Preferences.userNodeForPackage(FrmDashboard.class);
    private boolean terlipat = false;
    private int badge = 0;

    public FrmDashboard() {
        initComponents();
        setLocationRelativeTo(null);
        panelKonten.setLayout(kartu);
        panelMenuSidebar.setLayout(new BoxLayout(panelMenuSidebar, BoxLayout.Y_AXIS));

        bangunMenu();
        pasangPanel();
        segarkanPengguna();
        segarkanInfoStand();
        muatBadgeAwal();

        // klik chip pengguna membuka Profil Akun
        panelUser.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                bukaMenu(MenuAdmin.PROFIL.getKode());
            }
        });

        setSidebarTerlipat(pref.getBoolean("sidebar-terlipat", false));
        bukaMenu(MenuAdmin.DASHBOARD.getKode());
    }

    private void bangunMenu() {
        for (MenuAdmin m : MenuAdmin.values()) {
            JToggleButton tombol = new JToggleButton(labelMenu(m));
            tombol.setHorizontalAlignment(SwingConstants.LEFT);
            tombol.setMaximumSize(new java.awt.Dimension(Short.MAX_VALUE, 40));
            tombol.setFocusPainted(false);
            tombol.addActionListener(e -> bukaMenu(m.getKode()));
            grupMenu.add(tombol);
            tombolMenu.put(m, tombol);
            panelMenuSidebar.add(tombol);
        }
    }

    private void pasangPanel() {
        daftarkan(MenuAdmin.DASHBOARD, new PanelKosong("Dashboard Analitik"));    // Faisal
        daftarkan(MenuAdmin.POS, new PanelKosong("Kasir POS"));                   // Farhan
        daftarkan(MenuAdmin.ANTRIAN, new PanelKosong("Antrean Pesanan"));        // nanti diganti new AntrianPesananPanel()
        daftarkan(MenuAdmin.MENU, new PanelKosong("Manajemen Menu & Stok"));      // Aza
        daftarkan(MenuAdmin.MUTASI, new PanelKosong("Mutasi Stok"));              // Ayu
        daftarkan(MenuAdmin.LAPORAN, new PanelKosong("Laporan Transaksi"));       // Aza
        daftarkan(MenuAdmin.PENGATURAN, new PanelKosong("Pengaturan Stand"));     // Ayu
        daftarkan(MenuAdmin.PROFIL, new PanelKosong("Profil Akun"));              // belum ada pemilik
    }

    private void daftarkan(MenuAdmin menu, JPanel panel) {
        panelModul.put(menu, panel);
        panelKonten.add(panel, menu.getKode());
        if (panel instanceof ModulPanel) {
            ((ModulPanel) panel).setPengendali(this);
        }
    }

    @Override
    public void bukaMenu(String kodeMenu) {
        MenuAdmin menu = MenuAdmin.dariKode(kodeMenu);
        kartu.show(panelKonten, menu.getKode());
        tombolMenu.get(menu).setSelected(true);

        JPanel panel = panelModul.get(menu);
        if (panel instanceof ModulPanel) {
            ((ModulPanel) panel).saatDitampilkan();
        }
    }

    @Override
    public void setBadgeAntrian(int jumlah) {
        badge = jumlah;
        perbaruiLabelMenu();
    }

    @Override
    public void segarkanInfoStand() {
        InfoStand s = new InfoStand();
        try {
            s = dao.ambilInfoStand(Sesi.getInstance().getIdProfilPenjual());
        } catch (SQLException e) {
            // pakai nilai bawaan
        }
        lblStatusStand.setText("Status: " + s.getLabelStatus());
        lblJamStand.setText(s.getJamTampil());
        lblJamOperasional.setText("Jam Operasional: " + s.getJamTampil());
        setTitle("Go Kantin - " + s.getNama());
    }

    @Override
    public void segarkanPengguna() {
        String nama = Sesi.getInstance().getUsername();
        lblAvatar.setText(nama.isEmpty() ? "?" : nama.substring(0, 1).toUpperCase());
        lblNamaUser.setText(nama);
        lblRoleUser.setText("Admin Stand");
    }

    private void muatBadgeAwal() {
        try {
            setBadgeAntrian(dao.hitungAntrianAktif(Sesi.getInstance().getIdProfilPenjual()));
        } catch (SQLException e) {
            setBadgeAntrian(0);
        }
    }

    private String labelMenu(MenuAdmin m) {
        if (terlipat) {
            return m.getJudul().substring(0, 1);
        }
        if (m == MenuAdmin.ANTRIAN && badge > 0) {
            return m.getJudul() + "  (" + badge + ")";
        }
        return m.getJudul();
    }

    private void perbaruiLabelMenu() {
        for (MenuAdmin m : MenuAdmin.values()) {
            tombolMenu.get(m).setText(labelMenu(m));
        }
    }

    private void setSidebarTerlipat(boolean nilai) {
        terlipat = nilai;
        panelSidebar.setPreferredSize(new java.awt.Dimension(terlipat ? 64 : 240, 0));
        panelFooter.setVisible(!terlipat);
        btnToggleSidebar.setText(terlipat ? ">>" : "<<");
        perbaruiLabelMenu();
        pref.putBoolean("sidebar-terlipat", terlipat);
        panelSidebar.revalidate();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelSidebar = new javax.swing.JPanel();
        lblBrand = new javax.swing.JLabel();
        panelMenuSidebar = new javax.swing.JPanel();
        panelFooter = new javax.swing.JPanel();
        panelStatusStand = new javax.swing.JPanel();
        lblStatusStand = new javax.swing.JLabel();
        lblJamStand = new javax.swing.JLabel();
        panelUser = new javax.swing.JPanel();
        lblAvatar = new javax.swing.JLabel();
        lblNamaUser = new javax.swing.JLabel();
        lblRoleUser = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        panelUtama = new javax.swing.JPanel();
        panelKonten = new javax.swing.JPanel();
        panelTopbar = new javax.swing.JPanel();
        btnToggleSidebar = new javax.swing.JButton();
        lblJamOperasional = new javax.swing.JLabel();
        btnNotif = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelSidebar.setLayout(new java.awt.BorderLayout());

        lblBrand.setText("GO KANTIN");
        panelSidebar.add(lblBrand, java.awt.BorderLayout.NORTH);

        javax.swing.GroupLayout panelMenuSidebarLayout = new javax.swing.GroupLayout(panelMenuSidebar);
        panelMenuSidebar.setLayout(panelMenuSidebarLayout);
        panelMenuSidebarLayout.setHorizontalGroup(
            panelMenuSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 976, Short.MAX_VALUE)
        );
        panelMenuSidebarLayout.setVerticalGroup(
            panelMenuSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 83, Short.MAX_VALUE)
        );

        panelSidebar.add(panelMenuSidebar, java.awt.BorderLayout.CENTER);

        lblStatusStand.setText("08:00 - 15:00 WIB");

        lblJamStand.setText("Status: Buka");

        javax.swing.GroupLayout panelStatusStandLayout = new javax.swing.GroupLayout(panelStatusStand);
        panelStatusStand.setLayout(panelStatusStandLayout);
        panelStatusStandLayout.setHorizontalGroup(
            panelStatusStandLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelStatusStandLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblJamStand, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(lblStatusStand, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(48, Short.MAX_VALUE))
        );
        panelStatusStandLayout.setVerticalGroup(
            panelStatusStandLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelStatusStandLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelStatusStandLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStatusStand, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblJamStand, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15))
        );

        lblAvatar.setText("P");

        lblNamaUser.setText("Penjual");

        lblRoleUser.setText("Admin Stand");

        javax.swing.GroupLayout panelUserLayout = new javax.swing.GroupLayout(panelUser);
        panelUser.setLayout(panelUserLayout);
        panelUserLayout.setHorizontalGroup(
            panelUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelUserLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(lblAvatar)
                .addGap(36, 36, 36)
                .addComponent(lblNamaUser)
                .addGap(67, 67, 67)
                .addComponent(lblRoleUser, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelUserLayout.setVerticalGroup(
            panelUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelUserLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(panelUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAvatar)
                    .addComponent(lblNamaUser)
                    .addComponent(lblRoleUser))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        btnLogout.setText("logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelFooterLayout = new javax.swing.GroupLayout(panelFooter);
        panelFooter.setLayout(panelFooterLayout);
        panelFooterLayout.setHorizontalGroup(
            panelFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFooterLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnLogout)
                    .addComponent(panelStatusStand, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(648, Short.MAX_VALUE))
        );
        panelFooterLayout.setVerticalGroup(
            panelFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFooterLayout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(panelStatusStand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addContainerGap())
        );

        panelSidebar.add(panelFooter, java.awt.BorderLayout.SOUTH);

        getContentPane().add(panelSidebar, java.awt.BorderLayout.WEST);

        panelUtama.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout panelKontenLayout = new javax.swing.GroupLayout(panelKonten);
        panelKonten.setLayout(panelKontenLayout);
        panelKontenLayout.setHorizontalGroup(
            panelKontenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 249, Short.MAX_VALUE)
        );
        panelKontenLayout.setVerticalGroup(
            panelKontenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        panelUtama.add(panelKonten, java.awt.BorderLayout.CENTER);

        btnToggleSidebar.setText("<<");
        btnToggleSidebar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnToggleSidebarActionPerformed(evt);
            }
        });

        lblJamOperasional.setText("Jam Operasional: 08.00 - 15.00 WIB");

        btnNotif.setText("Notif");

        javax.swing.GroupLayout panelTopbarLayout = new javax.swing.GroupLayout(panelTopbar);
        panelTopbar.setLayout(panelTopbarLayout);
        panelTopbarLayout.setHorizontalGroup(
            panelTopbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTopbarLayout.createSequentialGroup()
                .addGroup(panelTopbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelTopbarLayout.createSequentialGroup()
                        .addGap(86, 86, 86)
                        .addComponent(btnNotif))
                    .addGroup(panelTopbarLayout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(lblJamOperasional))
                    .addGroup(panelTopbarLayout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(btnToggleSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelTopbarLayout.setVerticalGroup(
            panelTopbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelTopbarLayout.createSequentialGroup()
                .addContainerGap(292, Short.MAX_VALUE)
                .addComponent(btnToggleSidebar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblJamOperasional)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnNotif)
                .addGap(15, 15, 15))
        );

        panelUtama.add(panelTopbar, java.awt.BorderLayout.NORTH);

        getContentPane().add(panelUtama, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        int jawab = JOptionPane.showConfirmDialog(this, "Keluar dari aplikasi?", "Logout",
                JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            Sesi.getInstance().bersihkan();
            dispose();
            // Buka komentar baris di bawah ini setelah FrmLogin milik Faisal sudah ada di project:
            // new FrmLogin().setVisible(true);
        }
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnToggleSidebarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnToggleSidebarActionPerformed
        setSidebarTerlipat(!terlipat);
    }//GEN-LAST:event_btnToggleSidebarActionPerformed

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
            java.util.logging.Logger.getLogger(FrmDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnNotif;
    private javax.swing.JButton btnToggleSidebar;
    private javax.swing.JLabel lblAvatar;
    private javax.swing.JLabel lblBrand;
    private javax.swing.JLabel lblJamOperasional;
    private javax.swing.JLabel lblJamStand;
    private javax.swing.JLabel lblNamaUser;
    private javax.swing.JLabel lblRoleUser;
    private javax.swing.JLabel lblStatusStand;
    private javax.swing.JPanel panelFooter;
    private javax.swing.JPanel panelKonten;
    private javax.swing.JPanel panelMenuSidebar;
    private javax.swing.JPanel panelSidebar;
    private javax.swing.JPanel panelStatusStand;
    private javax.swing.JPanel panelTopbar;
    private javax.swing.JPanel panelUser;
    private javax.swing.JPanel panelUtama;
    // End of variables declaration//GEN-END:variables
}
