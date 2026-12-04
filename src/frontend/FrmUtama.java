package frontend;

import backend.model.Admin;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;

public class FrmUtama extends JFrame {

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
    private String activeKey = "PROFIL_AKUN";

    private PanelProfilAkun panelProfilAkun;

    public FrmUtama() {
        this(createDefaultAdmin());
    }

    public FrmUtama(Admin adminLogin) {
        this.adminLogin = adminLogin;
        initUI();
    }

    private static Admin createDefaultAdmin() {
        Admin a = new Admin(2, "penjual", "penjual@gokantin.local", "penjual");
        a.setRole("penjual");
        a.setStatusAkun("aktif");
        return a;
    }

    private void initUI() {
        setTitle("Go Kantin — Profil & Pengaturan Akun");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1220, 780);
        setMinimumSize(new Dimension(960, 640));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Left Sidebar
        sidebar = buildSidebar();
        add(sidebar, BorderLayout.WEST);

        // Right Main Area (Topbar + Content)
        JPanel rightArea = new JPanel(new BorderLayout());
        rightArea.add(buildTopBar(), BorderLayout.NORTH);

        panelProfilAkun = new PanelProfilAkun(adminLogin, null);

        contentPanel.add(panelProfilAkun, "PROFIL_AKUN");
        rightArea.add(contentPanel, BorderLayout.CENTER);

        add(rightArea, BorderLayout.CENTER);
        switchMenu("PROFIL_AKUN");
    }

    private JPanel buildSidebar() {
        JPanel sb = new JPanel(new BorderLayout());
        sb.setPreferredSize(new Dimension(225, 0));
        sb.setBackground(BG_WHITE);
        sb.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER_GRAY));

        // Brand
        JPanel brandPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 16));
        brandPanel.setOpaque(false);
        JLabel lblBrand = new JLabel("Go Kantin");
        lblBrand.setFont(FONT_BRAND);
        lblBrand.setForeground(TEXT_DARK);
        brandPanel.add(lblBrand);
        sb.add(brandPanel, BorderLayout.NORTH);

        // Menu Items
        JPanel navPanel = new JPanel();
        navPanel.setOpaque(false);
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        addSidebarButton(navPanel, "DASHBOARD", "Dashboard Analitik", false);
        addSidebarButton(navPanel, "KASIR", "Kasir POS & Scan QR", false);
        addSidebarButton(navPanel, "ANTREAN", "Antrean Pesanan   [4]", false);
        addSidebarButton(navPanel, "MENU_STOK", "Manajemen Menu & Stok", false);
        addSidebarButton(navPanel, "MUTASI", "Mutasi Stok", false);
        addSidebarButton(navPanel, "LAPORAN", "Laporan Transaksi", false);
        addSidebarButton(navPanel, "PENGATURAN_STAND", "Pengaturan Stand", false);
        addSidebarButton(navPanel, "PROFIL_AKUN", "Profil Akun", true);
        addSidebarButton(navPanel, "LOGOUT", "Logout", false);

        sb.add(navPanel, BorderLayout.CENTER);

        // Sidebar Bottom Status + Account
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
        btn.setPreferredSize(new Dimension(200, 36));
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
        if ("PROFIL_AKUN".equals(key)) {
            panelProfilAkun.loadData();
        }
        contentCards.show(contentPanel, key);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> new FrmUtama().setVisible(true));
    }
}
