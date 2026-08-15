import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;
import java.util.List;

/**
 * Aplikasi Utama GUI Java Swing: Plesiran Yuk (Dengan Multiple Origin Dinamis
 * dari JSON Array)
 * Dikembangkan untuk Ujian Akhir Semester (UAS) Pemrograman Berorientasi Objek.
 */
public class App extends JFrame {

    // --- Modern Design System Tokens (Tailwind Slate / Modern Emerald Theme) ---
    private static final Color COLOR_MAIN_BG = new Color(248, 250, 252); // #F8FAFC
    private static final Color COLOR_CARD_BG = new Color(255, 255, 255); // #FFFFFF
    private static final Color COLOR_CARD_BORDER = new Color(226, 232, 240); // #E2E8F0
    private static final Color COLOR_INPUT_BORDER = new Color(148, 163, 184); // #94A3B8 (Slate 400 - Tegas & Jelas)
    private static final Color COLOR_HEADER_BG = new Color(15, 23, 42); // #0F172A (Slate 900)
    private static final Color COLOR_TEXT_MAIN = new Color(30, 41, 59); // #1E293B (Slate 800)
    private static final Color COLOR_TEXT_MUTED = new Color(100, 116, 139); // #64748B (Slate 500)
    private static final Color COLOR_EMERALD = new Color(16, 185, 129); // #10B981 (Emerald Green)
    private static final Color COLOR_PRICE_RED = new Color(225, 29, 72); // #E11D48

    private static final Font FONT_HEADER_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_SECTION = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_LABEL_BOLD = new Font("Segoe UI", Font.BOLD, 13);

    // Penangan File & Konfigurasi
    private ConfigHandler configHandler;
    private FileHandler fileHandler;

    private List<Destination> destinations;
    private Destination selectedDestination;

    // Component Form Kiri & Header
    private JComboBox<String> comboOrigin;
    private JTextField txtNama;
    private JPanel panelRadioKota;
    private ButtonGroup bgKota;
    private JLabel lblDeskripsiWisata;
    private JSpinner spinDewasa;
    private JSpinner spinAnak;
    private JSpinner spinDurasi;

    // Component Panel Kanan (Slideshow & Preview)
    private JPanel slideshowPanel;
    private TitledBorder slideshowBorder;
    private JLabel lblImageContainer;
    private Timer slideshowTimer;
    private int currentImageIndex = 0;

    // Component Informasi Harga & Output
    private JLabel lblHargaDewasa;
    private JLabel lblHargaAnak;
    private JLabel lblDurasiInfo;
    private JLabel lblSubtotal;
    private JLabel lblDiskon;
    private JLabel lblTotalBayar;

    // Tombol Aksi Bawah
    private JButton btnProses;
    private JButton btnReset;
    private JButton btnLihatLog;

    public App() {
        // Inisialisasi Handler File menggunakan Smart Locator
        configHandler = new ConfigHandler("destinations.json");
        fileHandler = new FileHandler(configHandler.getBaseDir(), "transaksi.txt");

        // Memuat Data Konfigurasi JSON (Array Multiple Origin & Destinasi)
        destinations = configHandler.loadDestinations();

        // Set Up Look and Feel (System Look and Feel)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("ComboBox.focus", new Color(0, 0, 0, 0));
            UIManager.put("RadioButton.focus", new Color(0, 0, 0, 0));
            UIManager.put("Button.focus", new Color(0, 0, 0, 0));
        } catch (Exception ignored) {
        }

        // Pengaturan Window Utama (Fixed Maximized)
        setTitle("Plesiran Yuk! Tiket Mudah, Liburan Meriah.");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(false);

        // Layout Utama
        JPanel contentPane = new JPanel(new BorderLayout(14, 14));
        contentPane.setBackground(COLOR_MAIN_BG);
        contentPane.setBorder(new EmptyBorder(16, 16, 16, 16));
        setContentPane(contentPane);

        // 1. Header Banner
        contentPane.add(createHeaderPanel(), BorderLayout.NORTH);

        // 2. Center Panel (Split Kiri Input, Kanan Preview/Harga)
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        centerPanel.setOpaque(false);
        centerPanel.add(createFormInputPanel());
        centerPanel.add(createPreviewHargaPanel());
        contentPane.add(centerPanel, BorderLayout.CENTER);

        // 3. Bottom Action Buttons Panel
        contentPane.add(createBottomActionPanel(), BorderLayout.SOUTH);

        // 4. Inisialisasi Timer Slideshow Otomatis (4 detik)
        slideshowTimer = new Timer(4000, e -> nextImage());
        slideshowTimer.start();

        // 5. Pilih Destinasi Pertama secara Default
        if (!destinations.isEmpty()) {
            updateSelectedDestination(destinations.get(0));
        } else {
            JOptionPane.showMessageDialog(this,
                    "Peringatan: Data destinasi tidak dapat dimuat!\nLokasi file yang dicari: "
                            + configHandler.getConfigFile().getAbsolutePath(),
                    "Gagal Memuat Konfigurasi", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Membuat Panel Header Atas
     */
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 5));
        panel.setBackground(COLOR_HEADER_BG);
        panel.setBorder(new EmptyBorder(14, 22, 14, 22));

        JLabel lblTitle = new JLabel("PLESIRAN YUK!");
        lblTitle.setFont(FONT_HEADER_TITLE);
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSubTitle = new JLabel("Tiket Mudah, Liburan Meriah.");
        lblSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubTitle.setForeground(new Color(203, 213, 225));

        panel.add(lblTitle, BorderLayout.WEST);
        panel.add(lblSubTitle, BorderLayout.EAST);
        return panel;
    }

    /**
     * Event Handler ketika pilihan titik asal keberangkatan diubah pada dropdown
     */
    private void onOriginChanged(String newOrigin) {
        configHandler.setOrigin(newOrigin);
        destinations = configHandler.getDestinationsForOrigin(newOrigin);
        rebuildDestinationRadioButtons();
    }

    /**
     * Helper untuk membuat Card Panel mengambang (Floating Card UI)
     */
    private JPanel createCardPanel(String sectionTitle) {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(COLOR_CARD_BG);
        card.setBorder(new CompoundBorder(
                new LineBorder(COLOR_CARD_BORDER, 1, true),
                new EmptyBorder(14, 16, 14, 16)));

        if (sectionTitle != null && !sectionTitle.isEmpty()) {
            JLabel lblHeader = new JLabel(sectionTitle);
            lblHeader.setFont(FONT_SECTION);
            lblHeader.setForeground(COLOR_HEADER_BG);
            lblHeader.setBorder(new EmptyBorder(0, 0, 8, 0));
            card.add(lblHeader, BorderLayout.NORTH);
        }

        return card;
    }

    /**
     * Membuat Panel Input Kiri (Form Data, Deskripsi Paket Wisata & Multiplier
     * Durasi)
     */
    private JPanel createFormInputPanel() {
        JPanel card = createCardPanel("FORM PEMESANAN TIKET");

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        // --- 1. Keberangkatan (Dropdown Multiple Origin) ---
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.35;
        JLabel lblOrigin = new JLabel("Keberangkatan:");
        lblOrigin.setFont(FONT_LABEL_BOLD);
        lblOrigin.setForeground(COLOR_TEXT_MAIN);
        formPanel.add(lblOrigin, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.65;
        comboOrigin = new JComboBox<>();
        List<String> origins = configHandler.getOrigins();
        for (String o : origins) {
            comboOrigin.addItem(o);
        }
        if (comboOrigin.getItemCount() > 0) {
            comboOrigin.setSelectedItem(configHandler.getOrigin());
        }
        comboOrigin.setFont(FONT_LABEL_BOLD);
        comboOrigin.setBackground(Color.WHITE);
        comboOrigin.setForeground(COLOR_TEXT_MAIN);
        comboOrigin.setFocusable(false);
        comboOrigin.setBorder(
                new CompoundBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true), new EmptyBorder(4, 6, 4, 6)));

        comboOrigin.addActionListener(e -> {
            String selectedOrig = (String) comboOrigin.getSelectedItem();
            if (selectedOrig != null) {
                onOriginChanged(selectedOrig);
            }
        });
        formPanel.add(comboOrigin, gbc);

        // --- 2. Data Pemesan (Nama) ---
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.35;
        JLabel lblNama = new JLabel("Nama Pemesan:");
        lblNama.setFont(FONT_LABEL_BOLD);
        lblNama.setForeground(COLOR_TEXT_MAIN);
        formPanel.add(lblNama, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.65;
        txtNama = new JTextField();
        txtNama.setFont(FONT_LABEL);
        txtNama.setBorder(new CompoundBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true), new EmptyBorder(6, 8, 6, 8)));
        formPanel.add(txtNama, gbc);

        // --- 2. Pilih Kota Destinasi ---
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panelRadioKota = new JPanel(new GridLayout(0, 2, 8, 8));
        panelRadioKota.setOpaque(false);
        panelRadioKota.setBorder(new CompoundBorder(
                BorderFactory.createTitledBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true),
                        "Pilih Kota Tujuan Wisata",
                        TitledBorder.LEFT, TitledBorder.TOP, FONT_LABEL_BOLD, COLOR_TEXT_MAIN),
                new EmptyBorder(6, 8, 6, 8)));

        rebuildDestinationRadioButtons();
        formPanel.add(panelRadioKota, gbc);

        // --- 3. Deskripsi Singkat Paket Wisata ---
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        lblDeskripsiWisata = new JLabel("", SwingConstants.LEFT);
        lblDeskripsiWisata.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDeskripsiWisata.setForeground(new Color(3, 105, 161)); // Dark Sky Blue
        lblDeskripsiWisata.setBackground(new Color(240, 249, 255)); // Light Blue BG
        lblDeskripsiWisata.setOpaque(true);
        lblDeskripsiWisata.setBorder(new CompoundBorder(
                new LineBorder(new Color(186, 230, 253), 1, true),
                new EmptyBorder(8, 10, 8, 10)));
        formPanel.add(lblDeskripsiWisata, gbc);

        // --- 4. Detail Pemesanan Tiket & Multiplier Durasi Wisata (Hari) ---
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        JPanel panelTiket = new JPanel(new GridLayout(3, 2, 10, 8));
        panelTiket.setOpaque(false);
        panelTiket.setBorder(new CompoundBorder(
                BorderFactory.createTitledBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true),
                        "Jumlah Tiket & Durasi Wisata",
                        TitledBorder.LEFT, TitledBorder.TOP, FONT_LABEL_BOLD, COLOR_TEXT_MAIN),
                new EmptyBorder(6, 8, 6, 8)));

        spinDewasa = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        spinAnak = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        spinDurasi = new JSpinner(new SpinnerNumberModel(1, 1, 30, 1)); // Default 1 Hari, min 1, max 30

        spinDewasa.setBorder(
                new CompoundBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true), new EmptyBorder(2, 4, 2, 4)));
        spinAnak.setBorder(
                new CompoundBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true), new EmptyBorder(2, 4, 2, 4)));
        spinDurasi.setBorder(
                new CompoundBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true), new EmptyBorder(2, 4, 2, 4)));

        spinDewasa.setFont(FONT_LABEL_BOLD);
        spinAnak.setFont(FONT_LABEL_BOLD);
        spinDurasi.setFont(FONT_LABEL_BOLD);

        // Matikan input ketik keyboard - Pengguna wajib klik tombol panah atas/bawah
        disableSpinnerKeyboardInput(spinDewasa);
        disableSpinnerKeyboardInput(spinAnak);
        disableSpinnerKeyboardInput(spinDurasi);

        JLabel lblDew = new JLabel("Tiket Dewasa:");
        lblDew.setFont(FONT_LABEL);
        panelTiket.add(lblDew);
        panelTiket.add(spinDewasa);

        JLabel lblAnk = new JLabel("Tiket Anak-anak:");
        lblAnk.setFont(FONT_LABEL);
        panelTiket.add(lblAnk);
        panelTiket.add(spinAnak);

        JLabel lblDur = new JLabel("Durasi Wisata (Hari):");
        lblDur.setFont(FONT_LABEL_BOLD);
        lblDur.setForeground(COLOR_TEXT_MAIN);
        panelTiket.add(lblDur);
        panelTiket.add(spinDurasi);

        formPanel.add(panelTiket, gbc);

        // --- 5. Informasi Ketentuan Pemesanan & Kebijakan Pembatalan Tiket ---
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        JPanel panelKetentuan = new JPanel(new GridLayout(0, 1, 8, 6));
        panelKetentuan.setOpaque(false);
        panelKetentuan.setBorder(new CompoundBorder(
                BorderFactory.createTitledBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true),
                        "Ketentuan Pemesanan & Kebijakan Pembatalan Tiket",
                        TitledBorder.LEFT, TitledBorder.TOP, FONT_LABEL_BOLD, COLOR_TEXT_MAIN),
                new EmptyBorder(8, 10, 8, 10)));

        JLabel lblK1 = createInfoBadge("Nama pemesan wajib sesuai ID. Tiket anak berlaku untuk usia 2 - 11 tahun.");
        JLabel lblK2 = createInfoBadge(
                "Diskon 10% (min Rp 5jt) & 15% (min Rp 15jt) terhitung otomatis saat pemesanan.");
        JLabel lblK3 = createInfoBadge("Gratis ubah tanggal wisata (reschedule) maksimal H-30 keberangkatan.");
        JLabel lblK4 = createInfoBadge("Kebijakan Refund: 75% (H-30), 50% (H-14), dan Non-refundable (H-7/Hari H).");

        panelKetentuan.add(lblK1);
        panelKetentuan.add(lblK2);
        panelKetentuan.add(lblK3);
        panelKetentuan.add(lblK4);

        formPanel.add(panelKetentuan, gbc);

        // Tambahkan formPanel ke bagian NORTH card agar rapat ke atas
        card.add(formPanel, BorderLayout.NORTH);
        return card;
    }

    /**
     * Helper untuk membuat badge informasi kartu kecil
     */
    private JLabel createInfoBadge(String text) {
        JLabel label = new JLabel("<html><font color='#334155'>" + text + "</font></html>");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        label.setVerticalAlignment(SwingConstants.CENTER);
        label.setBackground(new Color(241, 245, 249)); // Slate 100
        label.setOpaque(true);
        label.setBorder(new CompoundBorder(
                new LineBorder(new Color(226, 232, 240), 1, true),
                new EmptyBorder(6, 10, 6, 10)));
        return label;
    }

    /**
     * Membangun ulang tombol pilihan kota tujuan berdasarkan origin yang sedang
     * dipilih
     */
    private void rebuildDestinationRadioButtons() {
        if (panelRadioKota == null)
            return;
        panelRadioKota.removeAll();
        bgKota = new ButtonGroup();

        for (Destination d : destinations) {
            JRadioButton rb = new JRadioButton(d.getCityName());
            rb.setFont(FONT_LABEL);
            rb.setOpaque(false);
            rb.setForeground(COLOR_TEXT_MAIN);
            rb.setFocusPainted(false);
            rb.addActionListener(e -> updateSelectedDestination(d));
            bgKota.add(rb);
            panelRadioKota.add(rb);

            if (destinations.indexOf(d) == 0) {
                rb.setSelected(true);
            }
        }
        panelRadioKota.revalidate();
        panelRadioKota.repaint();

        if (!destinations.isEmpty()) {
            updateSelectedDestination(destinations.get(0));
        } else {
            selectedDestination = null;
            if (lblDeskripsiWisata != null)
                lblDeskripsiWisata.setText("");
            if (lblImageContainer != null)
                lblImageContainer.setIcon(null);
            recalculateTotal();
        }
    }

    /**
     * Mematikan ketikan keyboard pada JSpinner sehingga pengguna wajib mengklik
     * panah atas/bawah.
     * Mengupdate kalkulasi secara otomatis setiap kali panah diklik.
     */
    private void disableSpinnerKeyboardInput(JSpinner spinner) {
        spinner.addChangeListener(e -> recalculateTotal());

        JComponent editor = spinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor) {
            JTextField textField = ((JSpinner.DefaultEditor) editor).getTextField();
            textField.setEditable(false);
            textField.setFocusable(false);
            textField.setBackground(Color.WHITE);
        }
    }

    /**
     * Membuat Panel Kanan (Preview Slideshow & Informasi Harga, Durasi & Diskon)
     */
    private JPanel createPreviewHargaPanel() {
        JPanel card = createCardPanel("INFORMASI WISATA & HARGA");

        JPanel bodyPanel = new JPanel(new BorderLayout(0, 10));
        bodyPanel.setOpaque(false);

        // --- 1. Sub-panel Slideshow ---
        slideshowPanel = new JPanel(new BorderLayout(6, 6));
        slideshowPanel.setOpaque(false);
        slideshowBorder = BorderFactory.createTitledBorder(new LineBorder(COLOR_CARD_BORDER, 1, true),
                "Galeri Wisata", TitledBorder.LEFT, TitledBorder.TOP, FONT_LABEL_BOLD, COLOR_TEXT_MAIN);
        slideshowPanel.setBorder(slideshowBorder);

        lblImageContainer = new JLabel("", SwingConstants.CENTER);
        lblImageContainer.setPreferredSize(new Dimension(600, 360));
        lblImageContainer.setBorder(new LineBorder(COLOR_CARD_BORDER, 1, true));
        lblImageContainer.setOpaque(true);
        lblImageContainer.setBackground(new Color(241, 245, 249));
        lblImageContainer.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                displayCurrentImage();
            }
        });
        slideshowPanel.add(lblImageContainer, BorderLayout.CENTER);

        bodyPanel.add(slideshowPanel, BorderLayout.NORTH);

        // --- 2. Sub-panel Rincian Harga & Diskon ---
        JPanel hargaPanel = new JPanel(new GridBagLayout());
        hargaPanel.setOpaque(false);
        hargaPanel.setBorder(new CompoundBorder(
                new LineBorder(COLOR_CARD_BORDER, 1, true),
                new EmptyBorder(10, 12, 10, 12)));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Judul Sub-panel Rincian Tarif
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel lblHeaderHarga = new JLabel("Rincian Tarif & Pembayaran");
        lblHeaderHarga.setFont(FONT_LABEL_BOLD);
        lblHeaderHarga.setForeground(COLOR_TEXT_MAIN);
        lblHeaderHarga.setBorder(new EmptyBorder(0, 0, 4, 0));
        hargaPanel.add(lblHeaderHarga, gbc);

        // Tiket Dewasa
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.4;
        JLabel lblD = new JLabel("Tiket Dewasa:");
        lblD.setFont(FONT_LABEL);
        hargaPanel.add(lblD, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.6;
        lblHargaDewasa = new JLabel("0 Tiket (Rp 0 / org / hari)", SwingConstants.RIGHT);
        lblHargaDewasa.setFont(FONT_LABEL_BOLD);
        lblHargaDewasa.setForeground(COLOR_TEXT_MAIN);
        hargaPanel.add(lblHargaDewasa, gbc);

        // Tiket Anak-anak
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.4;
        JLabel lblA = new JLabel("Tiket Anak-anak:");
        lblA.setFont(FONT_LABEL);
        hargaPanel.add(lblA, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0.6;
        lblHargaAnak = new JLabel("Rp 0 / org / hari", SwingConstants.RIGHT);
        lblHargaAnak.setFont(FONT_LABEL_BOLD);
        lblHargaAnak.setForeground(COLOR_TEXT_MAIN);
        hargaPanel.add(lblHargaAnak, gbc);

        // Durasi Wisata (Informasi Rincian)
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.4;
        JLabel lblDurTitle = new JLabel("Durasi Wisata:");
        lblDurTitle.setFont(FONT_LABEL);
        hargaPanel.add(lblDurTitle, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 0.6;
        lblDurasiInfo = new JLabel("1 Hari", SwingConstants.RIGHT);
        lblDurasiInfo.setFont(FONT_LABEL_BOLD);
        lblDurasiInfo.setForeground(COLOR_TEXT_MAIN);
        hargaPanel.add(lblDurasiInfo, gbc);

        // Subtotal
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.4;
        JLabel lblSubTitle = new JLabel("Subtotal:");
        lblSubTitle.setFont(FONT_LABEL);
        hargaPanel.add(lblSubTitle, gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.weightx = 0.6;
        lblSubtotal = new JLabel("Rp 0", SwingConstants.RIGHT);
        lblSubtotal.setFont(FONT_LABEL_BOLD);
        lblSubtotal.setForeground(COLOR_TEXT_MAIN);
        hargaPanel.add(lblSubtotal, gbc);

        // Diskon Promosi
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0.4;
        JLabel lblDiscTitle = new JLabel("Diskon Promo:");
        lblDiscTitle.setFont(FONT_LABEL);
        hargaPanel.add(lblDiscTitle, gbc);

        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.weightx = 0.6;
        lblDiskon = new JLabel("Rp 0 (0%)", SwingConstants.RIGHT);
        lblDiskon.setFont(FONT_LABEL_BOLD);
        lblDiskon.setForeground(COLOR_TEXT_MUTED);
        hargaPanel.add(lblDiskon, gbc);

        // Separator
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        hargaPanel.add(new JSeparator(), gbc);

        // Total Bayar
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        JLabel lblTotalTitle = new JLabel("TOTAL BAYAR:");
        lblTotalTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTotalTitle.setForeground(COLOR_HEADER_BG);
        hargaPanel.add(lblTotalTitle, gbc);

        gbc.gridx = 1;
        gbc.gridy = 7;
        lblTotalBayar = new JLabel("Rp 0", SwingConstants.RIGHT);
        lblTotalBayar.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTotalBayar.setForeground(COLOR_PRICE_RED);
        hargaPanel.add(lblTotalBayar, gbc);

        bodyPanel.add(hargaPanel, BorderLayout.CENTER);
        card.add(bodyPanel, BorderLayout.NORTH);
        return card;
    }

    /**
     * Membuat Panel Tombol Aksi Bawah
     */
    private JPanel createBottomActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 5));
        panel.setOpaque(false);

        btnLihatLog = new ModernButton("Lihat Log Transaksi", new Color(241, 245, 249), COLOR_TEXT_MAIN);
        btnLihatLog.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLihatLog.addActionListener(e -> showLogDialog());

        btnReset = new ModernButton("Reset Form", new Color(241, 245, 249), COLOR_TEXT_MAIN);
        btnReset.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnReset.addActionListener(e -> resetForm());

        // Tombol Proses Pemesanan
        btnProses = new ModernButton("PROSES PEMESANAN", COLOR_EMERALD, Color.WHITE);
        btnProses.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnProses.setPreferredSize(new Dimension(220, 42));
        btnProses.addActionListener(e -> processBooking());

        panel.add(btnLihatLog);
        panel.add(btnReset);
        panel.add(btnProses);
        return panel;
    }

    /**
     * Inner Class Komponen Tombol Kustom (ModernButton)
     */
    private static class ModernButton extends JButton {
        private Color normalBg;
        private Color hoverBg;
        private Color pressBg;

        public ModernButton(String text, Color bg, Color fg) {
            super(text);
            this.normalBg = bg;
            this.hoverBg = bg.darker();
            this.pressBg = bg.darker().darker();
            setFont(new Font("Segoe UI", Font.BOLD, 12));
            setForeground(fg);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (getModel().isPressed()) {
                g2.setColor(pressBg);
            } else if (getModel().isRollover()) {
                g2.setColor(hoverBg);
            } else {
                g2.setColor(normalBg);
            }

            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
            g2.setColor(normalBg.darker());
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);

            FontMetrics fm = g2.getFontMetrics();
            Rectangle bounds = fm.getStringBounds(getText(), g2).getBounds();
            int x = (getWidth() - bounds.width) / 2;
            int y = (getHeight() - bounds.height) / 2 + fm.getAscent();

            g2.setColor(getForeground());
            g2.setFont(getFont());
            g2.drawString(getText(), x, y);

            g2.dispose();
        }
    }

    /**
     * Memperbarui Destinasi Terpilih & Deskripsi Paket Wisata
     */
    private void updateSelectedDestination(Destination d) {
        this.selectedDestination = d;
        this.currentImageIndex = 0;

        if (d != null) {
            if (lblHargaDewasa != null)
                lblHargaDewasa.setText(d.getFormattedPriceAdult() + " / org / hari");
            if (lblHargaAnak != null)
                lblHargaAnak.setText(d.getFormattedPriceChild() + " / org / hari");
            if (lblDeskripsiWisata != null)
                lblDeskripsiWisata.setText("<html><b>" + d.getDescription() + "</b></html>");
            if (slideshowBorder != null && slideshowPanel != null) {
                slideshowBorder.setTitle("Galeri Wisata " + d.getCityName());
                slideshowPanel.repaint();
            }
        }

        displayCurrentImage();
        recalculateTotal();
    }

    /**
     * Mengkalkulasi ulang Total Bayar dan Diskon secara real-time dengan multiplier
     * Durasi Hari
     */
    private void recalculateTotal() {
        if (selectedDestination == null) {
            if (lblSubtotal != null)
                lblSubtotal.setText("Rp 0");
            if (lblDiskon != null)
                lblDiskon.setText("Rp 0 (0%)");
            if (lblTotalBayar != null)
                lblTotalBayar.setText("Rp 0");
            return;
        }

        int qtyDewasa = (spinDewasa != null) ? (Integer) spinDewasa.getValue() : 0;
        int qtyAnak = (spinAnak != null) ? (Integer) spinAnak.getValue() : 0;
        int durasiHari = (spinDurasi != null) ? (Integer) spinDurasi.getValue() : 1;

        if (lblHargaDewasa != null) {
            lblHargaDewasa.setText(qtyDewasa + " Tiket (" + selectedDestination.getFormattedPriceAdult() + " / org / hari)");
        }
        if (lblHargaAnak != null) {
            lblHargaAnak.setText(qtyAnak + " Tiket (" + selectedDestination.getFormattedPriceChild() + " / org / hari)");
        }

        if (lblDurasiInfo != null) {
            lblDurasiInfo.setText(durasiHari + " Hari");
        }

        int subtotalPerHari = (qtyDewasa * selectedDestination.getPriceAdult()) +
                (qtyAnak * selectedDestination.getPriceChild());
        int subtotal = subtotalPerHari * durasiHari;

        int discPercent = 0;
        if (subtotal >= 15_000_000) {
            discPercent = 15;
        } else if (subtotal >= 5_000_000) {
            discPercent = 10;
        }

        int discAmount = (subtotal * discPercent) / 100;
        int totalBayar = subtotal - discAmount;

        if (lblSubtotal != null)
            lblSubtotal.setText(Destination.formatRupiah(subtotal));

        if (lblDiskon != null) {
            if (discPercent > 0) {
                lblDiskon.setText("- " + Destination.formatRupiah(discAmount) + " (" + discPercent + "%)");
                lblDiskon.setForeground(COLOR_EMERALD); // Hijau untuk hemat diskon
            } else {
                lblDiskon.setText("Rp 0 (0%)");
                lblDiskon.setForeground(COLOR_TEXT_MUTED);
            }
        }

        if (lblTotalBayar != null)
            lblTotalBayar.setText(Destination.formatRupiah(totalBayar));
    }

    /**
     * Navigasi Slideshow Foto
     */
    private void displayCurrentImage() {
        if (selectedDestination == null || selectedDestination.getImages().isEmpty()) {
            if (lblImageContainer != null) {
                lblImageContainer.setIcon(null);
                lblImageContainer.setText("Tidak ada gambar");
            }
            return;
        }

        List<String> images = selectedDestination.getImages();
        if (currentImageIndex >= images.size())
            currentImageIndex = 0;
        if (currentImageIndex < 0)
            currentImageIndex = images.size() - 1;

        String imgPath = images.get(currentImageIndex);
        File imgFile = new File(configHandler.getBaseDir(), imgPath);
        if (!imgFile.exists()) {
            imgFile = ConfigHandler.resolveFile(imgPath);
        }

        int targetW = (lblImageContainer != null && lblImageContainer.getWidth() > 0) ? lblImageContainer.getWidth()
                : 600;
        int targetH = (lblImageContainer != null && lblImageContainer.getHeight() > 0) ? lblImageContainer.getHeight()
                : 360;

        if (imgFile.exists()) {
            ImageIcon icon = new ImageIcon(imgFile.getAbsolutePath());
            Image img = getCoverScaledImage(icon.getImage(), targetW, targetH);
            if (lblImageContainer != null) {
                lblImageContainer.setIcon(new ImageIcon(img));
                lblImageContainer.setText("");
            }
        } else {
            if (lblImageContainer != null) {
                lblImageContainer.setIcon(null);
                lblImageContainer.setText("Gambar tidak ditemukan: " + imgPath);
            }
        }
    }

    /**
     * Skalasi gambar dengan fitur Object-Fit: Cover (Memenuhi seluruh area kotak
     * tanpa margin kosong)
     */
    private Image getCoverScaledImage(Image srcImg, int targetW, int targetH) {
        int imgW = srcImg.getWidth(null);
        int imgH = srcImg.getHeight(null);
        if (imgW <= 0 || imgH <= 0)
            return srcImg;

        double scaleW = (double) targetW / imgW;
        double scaleH = (double) targetH / imgH;
        double scale = Math.max(scaleW, scaleH);

        int newW = (int) Math.round(imgW * scale);
        int newH = (int) Math.round(imgH * scale);

        java.awt.image.BufferedImage output = new java.awt.image.BufferedImage(targetW, targetH,
                java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = output.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int x = (targetW - newW) / 2;
        int y = (targetH - newH) / 2;

        g2.drawImage(srcImg, x, y, newW, newH, null);
        g2.dispose();
        return output;
    }

    private void nextImage() {
        if (selectedDestination == null)
            return;
        currentImageIndex++;
        displayCurrentImage();
    }

    /**
     * Memproses Pemesanan Tiket
     */
    private void processBooking() {
        String nama = txtNama.getText().trim();
        int qtyDewasa = (Integer) spinDewasa.getValue();
        int qtyAnak = (Integer) spinAnak.getValue();
        int durasiHari = (Integer) spinDurasi.getValue();
        String activeOrigin = configHandler.getOrigin();

        // Validasi
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Harap isi nama pemesan terlebih dahulu!", "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            txtNama.requestFocus();
            return;
        }

        if (qtyDewasa == 0 && qtyAnak == 0) {
            JOptionPane.showMessageDialog(this, "Pilih minimal 1 tiket (Dewasa atau Anak-anak)!", "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (selectedDestination == null) {
            JOptionPane.showMessageDialog(this, "Pilih kota tujuan terlebih dahulu!", "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Buat Objek Transaksi
        Transaction transaction = new Transaction(activeOrigin, nama, selectedDestination, qtyDewasa,
                qtyAnak, durasiHari);

        // Catat ke log
        boolean success = fileHandler.logTransaction(transaction);

        if (success) {
            // Tampilkan Bukti Invoice
            JTextArea textArea = new JTextArea(transaction.toInvoiceString());
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            textArea.setEditable(false);

            JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Pemesanan Berhasil!",
                    JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mencatat transaksi ke file log!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Reset Form
     */
    private void resetForm() {
        txtNama.setText("");
        if (comboOrigin != null && comboOrigin.getItemCount() > 0) {
            comboOrigin.setSelectedIndex(0);
        }
        spinDewasa.setValue(0);
        spinAnak.setValue(0);
        spinDurasi.setValue(1);
        recalculateTotal();
        txtNama.requestFocus();
    }

    /**
     * Tampilkan Riwayat Log Transaksi
     */
    private void showLogDialog() {
        File logFile = fileHandler.getLogFile();
        String content = "";
        if (logFile.exists()) {
            try {
                content = Files.readString(logFile.toPath());
            } catch (Exception e) {
                content = "Gagal membaca log: " + e.getMessage();
            }
        } else {
            content = "Belum ada transaksi yang tercatat.";
        }

        JTextArea textArea = new JTextArea(content, 18, 45);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);

        JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Riwayat Log Transaksi (transaksi.txt)",
                JOptionPane.PLAIN_MESSAGE);
    }

    /**
     * Main Method
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new App().setVisible(true);
        });
    }
}
