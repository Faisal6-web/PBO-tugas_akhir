package frontend;

import backend.Koneksi;
import backend.dao.AdminDAO;
import backend.model.Admin;
import backend.service.AdminService;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.Border;

public class PanelProfilAkun extends JPanel {

    private static final Color BG_CANVAS = new Color(247, 247, 247);
    private static final Color BG_CARD = Color.WHITE;
    private static final Color BG_PILL = new Color(238, 238, 238);
    private static final Color BORDER_GRAY = new Color(224, 224, 224);
    private static final Color BORDER_INPUT = new Color(205, 205, 205);
    private static final Color TEXT_DARK = new Color(28, 28, 28);
    private static final Color TEXT_MUTED = new Color(115, 115, 115);
    private static final Color BTN_DARK = new Color(40, 40, 40);

    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 20);
    private static final Font FONT_CARD_TITLE = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_STAT_VALUE = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 11);

    private final Admin adminLogin;
    private final AdminDAO adminDAO;
    private final AdminService adminService;
    private final Runnable onOpenStandSettings;

    private JLabel lblSummaryInitial;
    private JLabel lblSummaryName;
    private JLabel lblSummaryRole;
    private JLabel lblSummaryStatus;
    private JLabel lblStatTanggal;
    private JLabel lblStatRole;
    private JLabel lblStatStatus;

    private JTextField txtUsername;
    private JTextField txtEmail;
    private JPasswordField txtPassLama;
    private JPasswordField txtPassBaru;
    private JPasswordField txtPassKonfirm;

    public PanelProfilAkun(Admin adminLogin, Runnable onOpenStandSettings) {
        this.adminLogin = adminLogin;
        this.adminDAO = new AdminDAO();
        this.adminService = new AdminService(this.adminDAO);
        this.onOpenStandSettings = onOpenStandSettings;
        initUI();
        loadData();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(BG_CANVAS);

        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(BG_CANVAS);
        container.setBorder(BorderFactory.createEmptyBorder(24, 28, 28, 28));

        // 1. Page Header
        JPanel pageHeader = new JPanel();
        pageHeader.setOpaque(false);
        pageHeader.setLayout(new BoxLayout(pageHeader, BoxLayout.Y_AXIS));
        pageHeader.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblTitle = new JLabel("Profil & Pengaturan Akun");
        lblTitle.setFont(FONT_TITLE);
        lblTitle.setForeground(TEXT_DARK);

        JLabel lblSub = new JLabel("Kelola data akun dan keamanan login admin stand kamu.");
        lblSub.setFont(FONT_BODY);
        lblSub.setForeground(TEXT_MUTED);

        pageHeader.add(lblTitle);
        pageHeader.add(Box.createVerticalStrut(4));
        pageHeader.add(lblSub);
        container.add(pageHeader);
        container.add(Box.createVerticalStrut(18));

        // 2. Account Summary Card
        JPanel summaryCard = createCard(18);
        summaryCard.setLayout(new BorderLayout());
        summaryCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        summaryCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 118));

        JPanel summaryContent = new JPanel();
        summaryContent.setOpaque(false);
        summaryContent.setLayout(new BoxLayout(summaryContent, BoxLayout.Y_AXIS));

        lblSummaryInitial = new JLabel("P");
        lblSummaryInitial.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblSummaryInitial.setForeground(TEXT_DARK);

        lblSummaryName = new JLabel("penjual  penjual@gokantin.local");
        lblSummaryName.setFont(FONT_BODY);
        lblSummaryName.setForeground(TEXT_DARK);

        lblSummaryRole = new JLabel("penjual");
        lblSummaryRole.setFont(FONT_SMALL);
        lblSummaryRole.setForeground(TEXT_MUTED);

        lblSummaryStatus = new JLabel("Akun aktif");
        lblSummaryStatus.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblSummaryStatus.setForeground(TEXT_DARK);
        lblSummaryStatus.setOpaque(true);
        lblSummaryStatus.setBackground(BG_PILL);
        lblSummaryStatus.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));

        summaryContent.add(lblSummaryInitial);
        summaryContent.add(Box.createVerticalStrut(4));
        summaryContent.add(lblSummaryName);
        summaryContent.add(Box.createVerticalStrut(2));
        summaryContent.add(lblSummaryRole);
        summaryContent.add(Box.createVerticalStrut(8));
        summaryContent.add(lblSummaryStatus);

        summaryCard.add(summaryContent, BorderLayout.CENTER);
        container.add(summaryCard);
        container.add(Box.createVerticalStrut(14));

        // 3. 4 Stat Cards Row
        JPanel statsRow = new JPanel(new GridLayout(1, 4, 14, 0));
        statsRow.setOpaque(false);
        statsRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 102));

        lblStatTanggal = new JLabel("2 Des 2026");
        lblStatRole = new JLabel("penjual");
        lblStatStatus = new JLabel("Aktif");

        statsRow.add(createStatCard("Bergabung sejak", lblStatTanggal, "Tanggal akun dibuat", false));
        statsRow.add(createStatCard("Role aktif", new JLabel("1 Role"), lblStatRole, false));
        statsRow.add(createStatCard("Status akun", lblStatStatus, "Akun dapat mengakses panel admin", false));
        statsRow.add(createStatCard("Data usaha", new JLabel("Stand"), "Buka pengaturan stand >", true));

        container.add(statsRow);
        container.add(Box.createVerticalStrut(16));

        // 4. Data Akun Card
        JPanel dataAkunCard = createCard(20);
        dataAkunCard.setLayout(new BoxLayout(dataAkunCard, BoxLayout.Y_AXIS));
        dataAkunCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblDataAkun = new JLabel("Data Akun");
        lblDataAkun.setFont(FONT_CARD_TITLE);
        lblDataAkun.setForeground(TEXT_DARK);
        lblDataAkun.setAlignmentX(Component.LEFT_ALIGNMENT);
        dataAkunCard.add(lblDataAkun);
        dataAkunCard.add(Box.createVerticalStrut(14));

        txtUsername = createTextField();
        txtEmail = createTextField();

        addFormField(dataAkunCard, "Username", txtUsername, "Huruf, angka, titik, underscore, atau strip.");
        dataAkunCard.add(Box.createVerticalStrut(12));
        addFormField(dataAkunCard, "Email (opsional)", txtEmail, null);
        dataAkunCard.add(Box.createVerticalStrut(16));

        JButton btnSimpanAkun = createDarkButton("Simpan Data Akun");
        btnSimpanAkun.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnSimpanAkun.addActionListener(e -> simpanDataAkun());
        dataAkunCard.add(btnSimpanAkun);

        container.add(dataAkunCard);
        container.add(Box.createVerticalStrut(16));

        // 5. Ganti Password Card
        JPanel passCard = createCard(20);
        passCard.setLayout(new BoxLayout(passCard, BoxLayout.Y_AXIS));
        passCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblGantiPass = new JLabel("Ganti Password");
        lblGantiPass.setFont(FONT_CARD_TITLE);
        lblGantiPass.setForeground(TEXT_DARK);
        lblGantiPass.setAlignmentX(Component.LEFT_ALIGNMENT);
        passCard.add(lblGantiPass);
        passCard.add(Box.createVerticalStrut(14));

        txtPassLama = createPasswordField();
        txtPassBaru = createPasswordField();
        txtPassKonfirm = createPasswordField();

        addFormField(passCard, "Password saat ini", txtPassLama, null);
        passCard.add(Box.createVerticalStrut(12));
        addFormField(passCard, "Password baru", txtPassBaru, "Minimal 8 karakter.");
        passCard.add(Box.createVerticalStrut(12));
        addFormField(passCard, "Konfirmasi password baru", txtPassKonfirm, null);
        passCard.add(Box.createVerticalStrut(16));

        JButton btnGantiPass = createDarkButton("Ganti Password");
        btnGantiPass.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnGantiPass.addActionListener(e -> gantiPassword());
        passCard.add(btnGantiPass);

        container.add(passCard);

        JScrollPane scroll = new JScrollPane(container);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel createCard(int padding) {
        JPanel card = new JPanel();
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_GRAY, 1),
                BorderFactory.createEmptyBorder(padding, padding, padding, padding)
        ));
        return card;
    }

    private JPanel createStatCard(String topLabel, JLabel valueLabel, String subText, boolean clickable) {
        return createStatCard(topLabel, valueLabel, new JLabel(subText), clickable);
    }

    private JPanel createStatCard(String topLabel, JLabel valueLabel, JLabel subLabel, boolean clickable) {
        JPanel card = createCard(14);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel lblTop = new JLabel(topLabel);
        lblTop.setFont(FONT_SMALL);
        lblTop.setForeground(TEXT_MUTED);

        valueLabel.setFont(FONT_STAT_VALUE);
        valueLabel.setForeground(TEXT_DARK);

        subLabel.setFont(FONT_SMALL);
        subLabel.setForeground(clickable ? TEXT_DARK : TEXT_MUTED);
        if (clickable) {
            subLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            subLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (onOpenStandSettings != null) {
                        onOpenStandSettings.run();
                    }
                }
            });
        }

        card.add(lblTop);
        card.add(Box.createVerticalStrut(6));
        card.add(valueLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(subLabel);
        return card;
    }

    private void addFormField(JPanel parent, String label, JComponent field, String helperText) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(TEXT_DARK);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        parent.add(lbl);
        parent.add(Box.createVerticalStrut(6));
        parent.add(field);
        if (helperText != null) {
            parent.add(Box.createVerticalStrut(4));
            JLabel lblHelp = new JLabel(helperText);
            lblHelp.setFont(FONT_SMALL);
            lblHelp.setForeground(TEXT_MUTED);
            lblHelp.setAlignmentX(Component.LEFT_ALIGNMENT);
            parent.add(lblHelp);
        }
    }

    private JTextField createTextField() {
        JTextField tf = new JTextField();
        styleInput(tf);
        return tf;
    }

    private JPasswordField createPasswordField() {
        JPasswordField pf = new JPasswordField();
        styleInput(pf);
        return pf;
    }

    private void styleInput(JComponent comp) {
        comp.setFont(FONT_BODY);
        comp.setForeground(TEXT_DARK);
        comp.setBackground(Color.WHITE);
        Border line = BorderFactory.createLineBorder(BORDER_INPUT, 1);
        Border pad = BorderFactory.createEmptyBorder(7, 10, 7, 10);
        comp.setBorder(BorderFactory.createCompoundBorder(line, pad));
    }

    private JButton createDarkButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_LABEL);
        btn.setBackground(BTN_DARK);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        return btn;
    }

    public void loadData() {
        Admin data = adminLogin;
        if (Koneksi.isTerkoneksi()) {
            Admin fromDb = adminService.loadAkun(adminLogin.getIdUser());
            if (fromDb != null) {
                data = fromDb;
            }
        }

        String uname = data.getUsername() != null ? data.getUsername() : "penjual";
        String email = data.getEmail() != null ? data.getEmail() : "-";
        String role = data.getRole() != null ? data.getRole() : "penjual";
        String status = data.getStatusAkun() != null ? data.getStatusAkun() : "aktif";

        lblSummaryInitial.setText(uname.substring(0, 1).toUpperCase());
        lblSummaryName.setText("<html><b>" + uname + "</b> &nbsp;<span style='color:#737373;'>" + email + "</span></html>");
        lblSummaryRole.setText(role);
        lblSummaryStatus.setText("Akun " + status);

        if (data.getCreatedAt() != null) {
            SimpleDateFormat fmt = new SimpleDateFormat("d MMM yyyy", Locale.of("id", "ID"));
            lblStatTanggal.setText(fmt.format(data.getCreatedAt()));
        } else {
            lblStatTanggal.setText("2 Des 2026");
        }
        lblStatRole.setText(role);
        lblStatStatus.setText(status.substring(0, 1).toUpperCase() + status.substring(1));

        txtUsername.setText(uname);
        txtEmail.setText(data.getEmail() != null ? data.getEmail() : "");
    }

    private void simpanDataAkun() {
        try {
            String newUsername = txtUsername.getText();
            String newEmail = txtEmail.getText();

            if (!Koneksi.isTerkoneksi()) {
                adminLogin.setUsername(newUsername);
                adminLogin.setEmail(newEmail);
                loadData();
                JOptionPane.showMessageDialog(this,
                        "Validasi berhasil (Mode Offline: database belum terhubung).",
                        "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            if (adminService.simpanDataAkun(adminLogin.getIdUser(), newUsername, newEmail)) {
                adminLogin.setUsername(newUsername);
                adminLogin.setEmail(newEmail);
                loadData();
                JOptionPane.showMessageDialog(this, "Data akun berhasil diperbarui!");
            } else {
                String err = adminDAO.getLastError();
                JOptionPane.showMessageDialog(this,
                        "Gagal memperbarui data akun." + (err != null && !err.isBlank() ? "\nDetail: " + err : ""),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void gantiPassword() {
        try {
            String lama = new String(txtPassLama.getPassword());
            String baru = new String(txtPassBaru.getPassword());
            String konfirm = new String(txtPassKonfirm.getPassword());

            if (!Koneksi.isTerkoneksi()) {
                if (lama.isEmpty()) {
                    throw new IllegalArgumentException("Password saat ini wajib diisi!");
                }
                if (baru.length() < 8) {
                    throw new IllegalArgumentException("Password baru minimal 8 karakter!");
                }
                if (!baru.equals(konfirm)) {
                    throw new IllegalArgumentException("Konfirmasi password baru tidak cocok!");
                }
                txtPassLama.setText("");
                txtPassBaru.setText("");
                txtPassKonfirm.setText("");
                JOptionPane.showMessageDialog(this,
                        "Validasi password berhasil (Mode Offline: database belum terhubung).",
                        "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            if (adminService.gantiPassword(adminLogin.getIdUser(), lama, baru, konfirm)) {
                txtPassLama.setText("");
                txtPassBaru.setText("");
                txtPassKonfirm.setText("");
                JOptionPane.showMessageDialog(this, "Password berhasil diubah!");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengubah password.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
        }
    }
}
