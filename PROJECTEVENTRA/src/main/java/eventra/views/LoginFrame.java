package eventra.views;

import java.awt.*;
import javax.swing.*;
import eventra.services.EventraService;

public class LoginFrame extends JFrame {
    private static final Color NAVY = new Color(16, 29, 54);
    private static final Color GOLD = new Color(217, 168, 73);
    private final JTextField username = new JTextField(18);
    private final JPasswordField password = new JPasswordField(18);

    public LoginFrame() {
        setTitle("EVENTRA | Sign in");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new GridLayout(1, 2));
        JPanel brand = new JPanel();
        brand.setBackground(NAVY);
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        brand.setBorder(BorderFactory.createEmptyBorder(70, 42, 40, 35));
        JLabel logo = new JLabel("EVENTRA");
        logo.setFont(new Font("SansSerif", Font.BOLD, 34));
        logo.setForeground(Color.WHITE);
        JLabel tagline = new JLabel("<html>Campus Event<br>Risk &amp; Readiness System</html>");
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 22));
        tagline.setForeground(GOLD);
        JLabel note = new JLabel("<html><br>Plan clearly. Coordinate confidently.<br>Deliver a safer campus event.</html>");
        note.setForeground(new Color(220, 226, 235));
        note.setFont(new Font("SansSerif", Font.PLAIN, 14));
        brand.add(logo); brand.add(Box.createVerticalStrut(22)); brand.add(tagline);
        brand.add(Box.createVerticalStrut(20)); brand.add(note);

        JPanel form = new JPanel();
        form.setBackground(Color.WHITE);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(BorderFactory.createEmptyBorder(85, 55, 50, 55));
        JLabel heading = new JLabel("Welcome back");
        heading.setFont(new Font("SansSerif", Font.BOLD, 27));
        JLabel sub = new JLabel("Masuk untuk mengelola kesiapan acara.");
        sub.setForeground(new Color(100, 110, 125));
        JLabel userLabel = new JLabel("Username");
        JLabel passLabel = new JLabel("Password");
        styleField(username); styleField(password);
        JButton loginButton = new JButton("MASUK");
        loginButton.setBackground(NAVY); loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false); loginButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        JLabel hint = new JLabel("Demo akun: admin / eventra123");
        hint.setForeground(new Color(125, 132, 144));
        loginButton.addActionListener(e -> doLogin());
        password.addActionListener(e -> doLogin());
        form.add(heading); form.add(Box.createVerticalStrut(10)); form.add(sub);
        form.add(Box.createVerticalStrut(35)); form.add(userLabel); form.add(Box.createVerticalStrut(7));
        form.add(username); form.add(Box.createVerticalStrut(18)); form.add(passLabel);
        form.add(Box.createVerticalStrut(7)); form.add(password); form.add(Box.createVerticalStrut(25));
        form.add(loginButton); form.add(Box.createVerticalStrut(15)); form.add(hint);
        root.add(brand); root.add(form); setContentPane(root);
    }
    private void styleField(JTextField field) {
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
    }
    private void doLogin() {
        String user = username.getText().trim();
        String pass = new String(password.getPassword());
        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan password wajib diisi.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if ("admin".equals(user) && "eventra123".equals(pass)) {
            new MainFrame(new EventraService()).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Username atau password salah.", "Login gagal", JOptionPane.ERROR_MESSAGE);
        }
    }
}