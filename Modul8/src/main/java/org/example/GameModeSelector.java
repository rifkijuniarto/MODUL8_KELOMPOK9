import javax.swing.*;
import java.awt.*;

public class GameModeSelector extends JFrame {

    public GameModeSelector() {
        // Pengaturan Jendela Utama (Frame)
        setTitle("Game Launcher - Kelompok 09 Shift 2");
        setSize(420, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Posisi tengah layar
        setResizable(false);

        // Panel Utama dengan Background Gelap
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(15, 23, 42));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Judul & Watermark
        JLabel lblJudul = new JLabel("PILIH MODE GAME");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblJudul.setForeground(Color.WHITE);
        lblJudul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblWatermark = new JLabel("Kelompok 09 Shift 2");
        lblWatermark.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblWatermark.setForeground(new Color(147, 197, 253));
        lblWatermark.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Panel Form Card
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new GridLayout(0, 1, 5, 8));
        cardPanel.setBackground(new Color(30, 41, 59));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Komponen Input Nickname
        JLabel lblNama = new JLabel("Nickname Player:");
        lblNama.setForeground(Color.WHITE);
        lblNama.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JTextField txtNama = new JTextField();
        txtNama.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Komponen Pilihan Mode (RadioButton)
        JLabel lblMode = new JLabel("Tingkat Kesulitan:");
        lblMode.setForeground(Color.WHITE);
        lblMode.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JRadioButton rbEasy = new JRadioButton("Easy");
        JRadioButton rbNormal = new JRadioButton("Normal", true); // Default terpilih
        JRadioButton rbHard = new JRadioButton("Hard");
        JRadioButton rbWNI = new JRadioButton("WNI");

        // Mengelompokkan RadioButton agar hanya bisa pilih satu
        ButtonGroup groupMode = new ButtonGroup();
        JRadioButton[] radios = {rbEasy, rbNormal, rbHard, rbWNI};
        for (JRadioButton rb : radios) {
            rb.setBackground(new Color(30, 41, 59));
            rb.setForeground(Color.WHITE);
            rb.setFont(new Font("Segoe UI", Font.BOLD, 13));
            rb.setFocusPainted(false);
            groupMode.add(rb);
        }

        // Komponen CheckBox Tambahan
        JCheckBox cbHardcore = new JCheckBox("Mode Permadeath (1 Nyawa)");
        cbHardcore.setBackground(new Color(30, 41, 59));
        cbHardcore.setForeground(new Color(253, 224, 71));
        cbHardcore.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cbHardcore.setFocusPainted(false);

        // Tombol Mulai
        JButton btnMulai = new JButton("Mulai Permainan");
        btnMulai.setBackground(new Color(37, 99, 235));
        btnMulai.setForeground(Color.WHITE);
        btnMulai.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnMulai.setFocusPainted(false);
        btnMulai.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Area Teks Output Hasil
        JTextArea txtHasil = new JTextArea("Pilih mode game lalu klik Mulai...");
        txtHasil.setEditable(false);
        txtHasil.setLineWrap(true);
        txtHasil.setWrapStyleWord(true);
        txtHasil.setBackground(new Color(15, 23, 42));
        txtHasil.setForeground(new Color(134, 239, 172));
        txtHasil.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtHasil.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Event Handling Tombol
        btnMulai.addActionListener(e -> {
            String nama = txtNama.getText().trim();
            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nickname wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String mode = "";
            String ket = "";

            if (rbEasy.isSelected()) {
                mode = "EASY";
                ket = "Musuh lambat, HP 200%, santai.";
            } else if (rbNormal.isSelected()) {
                mode = "NORMAL";
                ket = "Standar permainan, HP 100%.";
            } else if (rbHard.isSelected()) {
                mode = "HARD";
                ket = "Musuh agresif, HP 50%, resource tipis.";
            } else if (rbWNI.isSelected()) {
                mode = "WNI";
                ket = "Ekstrem! Tanpa tutorial, pajak tinggi, boss muncul random, sinyal sering hilang.";
            }

            if (cbHardcore.isSelected()) {
                ket += " [PERMADEATH AKTIF]";
            }

            txtHasil.setText("Player: " + nama + "\nMode: " + mode + "\nInfo: " + ket);
        });

        // Memasukkan semua komponen ke Card Panel
        cardPanel.add(lblNama);
        cardPanel.add(txtNama);
        cardPanel.add(lblMode);
        cardPanel.add(rbEasy);
        cardPanel.add(rbNormal);
        cardPanel.add(rbHard);
        cardPanel.add(rbWNI);
        cardPanel.add(cbHardcore);
        cardPanel.add(btnMulai);

        // Menyusun ke Panel Utama
        mainPanel.add(lblJudul);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        mainPanel.add(lblWatermark);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        mainPanel.add(cardPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        mainPanel.add(txtHasil);

        add(mainPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GameModeSelector().setVisible(true);
        });
    }
}