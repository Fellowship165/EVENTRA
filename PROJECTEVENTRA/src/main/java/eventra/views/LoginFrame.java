package eventra.views;

import eventra.services.EventraService;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class LoginFrame extends JFrame {
    private static final Color NAVY = new Color(16, 29, 54);
    private static final Color GOLD = new Color(217, 168, 73);
    private static final Color MUTED = new Color(105, 115, 130);

    private final JTextField username = new JTextField();
    private final JPasswordField password = new JPasswordField();

    public LoginFrame() {
        setTitle("EVENTRA | Sign in");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(880, 540);
        setMinimumSize(new Dimension(820, 500));
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new GridLayout(1, 2));
        root.setBackground(Color.WHITE);

        JPanel brand = new JPanel();
        brand.setBackground(NAVY);
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        brand.setBorder(new EmptyBorder(72, 48, 45, 38));

        JLabel logo = new JLabel("EVENTRA");
        logo.setFont(new Font("SansSerif", Font.BOLD, 35));
        logo.setForeground(Color.WHITE);
        JLabel accent = new JLabel("CAMPUS EVENT MANAGEMENT");
        accent.setFont(new Font("SansSerif", Font.BOLD, 10));
        accent.setForeground(GOLD);
        JLabel tagline = new JLabel("<html>Risk &amp; Readiness<br>System</html>");
        tagline.setFont(new Font("SansSerif", Font.BOLD, 27));
        tagline.setForeground(Color.WHITE);
        JLabel note = new JLabel("<html>Plan clearly. Coordinate confidently.<br>Deliver a safer campus event.</html>");
        note.setFont(new Font("SansSerif", Font.PLAIN, 14));
        note.setForeground(new Color(213, 221, 232));
        brand.add(logo);
        brand.add(Box.createVerticalStrut(9));
        brand.add(accent);
        brand.add(Box.createVerticalStrut(42));
        brand.add(tagline);
        brand.add(Box.createVerticalStrut(20));
        brand.add(note);
        brand.add(Box.createVerticalGlue());
        JLabel version = new JLabel("EVENTRA  •  PROJECT VERSION 1.0");
        version.setFont(new Font("SansSerif", Font.PLAIN, 10));
        version.setForeground(new Color(155, 168, 188));
        brand.add(version);

        JPanel form = new JPanel();
        form.setBackground(Color.WHITE);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(new EmptyBorder(78, 55, 55, 55));

        JLabel heading = new JLabel("Selamat datang");
        heading.setFont(new Font("SansSerif", Font.BOLD, 27));
        heading.setForeground(NAVY);
        JLabel sub = new JLabel("Masuk untuk mengelola kesiapan acara.");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sub.setForeground(MUTED);

        JLabel userLabel = fieldLabel("USERNAME");
        JLabel passLabel = fieldLabel("PASSWORD");
        styleField(username);
        styleField(password);

        JButton loginButton = new JButton("MASUK KE EVENTRA");
        loginButton.setBackground(NAVY);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        loginButton.setFocusPainted(false);
        loginButton.setBorder(new EmptyBorder(13, 16, 13, 16));
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        loginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(e -> doLogin());
        password.addActionListener(e -> doLogin());

        JLabel hint = new JLabel("<html><b>Akun demo</b><br>Username: admin<br>Password: eventra123</html>");
        hint.setFont(new Font("SansSerif", Font.PLAIN, 11));
        hint.setForeground(MUTED);

        form.add(heading);
        form.add(Box.createVerticalStrut(9));
        form.add(sub);
        form.add(Box.createVerticalStrut(37));
        form.add(userLabel);
        form.add(Box.createVerticalStrut(8));
        form.add(username);
        form.add(Box.createVerticalStrut(19));
        form.add(passLabel);
        form.add(Box.createVerticalStrut(8));
        form.add(password);
        form.add(Box.createVerticalStrut(26));
        form.add(loginButton);
        form.add(Box.createVerticalStrut(19));
        form.add(hint);

        root.add(brand);
        root.add(form);
        setContentPane(root);
        getRootPane().setDefaultButton(loginButton);
    }

    private JLabel fieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 10));
        label.setForeground(NAVY);
        return label;
    }

    private void styleField(JTextField field) {
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setPreferredSize(new Dimension(250, 40));
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(215, 221, 230)),
            new EmptyBorder(8, 11, 8, 11)));
    }

    private void doLogin() {
        String user = username.getText().trim();
        String pass = new String(password.getPassword());
        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan password wajib diisi.",
                "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if ("admin".equals(user) && "eventra123".equals(pass)) {
            new MainFrame(new EventraService()).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Username atau password salah.",
                "Login gagal", JOptionPane.ERROR_MESSAGE);
            password.setText("");
            password.requestFocusInWindow();
        }
    }
}