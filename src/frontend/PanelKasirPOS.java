package frontend;

import backend.dao.KasirDAO;
import backend.model.ItemNotaPOS;
import backend.model.MenuKasir;
import backend.service.KasirService;
import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Konsep PBO - Inheritance & Event-Driven Programming:
 * Mewarisi JPanel untuk komponen GUI kasir dan menggunakan listener
 * (ActionListener, DocumentListener) untuk merespons interaksi pengguna.
 */
// Inheritance: PanelKasirPOS mewarisi JPanel
public class PanelKasirPOS extends JPanel {

    private static final Color BG_CANVAS = new Color(247, 247, 247);
    private static final Color BG_CARD = Color.WHITE;
    private static final Color BG_PLACEHOLDER = new Color(240, 240, 240);
    private static final Color BG_PILL_ACTIVE = new Color(40, 40, 40);
    private static final Color BORDER_GRAY = new Color(224, 224, 224);
    private static final Color BORDER_INPUT = new Color(200, 200, 200);
    private static final Color TEXT_DARK = new Color(28, 28, 28);
    private static final Color TEXT_MUTED = new Color(115, 115, 115);

    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 20);
    private static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_CARD_TITLE = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_PRICE = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_TOTAL = new Font("Segoe UI", Font.BOLD, 16);
    private static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 11);
    private static final Font FONT_BOLD_SMALL = new Font("Segoe UI", Font.BOLD, 11);

    // Composition & Encapsulation: PanelKasirPOS memiliki KasirService (private)
    private final KasirService kasirService;
    private final NumberFormat rupiahFmt = NumberFormat.getCurrencyInstance(Locale.of("id", "ID"));

    private List<MenuKasir> semuaMenu = new ArrayList<>();
    private final List<ItemNotaPOS> keranjang = new ArrayList<>();
    private String kategoriAktif = "Semua";
    private String metodeBayar = "Tunai (Cash)";
    private int nomorNotaUrut = 1;

    private JTextField txtQrTiket;
    private JTextField txtCariMenu;
    private JPanel filterBar;
    private JPanel menuGridPanel;
    private JPanel cartListPanel;
    private JLabel lblNoNota;
    private JLabel lblKembalian;
    private JLabel lblTotal;
    private JTextField txtUangDiterima;
    private JButton btnTunai;
    private JButton btnQris;

    public PanelKasirPOS() {
        this.kasirService = new KasirService(new KasirDAO());
        rupiahFmt.setMaximumFractionDigits(0);
        initUI();
        loadMenu();
        refreshNota();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(BG_CANVAS);
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        // Top Page Header + QR Card
        JPanel northWrapper = new JPanel();
        northWrapper.setOpaque(false);
        northWrapper.setLayout(new BoxLayout(northWrapper, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("Kasir POS & Scan QR");
        lblTitle.setFont(FONT_TITLE);
        lblTitle.setForeground(TEXT_DARK);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSub = new JLabel("Transaksi walk-in dan validasi tiket self pick-up mahasiswa.");
        lblSub.setFont(FONT_SUBTITLE);
        lblSub.setForeground(TEXT_MUTED);
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        northWrapper.add(lblTitle);
        northWrapper.add(Box.createVerticalStrut(3));
        northWrapper.add(lblSub);
        northWrapper.add(Box.createVerticalStrut(14));

        // QR Validation Card
        JPanel qrCard = createCard(14);
        qrCard.setLayout(new BorderLayout(16, 0));
        qrCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        qrCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));

        JPanel qrLeft = new JPanel();
        qrLeft.setOpaque(false);
        qrLeft.setLayout(new BoxLayout(qrLeft, BoxLayout.Y_AXIS));
        JLabel lblQrTitle = new JLabel("Validasi Cepat Tiket QR Self Pick-Up");
        lblQrTitle.setFont(FONT_CARD_TITLE);
        lblQrTitle.setForeground(TEXT_DARK);
        JLabel lblQrSub = new JLabel("Masukkan nomor tiket / scan QR pesanan online");
        lblQrSub.setFont(FONT_SMALL);
        lblQrSub.setForeground(TEXT_MUTED);
        qrLeft.add(lblQrTitle);
        qrLeft.add(Box.createVerticalStrut(2));
        qrLeft.add(lblQrSub);

        txtQrTiket = createInputField();
        txtQrTiket.setToolTipText("Contoh: ABC-123-XYZ atau A-014");

        JButton btnScanQr = createDarkButton("Scan / Verifikasi QR Pick-Up");
        btnScanQr.addActionListener(e -> verifikasiQr());

        qrCard.add(qrLeft, BorderLayout.WEST);
        qrCard.add(txtQrTiket, BorderLayout.CENTER);
        qrCard.add(btnScanQr, BorderLayout.EAST);

        northWrapper.add(qrCard);
        northWrapper.add(Box.createVerticalStrut(14));
        add(northWrapper, BorderLayout.NORTH);

        // Main Split: Left (Filter + Menu Grid) | Right (Nota Kasir POS)
        JPanel body = new JPanel(new BorderLayout(16, 0));
        body.setOpaque(false);

        // Left Area
        JPanel leftPanel = new JPanel(new BorderLayout(0, 12));
        leftPanel.setOpaque(false);

        JPanel searchFilterRow = new JPanel(new BorderLayout(10, 0));
        searchFilterRow.setOpaque(false);

        filterBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        filterBar.setOpaque(false);
        buildFilterButtons();

        txtCariMenu = createInputField();
        txtCariMenu.setToolTipText("Cari menu...");
        // Event Handling: DocumentListener untuk pencarian menu secara real-time
        txtCariMenu.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                renderMenuGrid();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                renderMenuGrid();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                renderMenuGrid();
            }
        });

        searchFilterRow.add(filterBar, BorderLayout.WEST);
        searchFilterRow.add(txtCariMenu, BorderLayout.CENTER);
        leftPanel.add(searchFilterRow, BorderLayout.NORTH);

        menuGridPanel = new JPanel(new GridLayout(0, 4, 12, 12));
        menuGridPanel.setBackground(BG_CANVAS);
        menuGridPanel.setBorder(BorderFactory.createEmptyBorder(2, 2, 10, 2));

        JPanel gridWrap = new JPanel(new BorderLayout());
        gridWrap.setBackground(BG_CANVAS);
        gridWrap.add(menuGridPanel, BorderLayout.NORTH);

        JScrollPane menuScroll = new JScrollPane(gridWrap);
        menuScroll.setBorder(null);
        menuScroll.getVerticalScrollBar().setUnitIncrement(16);
        leftPanel.add(menuScroll, BorderLayout.CENTER);

        body.add(leftPanel, BorderLayout.CENTER);

        // Right Area: Nota Kasir POS
        JPanel notaCard = createCard(16);
        notaCard.setPreferredSize(new Dimension(280, 0));
        notaCard.setLayout(new BorderLayout(0, 10));

        // Nota Header
        JPanel notaHeader = new JPanel();
        notaHeader.setOpaque(false);
        notaHeader.setLayout(new BoxLayout(notaHeader, BoxLayout.Y_AXIS));
        JLabel lblNotaTitle = new JLabel("Nota Kasir POS");
        lblNotaTitle.setFont(FONT_CARD_TITLE);
        lblNotaTitle.setForeground(TEXT_DARK);
        lblNoNota = new JLabel();
        lblNoNota.setFont(FONT_SMALL);
        lblNoNota.setForeground(TEXT_MUTED);
        updateNomorNotaLabel();
        notaHeader.add(lblNotaTitle);
        notaHeader.add(Box.createVerticalStrut(2));
        notaHeader.add(lblNoNota);
        notaCard.add(notaHeader, BorderLayout.NORTH);

        // Cart Items List
        cartListPanel = new JPanel();
        cartListPanel.setOpaque(false);
        cartListPanel.setLayout(new BoxLayout(cartListPanel, BoxLayout.Y_AXIS));
        JScrollPane cartScroll = new JScrollPane(cartListPanel);
        cartScroll.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, BORDER_GRAY));
        cartScroll.getViewport().setBackground(BG_CARD);
        notaCard.add(cartScroll, BorderLayout.CENTER);

        // Nota Footer (Payment, Cash, Total, Save Button)
        JPanel notaFooter = new JPanel();
        notaFooter.setOpaque(false);
        notaFooter.setLayout(new BoxLayout(notaFooter, BoxLayout.Y_AXIS));

        JPanel payToggleRow = new JPanel(new GridLayout(1, 2, 8, 0));
        payToggleRow.setOpaque(false);
        payToggleRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        payToggleRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnTunai = createFilterButton("Tunai (Cash)", true);
        btnQris = createFilterButton("QRIS Statis", false);
        btnTunai.addActionListener(e -> setMetodeBayar("Tunai (Cash)"));
        btnQris.addActionListener(e -> setMetodeBayar("QRIS Statis"));
        payToggleRow.add(btnTunai);
        payToggleRow.add(btnQris);

        notaFooter.add(payToggleRow);
        notaFooter.add(Box.createVerticalStrut(10));

        JLabel lblUang = new JLabel("Uang Diterima");
        lblUang.setFont(FONT_BOLD_SMALL);
        lblUang.setForeground(TEXT_DARK);
        lblUang.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtUangDiterima = createInputField();
        txtUangDiterima.setText("0");
        txtUangDiterima.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        txtUangDiterima.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtUangDiterima.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateKembalian();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateKembalian();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateKembalian();
            }
        });

        notaFooter.add(lblUang);
        notaFooter.add(Box.createVerticalStrut(4));
        notaFooter.add(txtUangDiterima);
        notaFooter.add(Box.createVerticalStrut(6));

        JPanel quickCashRow = new JPanel(new GridLayout(1, 3, 6, 0));
        quickCashRow.setOpaque(false);
        quickCashRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        quickCashRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnPas = createOutlineButton("Uang Pas");
        JButton btn20k = createOutlineButton("Rp20.000");
        JButton btn50k = createOutlineButton("Rp50.000");
        btnPas.addActionListener(e -> txtUangDiterima.setText(hitungTotal().toPlainString()));
        btn20k.addActionListener(e -> txtUangDiterima.setText("20000"));
        btn50k.addActionListener(e -> txtUangDiterima.setText("50000"));

        quickCashRow.add(btnPas);
        quickCashRow.add(btn20k);
        quickCashRow.add(btn50k);
        notaFooter.add(quickCashRow);
        notaFooter.add(Box.createVerticalStrut(10));

        lblKembalian = new JLabel("Kembalian: Rp0");
        lblKembalian.setFont(FONT_CARD_TITLE);
        lblKembalian.setForeground(TEXT_MUTED);
        lblKembalian.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblTotal = new JLabel("Total: Rp0");
        lblTotal.setFont(FONT_TOTAL);
        lblTotal.setForeground(TEXT_DARK);
        lblTotal.setAlignmentX(Component.LEFT_ALIGNMENT);

        notaFooter.add(lblKembalian);
        notaFooter.add(Box.createVerticalStrut(4));
        notaFooter.add(lblTotal);
        notaFooter.add(Box.createVerticalStrut(10));

        JButton btnSimpan = createDarkButton("<html><center>Simpan Transaksi POS &amp; Cetak<br>Nota</center></html>");
        btnSimpan.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        btnSimpan.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnSimpan.addActionListener(e -> simpanTransaksi());
        notaFooter.add(btnSimpan);

        notaCard.add(notaFooter, BorderLayout.SOUTH);
        body.add(notaCard, BorderLayout.EAST);

        add(body, BorderLayout.CENTER);
    }

    private void buildFilterButtons() {
        filterBar.removeAll();
        String[] cats = {"Semua", "Makanan", "Minuman", "Snack"};
        for (String cat : cats) {
            JButton btn = createFilterButton(cat, cat.equals(kategoriAktif));
            btn.addActionListener(e -> {
                kategoriAktif = cat;
                buildFilterButtons();
                filterBar.revalidate();
                filterBar.repaint();
                renderMenuGrid();
            });
            filterBar.add(btn);
        }
    }

    private void setMetodeBayar(String metode) {
        this.metodeBayar = metode;
        styleFilterButton(btnTunai, "Tunai (Cash)".equals(metode));
        styleFilterButton(btnQris, "QRIS Statis".equals(metode));
        if ("QRIS Statis".equals(metode)) {
            txtUangDiterima.setText(hitungTotal().toPlainString());
        }
        updateKembalian();
    }

    public void loadMenu() {
        semuaMenu = kasirService.loadMenuKasir();
        renderMenuGrid();
    }

    private void renderMenuGrid() {
        menuGridPanel.removeAll();
        String query = txtCariMenu.getText().trim().toLowerCase();

        for (MenuKasir m : semuaMenu) {
            boolean matchCat = "Semua".equals(kategoriAktif)
                    || m.getNamaKategori().toLowerCase().contains(kategoriAktif.toLowerCase());
            boolean matchSearch = query.isEmpty()
                    || m.getNamaMenu().toLowerCase().contains(query);

            if (matchCat && matchSearch) {
                menuGridPanel.add(createMenuCard(m));
            }
        }
        menuGridPanel.revalidate();
        menuGridPanel.repaint();
    }

    private JPanel createMenuCard(MenuKasir menu) {
        JPanel card = createCard(10);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        // Monochrome Image Placeholder
        JLabel imgBox = new JLabel(menu.getNamaKategori().toUpperCase(), SwingConstants.CENTER);
        imgBox.setOpaque(true);
        imgBox.setBackground(BG_PLACEHOLDER);
        imgBox.setForeground(TEXT_MUTED);
        imgBox.setFont(FONT_BOLD_SMALL);
        imgBox.setBorder(BorderFactory.createLineBorder(BORDER_GRAY, 1));
        imgBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));
        imgBox.setPreferredSize(new Dimension(140, 76));
        imgBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblNama = new JLabel(menu.getNamaMenu());
        lblNama.setFont(FONT_CARD_TITLE);
        lblNama.setForeground(TEXT_DARK);
        lblNama.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblInfo = new JLabel(menu.getNamaKategori() + " • Stok: " + menu.getStok());
        lblInfo.setFont(FONT_SMALL);
        lblInfo.setForeground(TEXT_MUTED);
        lblInfo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblHarga = new JLabel(rupiahFmt.format(menu.getHargaSatuan()));
        lblHarga.setFont(FONT_PRICE);
        lblHarga.setForeground(TEXT_DARK);
        lblHarga.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnTambah = createOutlineButton("<html><center>+ Tambah ke Nota<br>POS</center></html>");
        btnTambah.setEnabled(menu.getStok() > 0);
        btnTambah.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btnTambah.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnTambah.addActionListener(e -> tambahKeNota(menu));

        card.add(imgBox);
        card.add(Box.createVerticalStrut(8));
        card.add(lblNama);
        card.add(Box.createVerticalStrut(2));
        card.add(lblInfo);
        card.add(Box.createVerticalStrut(6));
        card.add(lblHarga);
        card.add(Box.createVerticalStrut(8));
        card.add(btnTambah);

        return card;
    }

    private void tambahKeNota(MenuKasir menu) {
        for (ItemNotaPOS item : keranjang) {
            if (item.getMenu().getIdVarianProduk() == menu.getIdVarianProduk()) {
                if (item.getQty() >= menu.getStok()) {
                    JOptionPane.showMessageDialog(this, "Stok \"" + menu.getNamaMenu() + "\" habis!", "Stok Terbatas", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                item.setQty(item.getQty() + 1);
                refreshNota();
                return;
            }
        }
        if (menu.getStok() <= 0) {
            JOptionPane.showMessageDialog(this, "Stok habis!", "Stok Terbatas", JOptionPane.WARNING_MESSAGE);
            return;
        }
        keranjang.add(new ItemNotaPOS(menu, 1));
        refreshNota();
    }

    private void refreshNota() {
        cartListPanel.removeAll();
        if (keranjang.isEmpty()) {
            JLabel lblKosong = new JLabel("Belum ada item di nota.");
            lblKosong.setFont(FONT_SMALL);
            lblKosong.setForeground(TEXT_MUTED);
            lblKosong.setBorder(BorderFactory.createEmptyBorder(12, 4, 12, 4));
            cartListPanel.add(lblKosong);
        } else {
            for (ItemNotaPOS item : new ArrayList<>(keranjang)) {
                cartListPanel.add(createCartItemRow(item));
                cartListPanel.add(Box.createVerticalStrut(6));
            }
        }

        BigDecimal total = hitungTotal();
        lblTotal.setText("Total: " + rupiahFmt.format(total));
        if ("QRIS Statis".equals(metodeBayar)) {
            txtUangDiterima.setText(total.toPlainString());
        }
        updateKembalian();

        cartListPanel.revalidate();
        cartListPanel.repaint();
    }

    private JPanel createCartItemRow(ItemNotaPOS item) {
        JPanel row = new JPanel(new BorderLayout(6, 2));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_GRAY),
                BorderFactory.createEmptyBorder(6, 2, 6, 2)
        ));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        JLabel lblName = new JLabel(item.getMenu().getNamaMenu());
        lblName.setFont(FONT_BOLD_SMALL);
        lblName.setForeground(TEXT_DARK);
        JLabel lblSub = new JLabel(item.getQty() + " x " + rupiahFmt.format(item.getMenu().getHargaSatuan()));
        lblSub.setFont(FONT_SMALL);
        lblSub.setForeground(TEXT_MUTED);
        left.add(lblName);
        left.add(lblSub);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 4));
        right.setOpaque(false);
        JButton btnMin = createMiniButton("-");
        JButton btnPlus = createMiniButton("+");
        btnMin.addActionListener(e -> {
            if (item.getQty() > 1) {
                item.setQty(item.getQty() - 1);
            } else {
                keranjang.remove(item);
            }
            refreshNota();
        });
        btnPlus.addActionListener(e -> tambahKeNota(item.getMenu()));
        right.add(btnMin);
        right.add(btnPlus);

        row.add(left, BorderLayout.CENTER);
        row.add(right, BorderLayout.EAST);
        return row;
    }

    private BigDecimal hitungTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemNotaPOS item : keranjang) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }

    private void updateKembalian() {
        BigDecimal total = hitungTotal();
        BigDecimal uang = parseUangDiterima();
        BigDecimal kembalian = uang.subtract(total);
        if (kembalian.compareTo(BigDecimal.ZERO) < 0) {
            kembalian = BigDecimal.ZERO;
        }
        lblKembalian.setText("Kembalian: " + rupiahFmt.format(kembalian));
    }

    private BigDecimal parseUangDiterima() {
        try {
            String raw = txtUangDiterima.getText().trim().replaceAll("[^0-9]", "");
            return raw.isEmpty() ? BigDecimal.ZERO : new BigDecimal(raw);
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }
    }

    private void verifikasiQr() {
        String kode = txtQrTiket.getText().trim();
        if (kode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan nomor tiket / QR terlebih dahulu!", "Validasi QR", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this,
                "Tiket QR \"" + kode + "\" terverifikasi (Siap diambil).",
                "Validasi QR Pick-Up", JOptionPane.INFORMATION_MESSAGE);
        txtQrTiket.setText("");
    }

    private void simpanTransaksi() {
        try {
            BigDecimal uang = parseUangDiterima();
            BigDecimal total = hitungTotal();
            if (kasirService.prosesTransaksi(keranjang, metodeBayar, uang)) {
                StringBuilder struk = new StringBuilder();
                struk.append("=== NOTA KASIR GO-KANTIN ===\n");
                struk.append(lblNoNota.getText()).append("\n");
                struk.append("Metode : ").append(metodeBayar).append("\n");
                struk.append("--------------------------------\n");
                for (ItemNotaPOS item : keranjang) {
                    struk.append(item.getMenu().getNamaMenu())
                            .append(" x").append(item.getQty())
                            .append(" = ").append(rupiahFmt.format(item.getSubtotal())).append("\n");
                }
                struk.append("--------------------------------\n");
                struk.append("Total     : ").append(rupiahFmt.format(total)).append("\n");
                struk.append("Bayar     : ").append(rupiahFmt.format(uang)).append("\n");
                struk.append("Kembalian : ").append(rupiahFmt.format(uang.subtract(total).max(BigDecimal.ZERO))).append("\n");

                JOptionPane.showMessageDialog(this, struk.toString(), "Transaksi Berhasil", JOptionPane.INFORMATION_MESSAGE);

                keranjang.clear();
                txtUangDiterima.setText("0");
                nomorNotaUrut++;
                updateNomorNotaLabel();
                renderMenuGrid();
                refreshNota();
            }
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void updateNomorNotaLabel() {
        String tgl = new SimpleDateFormat("yyMMdd").format(new Date());
        lblNoNota.setText(String.format("No. POS-%s-%03d", tgl, nomorNotaUrut));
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

    private JTextField createInputField() {
        JTextField tf = new JTextField();
        tf.setFont(FONT_SUBTITLE);
        tf.setForeground(TEXT_DARK);
        tf.setBackground(Color.WHITE);
        Border line = BorderFactory.createLineBorder(BORDER_INPUT, 1);
        Border pad = BorderFactory.createEmptyBorder(6, 10, 6, 10);
        tf.setBorder(BorderFactory.createCompoundBorder(line, pad));
        return tf;
    }

    private JButton createDarkButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BOLD_SMALL);
        btn.setBackground(BG_PILL_ACTIVE);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
        return btn;
    }

    private JButton createOutlineButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BOLD_SMALL);
        btn.setBackground(Color.WHITE);
        btn.setForeground(TEXT_DARK);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_INPUT, 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return btn;
    }

    private JButton createFilterButton(String text, boolean active) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BOLD_SMALL);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        styleFilterButton(btn, active);
        return btn;
    }

    private void styleFilterButton(JButton btn, boolean active) {
        if (active) {
            btn.setBackground(BG_PILL_ACTIVE);
            btn.setForeground(Color.WHITE);
            btn.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        } else {
            btn.setBackground(Color.WHITE);
            btn.setForeground(TEXT_DARK);
            btn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_INPUT, 1),
                    BorderFactory.createEmptyBorder(5, 11, 5, 11)
            ));
        }
    }

    private JButton createMiniButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BOLD_SMALL);
        btn.setBackground(BG_PLACEHOLDER);
        btn.setForeground(TEXT_DARK);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(BORDER_INPUT, 1));
        btn.setPreferredSize(new Dimension(24, 24));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
