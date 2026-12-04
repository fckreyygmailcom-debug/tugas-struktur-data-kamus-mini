import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.HashMap;

public class KamusMini extends JFrame {

    // ==============================
    // 1. DEKLARASI VARIABEL
    // ==============================

    private HashMap<String, String> inggrisIndonesia =
            new HashMap<>();

    private HashMap<String, String> indonesiaInggris =
            new HashMap<>();

    private JTextField txtKata;
    private JLabel lblHasil;
    private JLabel lblStatus;
    private JLabel lblInput;

    private JComboBox<String> cmbBahasa;

    private Color biru = new Color(55, 105, 220);
    private Color teks = new Color(35, 48, 75);


    // ==============================
    // 2. CONSTRUCTOR
    // ==============================

    public KamusMini() {

        isiKamus();

        setTitle("Kamus Mini - Translator");
        setSize(600, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Background utama
        GradientPanel background = new GradientPanel();
        background.setLayout(new GridBagLayout());

        // Panel utama
        JPanel card = new JPanel(new GridBagLayout());

        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(470, 650));

        card.setBorder(new CompoundBorder(
                new LineBorder(
                        new Color(225, 230, 240), 1, true
                ),
                new EmptyBorder(25, 35, 25, 35)
        ));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.insets = new Insets(5, 0, 5, 0);


        // ==============================
        // 3. HEADER APLIKASI
        // ==============================

        JLabel ikon = new JLabel("📚");
        ikon.setFont(new Font(
                "Segoe UI Emoji", Font.PLAIN, 42
        ));
        ikon.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        card.add(ikon, gbc);


        JLabel judul = new JLabel("Kamus Mini");

        judul.setFont(new Font(
                "Arial", Font.BOLD, 30
        ));

        judul.setForeground(teks);
        judul.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 3, 0);
        card.add(judul, gbc);


        JLabel subJudul = new JLabel(
                "English  ↔  Indonesia"
        );

        subJudul.setFont(new Font(
                "Arial", Font.PLAIN, 15
        ));

        subJudul.setForeground(Color.GRAY);
        subJudul.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 25, 0);
        card.add(subJudul, gbc);


        // ==============================
        // 4. PILIHAN BAHASA
        // ==============================

        JLabel labelBahasa = buatLabel("Pilih Bahasa");

        gbc.gridy = 3;
        gbc.insets = new Insets(5, 0, 8, 0);
        card.add(labelBahasa, gbc);


        String[] pilihanBahasa = {
                "English → Indonesia",
                "Indonesia → English"
        };

        cmbBahasa = new JComboBox<>(pilihanBahasa);

        cmbBahasa.setFont(new Font(
                "Arial", Font.PLAIN, 14
        ));

        cmbBahasa.setBackground(Color.WHITE);
        cmbBahasa.setPreferredSize(
                new Dimension(350, 45)
        );

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 20, 0);
        card.add(cmbBahasa, gbc);


        // ==============================
        // 5. KOLOM INPUT
        // ==============================

        lblInput = buatLabel(
                "Masukkan Kata Bahasa Inggris"
        );

        gbc.gridy = 5;
        gbc.insets = new Insets(5, 0, 8, 0);
        card.add(lblInput, gbc);


        txtKata = new JTextField();

        txtKata.setFont(new Font(
                "Arial", Font.PLAIN, 16
        ));

        txtKata.setPreferredSize(
                new Dimension(350, 48)
        );

        txtKata.setBorder(new CompoundBorder(
                new LineBorder(
                        new Color(210, 218, 230), 1, true
                ),
                new EmptyBorder(8, 12, 8, 12)
        ));

        txtKata.setToolTipText(
                "Masukkan kata yang ingin diterjemahkan"
        );

        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 20, 0);
        card.add(txtKata, gbc);


        // ==============================
        // 6. TOMBOL TERJEMAHKAN
        // ==============================

        JButton btnTerjemahkan = new JButton(
                "TERJEMAHKAN  →"
        );

        btnTerjemahkan.setFont(new Font(
                "Arial", Font.BOLD, 14
        ));

        btnTerjemahkan.setForeground(Color.WHITE);
        btnTerjemahkan.setBackground(biru);

        btnTerjemahkan.setFocusPainted(false);
        btnTerjemahkan.setBorderPainted(false);

        btnTerjemahkan.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );

        btnTerjemahkan.setPreferredSize(
                new Dimension(350, 48)
        );

        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 25, 0);
        card.add(btnTerjemahkan, gbc);


        // ==============================
        // 7. PANEL HASIL TERJEMAHAN
        // ==============================

        JPanel panelHasil = new JPanel(
                new BorderLayout(0, 12)
        );

        panelHasil.setBackground(
                new Color(240, 245, 255)
        );

        panelHasil.setBorder(new CompoundBorder(
                new LineBorder(
                        new Color(215, 225, 245), 1, true
                ),
                new EmptyBorder(18, 18, 18, 18)
        ));

        panelHasil.setPreferredSize(
                new Dimension(350, 125)
        );


        JLabel labelHasil = new JLabel(
                "HASIL TERJEMAHAN"
        );

        labelHasil.setFont(new Font(
                "Arial", Font.BOLD, 11
        ));

        labelHasil.setForeground(
                new Color(90, 110, 150)
        );


        lblHasil = new JLabel(
                "<html><div style='width:300px;'>"
                        + "Hasil akan muncul di sini"
                        + "</div></html>"
        );

        lblHasil.setFont(new Font(
                "Arial", Font.BOLD, 20
        ));

        lblHasil.setForeground(
                new Color(40, 75, 150)
        );


        panelHasil.add(
                labelHasil, BorderLayout.NORTH
        );

        panelHasil.add(
                lblHasil, BorderLayout.CENTER
        );


        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 15, 0);
        card.add(panelHasil, gbc);


        // ==============================
        // 8. STATUS APLIKASI
        // ==============================

        lblStatus = new JLabel(
                "Siap menerjemahkan kata"
        );

        lblStatus.setFont(new Font(
                "Arial", Font.PLAIN, 12
        ));

        lblStatus.setForeground(Color.GRAY);

        lblStatus.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        gbc.gridy = 9;
        gbc.insets = new Insets(5, 0, 0, 0);
        card.add(lblStatus, gbc);


        // ==============================
        // 9. AKSI TOMBOL
        // ==============================

        btnTerjemahkan.addActionListener(
                e -> terjemahkan()
        );

        txtKata.addActionListener(
                e -> terjemahkan()
        );


        // Mengubah pilihan bahasa

        cmbBahasa.addActionListener(e -> {

            if (cmbBahasa.getSelectedIndex() == 0) {

                lblInput.setText(
                        "Masukkan Kata Bahasa Inggris"
                );

            } else {

                lblInput.setText(
                        "Masukkan Kata Bahasa Indonesia"
                );
            }

            txtKata.setText("");

            lblHasil.setText(
                    "<html><div style='width:300px;'>"
                            + "Hasil akan muncul di sini"
                            + "</div></html>"
            );

            lblStatus.setText(
                    "Siap menerjemahkan kata"
            );

        });


        // ==============================
        // 10. MENAMPILKAN APLIKASI
        // ==============================

        background.add(card);
        add(background);

        setVisible(true);
    }


    // ==============================
    // 11. METHOD MEMBUAT LABEL
    // ==============================

    private JLabel buatLabel(String tulisan) {

        JLabel label = new JLabel(tulisan);

        label.setFont(new Font(
                "Arial", Font.BOLD, 14
        ));

        label.setForeground(
                new Color(55, 65, 85)
        );

        return label;
    }


    // ==============================
    // 12. METHOD MENGISI KAMUS
    // ==============================

    public void isiKamus() {

        String[][] data = {

                {"apple","apel"},
                {"book","buku"},
                {"house","rumah"},
                {"water","air"},
                {"food","makanan"},
                {"school","sekolah"},
                {"teacher","guru"},
                {"student","siswa"},
                {"friend","teman"},
                {"family","keluarga"},
                {"mother","ibu"},
                {"father","ayah"},
                {"brother","saudara laki-laki"},
                {"sister","saudara perempuan"},
                {"child","anak"},
                {"man","pria"},
                {"woman","wanita"},
                {"day","hari"},
                {"night","malam"},
                {"morning","pagi"},
                {"evening","sore"},
                {"today","hari ini"},
                {"tomorrow","besok"},
                {"yesterday","kemarin"},
                {"time","waktu"},
                {"year","tahun"},
                {"month","bulan"},
                {"week","minggu"},
                {"work","pekerjaan"},
                {"eat","makan"},
                {"drink","minum"},
                {"sleep","tidur"},
                {"walk","berjalan"},
                {"run","berlari"},
                {"read","membaca"},
                {"write","menulis"},
                
                {"speak","berbicara"},
                {"listen","mendengarkan"},
                {"see","melihat"},
                {"hear","mendengar"},
                {"go","pergi"},
                {"come","datang"},
                {"buy","membeli"},
                {"sell","menjual"},
                {"give","memberi"},
                {"take","mengambil"},
                {"make","membuat"},
                {"use","menggunakan"},
                {"learn","belajar"},
                {"big","besar"},
                {"small","kecil"},
                {"long","panjang"},
                {"short","pendek"},
                {"high","tinggi"},
                {"low","rendah"},
                {"good","baik"},
                {"bad","buruk"},
                {"happy","senang"},
                {"sad","sedih"},
                {"beautiful","cantik"},
                {"clean","bersih"},
                {"dirty","kotor"},
                {"hot","panas"},
                {"cold","dingin"},
                {"new","baru"},
                {"old","tua"},
                {"young","muda"},
                {"easy","mudah"},
                {"difficult","sulit"},
                {"fast","cepat"},
                {"slow","lambat"},
                {"strong","kuat"},
                {"weak","lemah"},
                {"open","buka"},
                {"close","tutup"},
                {"start","mulai"},
                {"finish","selesai"},
                {"computer","komputer"},
                {"phone","telepon"},
                {"table","meja"},
                {"chair","kursi"},
                {"door","pintu"},
                {"window","jendela"},
                {"car","mobil"},
                {"motorcycle","sepeda motor"},
                {"bicycle","sepeda"},
                {"road","jalan"},
                {"city","kota"},
                {"village","desa"},
                {"country","negara"},
                {"language","bahasa"},
                {"name","nama"},
                {"question","pertanyaan"},
                {"answer","jawaban"},
                {"love","cinta"},
                {"peace","damai"},
                {"help","membantu"},
                {"money","uang"},
                {"waterfall","air terjun"},
                {"music","musik"}

        };


        // Memasukkan data ke dua HashMap

        for (String[] kata : data) {

            inggrisIndonesia.put(
                    kata[0], kata[1]
            );

            indonesiaInggris.put(
                    kata[1], kata[0]
            );
        }

    }


    // ==============================
    // 13. METHOD MENERJEMAHKAN
    // ==============================

    public void terjemahkan() {

        try {

            String kata = txtKata.getText()
                    .trim()
                    .toLowerCase();

            // Memeriksa input kosong

            if (kata.isEmpty()) {

                tampilkanHasil("Belum ada kata");

                lblStatus.setText(
                        "Masukkan kata terlebih dahulu"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Silakan masukkan kata terlebih dahulu!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            String hasil;

            // English ke Indonesia

            if (cmbBahasa.getSelectedIndex() == 0) {

                hasil = inggrisIndonesia.get(kata);

            }

            // Indonesia ke English

            else {

                hasil = indonesiaInggris.get(kata);

            }


            // Memeriksa hasil terjemahan

            if (hasil == null) {

                tampilkanHasil("Tidak ditemukan");

                lblStatus.setText(
                        "Kata tidak tersedia di kamus"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Kata tidak ditemukan dalam kamus!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );

            }

            // Jika kata ditemukan

            else {

                tampilkanHasil(hasil);

                lblStatus.setText(
                        "Terjemahan berhasil ditemukan"
                );

            }

        }

        catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Terjadi kesalahan: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

        }

    }


    // ==============================
    // 14. METHOD MENAMPILKAN HASIL
    // ==============================

    private void tampilkanHasil(String hasil) {

        lblHasil.setText(
                "<html><div style='width:300px;'>"
                        + hasil
                        + "</div></html>"
        );

    }


    // ==============================
    // 15. BACKGROUND GRADASI
    // ==============================

    class GradientPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;

            g2.setRenderingHint(
                    RenderingHints.KEY_RENDERING,
                    RenderingHints.VALUE_RENDER_QUALITY
            );

            GradientPaint gradient = new GradientPaint(
                    0, 0,
                    new Color(40, 75, 170),

                    getWidth(), getHeight(),
                    new Color(125, 75, 190)
            );

            g2.setPaint(gradient);

            g2.fillRect(
                    0, 0,
                    getWidth(), getHeight()
            );

        }

    }


    // ==============================
    // 16. MAIN METHOD
    // ==============================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new KamusMini();

        });

    }

}