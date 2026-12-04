package frontend;

import backend.Sesi;
import backend.model.Admin;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;

public class FrmUtama extends JFrame implements DashboardPengendali {
    
    
    private static final Color BG_WHITE = Color.WHITE;
    private static final Color BG_ACTIVE_MENU = new Color(238, 238, 238);
    private static final Color BG_BOX = new Color(245, 245, 245);
    private static final Color BORDER_GRAY = new Color(224, 224, 224);
    private static final Color TEXT_DARK = new Color(28, 28, 28);
    private static final Color TEXT_MUTED = new Color(115, 115, 115);

    private static final Font FONT_BRAND = new Font("Segoe UI", Font.BOLD, 16);
    private static final Font FONT_MENU = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_MENU_BOLD = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 11);

    private final Admin adminLogin;
    private final CardLayout contentCards = new CardLayout();
    private final JPanel contentPanel = new JPanel(contentCards);
    private final Map<String, JButton> menuButtons = new LinkedHashMap<>();

    private JPanel sidebar;
    private boolean sidebarVisible = true;
    private String activeKey = "KASIR";

    private PanelKasirPOS panelKasirPOS;
    private AntrianPesananPanel panelAntrian;
    private PanelDashboardAnalitik panelDashboard;
    private FrmManajemenMenu frmMenu;
    private FrmMutasiStok frmMutasi;
    private FrmTransaksi frmTransaksi;

    public FrmUtama() {
        this(createDefaultAdmin());
    }

    public FrmUtama(Admin adminLogin) {
        this.adminLogin = adminLogin;
        Sesi sesi = Sesi.getInstance();
        sesi.setIdUser((int) adminLogin.getIdUser());
        sesi.setUsername(adminLogin.getUsername());
        initUI();
    }

    private static Admin createDefaultAdmin() {
        Admin a = new Admin(2, "penjual", "penjual@gokantin.local", "penjual");
        a.setRole("penjual");
        return a;
    }

    private void initUI() {
        setTitle("Go Kantin — Kasir POS & Scan QR");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1280, 780);
        setMinimumSize(new Dimension(1024, 660));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        sidebar = buildSidebar();
        add(sidebar, BorderLayout.WEST);

        JPanel rightArea = new JPanel(new BorderLayout());
        rightArea.add(buildTopBar(), BorderLayout.NORTH);

        panelKasirPOS = new PanelKasirPOS();
        panelAntrian = new AntrianPesananPanel();
        panelAntrian.setPengendali(this);
        panelDashboard = new PanelDashboardAnalitik();
        frmMenu = new FrmManajemenMenu();
        frmMutasi = new FrmMutasiStok();
        frmTransaksi = new FrmTransaksi();
        contentPanel.add(panelDashboard, "DASHBOARD");
        contentPanel.add(panelKasirPOS, "KASIR");
        contentPanel.add(bungkus(panelAntrian), "ANTREAN");
        contentPanel.add(bungkus(frmMenu), "MENU_STOK");
        contentPanel.add(bungkus(frmMutasi), "MUTASI");
        contentPanel.add(bungkus(frmTransaksi), "LAPORAN");
        rightArea.add(contentPanel, BorderLayout.CENTER);

        add(rightArea, BorderLayout.CENTER);
        switchMenu("KASIR");
    }

    private JPanel buildSidebar() {
        JPanel sb = new JPanel(new BorderLayout());
        sb.setPreferredSize(new Dimension(220, 0));
        sb.setBackground(BG_WHITE);
        sb.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER_GRAY));

        JPanel brandPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 16));
        brandPanel.setOpaque(false);
        JLabel lblBrand = new JLabel("Go Kantin");
        lblBrand.setFont(FONT_BRAND);
        lblBrand.setForeground(TEXT_DARK);
        brandPanel.add(lblBrand);
        sb.add(brandPanel, BorderLayout.NORTH);

        JPanel navPanel = new JPanel();
        navPanel.setOpaque(false);
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        addSidebarButton(navPanel, "DASHBOARD", "Dashboard Analitik", true);
        addSidebarButton(navPanel, "KASIR", "Kasir POS & Scan QR", true);
        addSidebarButton(navPanel, "ANTREAN", "Antrean Pesanan", true);
        addSidebarButton(navPanel, "MENU_STOK", "Manajemen Menu & Stok", true);
        addSidebarButton(navPanel, "MUTASI", "Mutasi Stok", true);
        addSidebarButton(navPanel, "LAPORAN", "Laporan Transaksi", true);
        // addSidebarButton(navPanel, "PENGATURAN_STAND", "Pengaturan Stand", false);
        // addSidebarButton(navPanel, "PROFIL_AKUN", "Profil Akun", false);
        addSidebarButton(navPanel, "LOGOUT", "Logout", false);

        sb.add(navPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 12, 14, 12));

        JPanel statusCard = new JPanel();
        statusCard.setLayout(new BoxLayout(statusCard, BoxLayout.Y_AXIS));
        statusCard.setBackground(BG_BOX);
        statusCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        statusCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));
        statusCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblStatusBuka = new JLabel("Status: Buka");
        lblStatusBuka.setFont(FONT_MENU_BOLD);
        lblStatusBuka.setForeground(TEXT_DARK);
        JLabel lblJam = new JLabel("08.00 - 15.00 WIB");
        lblJam.setFont(FONT_SMALL);
        lblJam.setForeground(TEXT_MUTED);
        statusCard.add(lblStatusBuka);
        statusCard.add(lblJam);

        JPanel userCard = new JPanel(new BorderLayout(8, 0));
        userCard.setBackground(BG_WHITE);
        userCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        userCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        userCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblAvatar = new JLabel(adminLogin.getUsername().substring(0, 1).toUpperCase(), SwingConstants.CENTER);
        lblAvatar.setPreferredSize(new Dimension(28, 28));
        lblAvatar.setOpaque(true);
        lblAvatar.setBackground(BG_ACTIVE_MENU);
        lblAvatar.setForeground(TEXT_DARK);
        lblAvatar.setFont(FONT_MENU_BOLD);

        JPanel userText = new JPanel();
        userText.setOpaque(false);
        userText.setLayout(new BoxLayout(userText, BoxLayout.Y_AXIS));
        JLabel lblUname = new JLabel(adminLogin.getUsername());
        lblUname.setFont(FONT_MENU_BOLD);
        lblUname.setForeground(TEXT_DARK);
        JLabel lblRole = new JLabel("Admin Stand");
        lblRole.setFont(FONT_SMALL);
        lblRole.setForeground(TEXT_MUTED);
        userText.add(lblUname);
        userText.add(lblRole);

        JLabel lblArrow = new JLabel(">");
        lblArrow.setForeground(TEXT_MUTED);

        userCard.add(lblAvatar, BorderLayout.WEST);
        userCard.add(userText, BorderLayout.CENTER);
        userCard.add(lblArrow, BorderLayout.EAST);

        bottomPanel.add(statusCard);
        bottomPanel.add(Box.createVerticalStrut(8));
        bottomPanel.add(userCard);
        sb.add(bottomPanel, BorderLayout.SOUTH);

        return sb;
    }

    private JPanel buildTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setPreferredSize(new Dimension(0, 52));
        topBar.setBackground(BG_WHITE);
        topBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_GRAY),
                BorderFactory.createEmptyBorder(8, 18, 8, 18)
        ));

        JButton btnToggle = new JButton("«");
        btnToggle.setFont(FONT_MENU_BOLD);
        btnToggle.setBackground(BG_WHITE);
        btnToggle.setForeground(TEXT_DARK);
        btnToggle.setFocusPainted(false);
        btnToggle.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_GRAY, 1),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        btnToggle.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnToggle.addActionListener(e -> {
            sidebarVisible = !sidebarVisible;
            sidebar.setVisible(sidebarVisible);
            btnToggle.setText(sidebarVisible ? "«" : "»");
        });
        topBar.add(btnToggle, BorderLayout.WEST);

        JPanel rightPills = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightPills.setOpaque(false);

        JLabel lblJam = new JLabel("Jam Operasional: 08.00 - 15.00 WIB");
        lblJam.setFont(FONT_SMALL);
        lblJam.setForeground(TEXT_DARK);
        lblJam.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_GRAY, 1),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)
        ));

        JButton btnNotif = new JButton("!");
        btnNotif.setFont(FONT_MENU_BOLD);
        btnNotif.setBackground(BG_WHITE);
        btnNotif.setForeground(TEXT_DARK);
        btnNotif.setFocusPainted(false);
        btnNotif.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_GRAY, 1),
                BorderFactory.createEmptyBorder(5, 11, 5, 11)
        ));

        rightPills.add(lblJam);
        rightPills.add(btnNotif);
        topBar.add(rightPills, BorderLayout.EAST);

        return topBar;
    }

    private void addSidebarButton(JPanel parent, String key, String label, boolean implemented) {
        JButton btn = new JButton(label);
        btn.setFont(FONT_MENU);
        btn.setForeground(TEXT_DARK);
        btn.setBackground(BG_WHITE);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btn.setPreferredSize(new Dimension(195, 36));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

        btn.addActionListener(e -> {
            if ("LOGOUT".equals(key)) {
                int res = JOptionPane.showConfirmDialog(this, "Keluar dari aplikasi?", "Logout", JOptionPane.YES_NO_OPTION);
                if (res == JOptionPane.YES_OPTION) {
                    dispose();
                }
            } else if (implemented) {
                switchMenu(key);
            } else {
                JOptionPane.showMessageDialog(this, "Halaman \"" + label.trim() + "\" belum diimplementasikan.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        menuButtons.put(key, btn);
        parent.add(btn);
        parent.add(Box.createVerticalStrut(4));
    }

    private void switchMenu(String key) {
        activeKey = key;
        for (Map.Entry<String, JButton> entry : menuButtons.entrySet()) {
            boolean isActive = entry.getKey().equals(activeKey);
            JButton b = entry.getValue();
            b.setBackground(isActive ? BG_ACTIVE_MENU : BG_WHITE);
            b.setFont(isActive ? FONT_MENU_BOLD : FONT_MENU);
        }
        contentCards.show(contentPanel, key);
        switch (key) {
            case "DASHBOARD" -> panelDashboard.muatDataDashboard();
            case "KASIR" -> panelKasirPOS.loadMenu();
            case "ANTREAN" -> panelAntrian.saatDitampilkan();
            case "MENU_STOK" -> frmMenu.segarkan();
            case "MUTASI" -> frmMutasi.segarkan();
            case "LAPORAN" -> frmTransaksi.segarkan();
            default -> {
            }
        }
    }

    private JPanel bungkus(JFrame form) {
        form.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        Container isi = form.getContentPane();
        form.setContentPane(new JPanel());
        JPanel kartu = new JPanel(new BorderLayout());
        kartu.add(isi, BorderLayout.CENTER);
        return kartu;
    }

    @Override
    public void bukaMenu(String kodeMenu) {
        JButton btn = menuButtons.get(kodeMenu);
        if (btn != null) {
            btn.doClick();
        }
    }

    @Override
    public void setBadgeAntrian(int jumlah) {
        JButton btn = menuButtons.get("ANTREAN");
        if (btn != null) {
            btn.setText("Antrean Pesanan   [" + jumlah + "]");
        }
    }

    @Override
    public void segarkanInfoStand() {
    }

    @Override
    public void segarkanPengguna() {
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> new FrmUtama().setVisible(true));
    }
}
