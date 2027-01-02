package eventra.views;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.List;
import java.util.Base64;

/**
 * EVENTRA - Campus Event Risk & Readiness System
 * Desktop prototype built with Java Swing. No external library is required.
 */
public class EventraApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) { }
            new LoginWindow().setVisible(true);
        });
    }
}

final class Palette {
    static final Color NAVY = new Color(24, 39, 64);
    static final Color NAVY_LIGHT = new Color(37, 56, 86);
    static final Color BG = new Color(245, 247, 250);
    static final Color WHITE = Color.WHITE;
    static final Color TEXT = new Color(38, 48, 65);
    static final Color MUTED = new Color(126, 137, 153);
    static final Color TEAL = new Color(31, 153, 139);
    static final Color BLUE = new Color(71, 119, 205);
    static final Color ORANGE = new Color(230, 155, 65);
    static final Color RED = new Color(207, 87, 87);
    static final Color LINE = new Color(229, 233, 239);
    private Palette() {}
}

final class LoginWindow extends JFrame {
    private final JTextField username = new JTextField("admin", 18);
    private final JPasswordField password = new JPasswordField("eventra123", 18);

    LoginWindow() {
        setTitle("EVENTRA | Sign in");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(880, 560);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new GridLayout(1, 2));
        root.setBackground(Palette.WHITE);

        JPanel hero = new JPanel();
        hero.setBackground(Palette.NAVY);
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBorder(new EmptyBorder(58, 48, 48, 42));
        JLabel brand = new JLabel("EVENTRA");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("SansSerif", Font.BOLD, 31));
        JLabel tagline = new JLabel("<html><div style='width:270px'>Campus Event<br>Risk &amp; Readiness System</div></html>");
        tagline.setForeground(new Color(221, 230, 241));
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 22));
        JLabel detail = new JLabel("<html><div style='width:270px;line-height:1.5'>Plan better. Coordinate every division. Make every campus event ready.</div></html>");
        detail.setForeground(new Color(169, 185, 205));
        detail.setFont(new Font("SansSerif", Font.PLAIN, 13));
        hero.add(brand); hero.add(Box.createVerticalStrut(28)); hero.add(tagline);
        hero.add(Box.createVerticalStrut(18)); hero.add(detail); hero.add(Box.createVerticalGlue());
        JLabel footer = new JLabel("EVENT MANAGEMENT WORKSPACE  •  2027");
        footer.setForeground(new Color(135, 154, 178));
        footer.setFont(new Font("SansSerif", Font.BOLD, 9));
        hero.add(footer);

        JPanel form = new JPanel();
        form.setBackground(Palette.WHITE);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(new EmptyBorder(85, 58, 60, 58));
        JLabel welcome = new JLabel("Welcome back");
        welcome.setFont(new Font("SansSerif", Font.BOLD, 27));
        welcome.setForeground(Palette.TEXT);
        JLabel sub = new JLabel("Sign in to manage your event readiness.");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sub.setForeground(Palette.MUTED);
        form.add(welcome); form.add(Box.createVerticalStrut(8)); form.add(sub);
        form.add(Box.createVerticalStrut(35));
        form.add(fieldLabel("USERNAME")); form.add(Box.createVerticalStrut(8));
        styleInput(username); form.add(username);
        form.add(Box.createVerticalStrut(20));
        form.add(fieldLabel("PASSWORD")); form.add(Box.createVerticalStrut(8));
        styleInput(password); form.add(password);
        form.add(Box.createVerticalStrut(27));
        JButton signIn = new JButton("Sign in  →");
        signIn.setAlignmentX(Component.LEFT_ALIGNMENT);
        signIn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        signIn.setBackground(Palette.TEAL); signIn.setForeground(Color.WHITE);
        signIn.setFont(new Font("SansSerif", Font.BOLD, 14));
        signIn.setFocusPainted(false); signIn.setBorder(new EmptyBorder(12, 18, 12, 18));
        signIn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        signIn.addActionListener(e -> login());
        password.addActionListener(e -> login());
        form.add(signIn);
        form.add(Box.createVerticalStrut(16));
        JLabel hint = new JLabel("<html><div style='width:240px'>Demo access: <b>admin</b> / <b>eventra123</b></div></html>");
        hint.setForeground(Palette.MUTED); hint.setFont(new Font("SansSerif", Font.PLAIN, 11));
        form.add(hint);

        root.add(hero); root.add(form); setContentPane(root);
    }

    private JLabel fieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 10));
        label.setForeground(Palette.MUTED);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private void styleInput(JTextField field) {
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setForeground(Palette.TEXT);
        field.setBorder(new CompoundBorder(new LineBorder(Palette.LINE, 1, true), new EmptyBorder(9, 12, 9, 12)));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void login() {
        String user = username.getText().trim();
        String pass = new String(password.getPassword());
        if ("admin".equals(user) && "eventra123".equals(pass)) {
            new MainWindow(user).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Username atau password belum sesuai.", "Login gagal", JOptionPane.WARNING_MESSAGE);
        }
    }
}

final class EventTask {
    String title, division, person, deadline;
    boolean completed;
    EventTask(String title, String division, String person, String deadline, boolean completed) {
        this.title = title; this.division = division; this.person = person;
        this.deadline = deadline; this.completed = completed;
    }
}

final class TaskRepository {
    private final Path file = Paths.get(System.getProperty("user.home"), "eventra-tasks.csv");
    List<EventTask> load() {
        List<EventTask> result = new ArrayList<>();
        if (Files.exists(file)) {
            try {
                for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                    String[] p = line.split("\\t", -1);
                    if (p.length == 5) {
                        result.add(new EventTask(decode(p[0]), decode(p[1]), decode(p[2]), decode(p[3]), Boolean.parseBoolean(p[4])));
                    }
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Data tidak dapat dibaca: " + ex.getMessage());
            }
        }
        if (result.isEmpty()) {
            // ArrayList sample data gives the team a useful first-run demonstration.
            result.add(new EventTask("Finalisasi konsep acara", "Acara", "Hariri", "05 Jan 2027", true));
            result.add(new EventTask("Susun anggaran kebutuhan", "Keuangan", "Lintang", "06 Jan 2027", false));
            result.add(new EventTask("Desain publikasi dan poster", "Publikasi", "Tio", "04 Jan 2027", false));
            result.add(new EventTask("Cek lokasi dan layout", "Logistik", "Hariri", "07 Jan 2027", false));
            result.add(new EventTask("Konfirmasi pengisi acara", "Acara", "Lintang", "08 Jan 2027", false));
            result.add(new EventTask("Siapkan dokumentasi", "Dokumentasi", "Tio", "09 Jan 2027", false));
        }
        return result;
    }
    void save(List<EventTask> tasks) {
        List<String> lines = new ArrayList<>();
        for (EventTask t : tasks) {
            lines.add(encode(t.title) + "\t" + encode(t.division) + "\t" + encode(t.person) + "\t" + encode(t.deadline) + "\t" + t.completed);
        }
        try { Files.write(file, lines, StandardCharsets.UTF_8); }
        catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Data gagal disimpan: " + ex.getMessage());
        }
    }
    private String encode(String s) { return Base64.getEncoder().encodeToString(s.getBytes(StandardCharsets.UTF_8)); }
    private String decode(String s) { return new String(Base64.getDecoder().decode(s), StandardCharsets.UTF_8); }
}

final class MainWindow extends JFrame {
    private final List<EventTask> tasks = new TaskRepository().load();
    private final TaskRepository repository = new TaskRepository();
    private final CardLayout pageLayout = new CardLayout();
    private final JPanel pageHost = new JPanel(pageLayout);
    private final JLabel pageTitle = new JLabel("Dashboard");
    private final JLabel userLabel = new JLabel("ADMIN");
    private final String[] divisions = {"Acara", "Publikasi", "Logistik", "Keuangan", "Dokumentasi"};
    private DefaultTableModel tableModel;
    private JTable taskTable;
    private JPanel dashboardPanel;

    MainWindow(String username) {
        setTitle("EVENTRA | Campus Event Risk & Readiness");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1080, 700));
        setSize(1240, 790);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Palette.BG);
        setLayout(new BorderLayout());
        add(buildSidebar(), BorderLayout.WEST);
        add(buildWorkspace(), BorderLayout.CENTER);
        refreshAll();
    }

    private JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setBackground(Palette.NAVY);
        side.setPreferredSize(new Dimension(238, 0));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBorder(new EmptyBorder(28, 18, 22, 18));

        JLabel logo = new JLabel("EVENTRA");
        logo.setForeground(Color.WHITE); logo.setFont(new Font("SansSerif", Font.BOLD, 24));
        JLabel logoSub = new JLabel("EVENT READINESS SYSTEM");
        logoSub.setForeground(new Color(143, 161, 185)); logoSub.setFont(new Font("SansSerif", Font.BOLD, 8));
        side.add(logo); side.add(Box.createVerticalStrut(5)); side.add(logoSub);
        side.add(Box.createVerticalStrut(48));
        JLabel section = new JLabel("WORKSPACE");
        section.setForeground(new Color(132, 151, 176)); section.setFont(new Font("SansSerif", Font.BOLD, 9));
        side.add(section); side.add(Box.createVerticalStrut(13));
        addNav(side, "▦", "Dashboard", "dashboard");
        addNav(side, "☷", "Kelola Tugas", "tasks");
        addNav(side, "◫", "Kesiapan Divisi", "divisions");
        side.add(Box.createVerticalGlue());
        JPanel user = new JPanel(new BorderLayout(10, 0));
        user.setOpaque(false); user.setBorder(new MatteBorder(1, 0, 0, 0, new Color(57, 72, 96)));
        user.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        JLabel avatar = new JLabel("A", SwingConstants.CENTER);
        avatar.setOpaque(true); avatar.setBackground(Palette.TEAL); avatar.setForeground(Color.WHITE);
        avatar.setFont(new Font("SansSerif", Font.BOLD, 14)); avatar.setPreferredSize(new Dimension(34, 34));
        JLabel userText = new JLabel("<html><b style='color:white'>Administrator</b><br><span style='color:#9EACC0;font-size:9px'>Event committee</span></html>");
        user.add(avatar, BorderLayout.WEST); user.add(userText, BorderLayout.CENTER);
        side.add(user);
        return side;
    }

    private void addNav(JPanel side, String icon, String label, String page) {
        JButton b = new JButton(icon + "    " + label);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setForeground(new Color(218, 226, 238)); b.setBackground(Palette.NAVY);
        b.setFont(new Font("SansSerif", Font.PLAIN, 13));
        b.setBorder(new EmptyBorder(0, 13, 0, 8)); b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> showPage(page, label));
        side.add(b); side.add(Box.createVerticalStrut(7));
    }

    private JPanel buildWorkspace() {
        JPanel work = new JPanel(new BorderLayout());
        work.setBackground(Palette.BG);
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Color.WHITE);
        top.setBorder(new CompoundBorder(new MatteBorder(0, 0, 1, 0, Palette.LINE), new EmptyBorder(20, 30, 20, 30)));
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 20)); pageTitle.setForeground(Palette.TEXT);
        JLabel crumb = new JLabel("EVENTRA  /  COMMITTEE WORKSPACE");
        crumb.setForeground(Palette.MUTED); crumb.setFont(new Font("SansSerif", Font.BOLD, 9));
        JPanel titles = new JPanel(); titles.setOpaque(false); titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.add(pageTitle); titles.add(Box.createVerticalStrut(4)); titles.add(crumb);
        userLabel.setForeground(Palette.TEAL); userLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        top.add(titles, BorderLayout.WEST); top.add(userLabel, BorderLayout.EAST);

        dashboardPanel = buildDashboard();
        pageHost.setBackground(Palette.BG);
        pageHost.add(dashboardPanel, "dashboard");
        pageHost.add(buildTasksPage(), "tasks");
        pageHost.add(buildDivisionsPage(), "divisions");
        work.add(top, BorderLayout.NORTH); work.add(pageHost, BorderLayout.CENTER);
        return work;
    }

    private void showPage(String page, String title) {
        pageTitle.setText(title);
        pageLayout.show(pageHost, page);
        refreshAll();
    }

    private JPanel buildDashboard() {
        JPanel panel = pagePanel();
        panel.setLayout(new BorderLayout(0, 22));
        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);
        JLabel h = new JLabel("Event overview");
        h.setFont(new Font("SansSerif", Font.BOLD, 22)); h.setForeground(Palette.TEXT);
        JLabel desc = new JLabel("Pantau progres persiapan acara dalam satu tempat.");
        desc.setFont(new Font("SansSerif", Font.PLAIN, 12)); desc.setForeground(Palette.MUTED);
        JPanel left = new JPanel(); left.setOpaque(false); left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(h); left.add(Box.createVerticalStrut(6)); left.add(desc);
        heading.add(left, BorderLayout.WEST);
        JButton add = primaryButton("+  Tambah tugas");
        add.addActionListener(e -> openAddTask());
        heading.add(add, BorderLayout.EAST);

        JPanel body = new JPanel(new BorderLayout(0, 20)); body.setOpaque(false);
        JPanel metrics = new JPanel(new GridLayout(1, 3, 16, 0)); metrics.setOpaque(false);
        metrics.add(metricCard("TOTAL TUGAS", "0", "Seluruh checklist", Palette.BLUE));
        metrics.add(metricCard("SELESAI", "0", "Tugas sudah dituntaskan", Palette.TEAL));
        metrics.add(metricCard("BELUM SELESAI", "0", "Masih perlu ditindaklanjuti", Palette.ORANGE));
        JPanel lower = new JPanel(new GridLayout(1, 2, 16, 0)); lower.setOpaque(false);
        lower.add(progressCard()); lower.add(recentCard());
        body.add(metrics, BorderLayout.NORTH); body.add(lower, BorderLayout.CENTER);
        panel.add(heading, BorderLayout.NORTH); panel.add(body, BorderLayout.CENTER);
        return panel;
    }

    private JPanel metricCard(String label, String value, String note, Color accent) {
        JPanel card = whiteCard(); card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        JLabel l = smallLabel(label); JLabel v = new JLabel(value);
        v.setFont(new Font("SansSerif", Font.BOLD, 31)); v.setForeground(Palette.TEXT);
        JLabel n = new JLabel(note); n.setFont(new Font("SansSerif", Font.PLAIN, 11)); n.setForeground(Palette.MUTED);
        JPanel stripe = new JPanel(); stripe.setBackground(accent); stripe.setMaximumSize(new Dimension(34, 4)); stripe.setPreferredSize(new Dimension(34, 4));
        card.add(l); card.add(Box.createVerticalStrut(13)); card.add(v); card.add(Box.createVerticalStrut(4)); card.add(n);
        card.add(Box.createVerticalStrut(14)); card.add(stripe);
        card.putClientProperty("metricValue", v);
        return card;
    }

    private JPanel progressCard() {
        JPanel card = whiteCard(); card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.add(sectionHeading("Overall readiness", "Persentase tugas yang sudah selesai"));
        card.add(Box.createVerticalStrut(25));
        JLabel pct = new JLabel("0%");
        pct.setFont(new Font("SansSerif", Font.BOLD, 38)); pct.setForeground(Palette.TEXT);
        pct.setName("progressPercent");
        JProgressBar bar = new JProgressBar(0, 100); bar.setName("progressBar");
        bar.setPreferredSize(new Dimension(100, 12)); bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 12));
        bar.setForeground(Palette.TEAL); bar.setBackground(new Color(235, 239, 243)); bar.setBorderPainted(false);
        card.add(pct); card.add(Box.createVerticalStrut(12)); card.add(bar);
        card.add(Box.createVerticalStrut(17));
        JLabel hint = new JLabel("Progress diperbarui otomatis saat status tugas berubah.");
        hint.setFont(new Font("SansSerif", Font.PLAIN, 11)); hint.setForeground(Palette.MUTED);
        card.add(hint);
        return card;
    }

    private JPanel recentCard() {
        JPanel card = whiteCard(); card.setLayout(new BorderLayout(0, 14));
        card.add(sectionHeading("Priority checklist", "Tugas yang perlu diperhatikan"), BorderLayout.NORTH);
        JPanel list = new JPanel(); list.setOpaque(false); list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));
        for (int i = 0; i < 4; i++) {
            JPanel line = new JPanel(new BorderLayout(10, 0)); line.setOpaque(false);
            JLabel dot = new JLabel("●"); dot.setForeground(Palette.ORANGE);
            JLabel name = new JLabel("Checklist akan muncul di sini");
            name.setForeground(Palette.TEXT); name.setFont(new Font("SansSerif", Font.PLAIN, 11));
            line.add(dot, BorderLayout.WEST); line.add(name, BorderLayout.CENTER);
            line.setMaximumSize(new Dimension(Integer.MAX_VALUE, 31)); list.add(line);
        }
        list.setName("recentList");
        card.add(list, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildTasksPage() {
        JPanel panel = pagePanel(); panel.setLayout(new BorderLayout(0, 18));
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JLabel h = new JLabel("Task checklist"); h.setFont(new Font("SansSerif", Font.BOLD, 21)); h.setForeground(Palette.TEXT);
        JLabel sub = new JLabel("Buat, pantau, dan perbarui tugas setiap divisi.");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12)); sub.setForeground(Palette.MUTED);
        JPanel text = new JPanel(); text.setOpaque(false); text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(h); text.add(Box.createVerticalStrut(5)); text.add(sub);
        JButton add = primaryButton("+  Tambah tugas"); add.addActionListener(e -> openAddTask());
        top.add(text, BorderLayout.WEST); top.add(add, BorderLayout.EAST);
        JPanel tableCard = whiteCard(); tableCard.setLayout(new BorderLayout(0, 12));
        JPanel tools = new JPanel(new BorderLayout()); tools.setOpaque(false);
        JLabel label = new JLabel("DAFTAR TUGAS"); label.setFont(new Font("SansSerif", Font.BOLD, 10)); label.setForeground(Palette.MUTED);
        JComboBox<String> filter = new JComboBox<>(new String[]{"Semua divisi", "Acara", "Publikasi", "Logistik", "Keuangan", "Dokumentasi"});
        filter.addActionListener(e -> refreshTable((String) filter.getSelectedItem()));
        tools.add(label, BorderLayout.WEST); tools.add(filter, BorderLayout.EAST);
        String[] cols = {"NO", "NAMA TUGAS", "DIVISI", "PENANGGUNG JAWAB", "DEADLINE", "STATUS"};
        tableModel = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        taskTable = new JTable(tableModel); taskTable.setRowHeight(38); taskTable.setFont(new Font("SansSerif", Font.PLAIN, 11));
        taskTable.setForeground(Palette.TEXT); taskTable.setGridColor(Palette.LINE); taskTable.setSelectionBackground(new Color(225, 241, 239));
        taskTable.setSelectionForeground(Palette.TEXT); taskTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 9));
        taskTable.getTableHeader().setForeground(Palette.MUTED); taskTable.getTableHeader().setBackground(new Color(249, 250, 252));
        taskTable.setFillsViewportHeight(true);
        JScrollPane scroll = new JScrollPane(taskTable); scroll.setBorder(new LineBorder(Palette.LINE));
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0)); actions.setOpaque(false);
        JButton toggle = secondaryButton("Ubah status"); toggle.addActionListener(e -> toggleSelectedTask());
        JButton delete = dangerButton("Hapus tugas"); delete.addActionListener(e -> deleteSelectedTask());
        actions.add(toggle); actions.add(delete);
        tableCard.add(tools, BorderLayout.NORTH); tableCard.add(scroll, BorderLayout.CENTER); tableCard.add(actions, BorderLayout.SOUTH);
        panel.add(top, BorderLayout.NORTH); panel.add(tableCard, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildDivisionsPage() {
        JPanel panel = pagePanel(); panel.setLayout(new BorderLayout(0, 20));
        JPanel heading = new JPanel(); heading.setOpaque(false); heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        JLabel h = new JLabel("Kesiapan setiap divisi"); h.setFont(new Font("SansSerif", Font.BOLD, 22)); h.setForeground(Palette.TEXT);
        JLabel s = new JLabel("Lihat perbandingan penyelesaian checklist berdasarkan divisi.");
        s.setFont(new Font("SansSerif", Font.PLAIN, 12)); s.setForeground(Palette.MUTED);
        heading.add(h); heading.add(Box.createVerticalStrut(6)); heading.add(s);
        JPanel grid = new JPanel(new GridLayout(0, 2, 15, 15)); grid.setOpaque(false); grid.setName("divisionGrid");
        for (String d : divisions) {
            JPanel c = whiteCard(); c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));
            JLabel name = new JLabel(d); name.setFont(new Font("SansSerif", Font.BOLD, 15)); name.setForeground(Palette.TEXT);
            JLabel stats = new JLabel("0 dari 0 tugas selesai"); stats.setFont(new Font("SansSerif", Font.PLAIN, 11)); stats.setForeground(Palette.MUTED);
            JProgressBar bar = new JProgressBar(0, 100); bar.setForeground(divisionColor(d)); bar.setBackground(new Color(235, 239, 243));
            bar.setBorderPainted(false); bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 9));
            c.add(name); c.add(Box.createVerticalStrut(9)); c.add(stats); c.add(Box.createVerticalStrut(14)); c.add(bar);
            c.putClientProperty("division", d); c.putClientProperty("stats", stats); c.putClientProperty("bar", bar);
            grid.add(c);
        }
        panel.add(heading, BorderLayout.NORTH); panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    private Color divisionColor(String division) {\n        // Switch statement assigns a distinct accent to each committee division.\n        switch (division) {\n            case "Acara": return Palette.BLUE;\n            case "Publikasi": return new Color(151, 111, 190);\n            case "Logistik": return Palette.ORANGE;\n            case "Keuangan": return Palette.TEAL;\n            case "Dokumentasi": return new Color(201, 113, 125);\n            default: return Palette.MUTED;\n        }\n    }\n\n    private JPanel pagePanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Palette.BG); p.setBorder(new EmptyBorder(28, 30, 28, 30));
        return p;
    }

    private JPanel whiteCard() {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(new CompoundBorder(new LineBorder(Palette.LINE, 1, true), new EmptyBorder(20, 20, 20, 20)));
        return p;
    }

    private JLabel smallLabel(String text) {
        JLabel l = new JLabel(text); l.setFont(new Font("SansSerif", Font.BOLD, 9)); l.setForeground(Palette.MUTED); return l;
    }
    private JPanel sectionHeading(String title, String subtitle) {
        JPanel p = new JPanel(); p.setOpaque(false); p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JLabel t = new JLabel(title); t.setFont(new Font("SansSerif", Font.BOLD, 15)); t.setForeground(Palette.TEXT);
        JLabel s = new JLabel(subtitle); s.setFont(new Font("SansSerif", Font.PLAIN, 11)); s.setForeground(Palette.MUTED);
        p.add(t); p.add(Box.createVerticalStrut(5)); p.add(s); return p;
    }
    private JButton primaryButton(String text) {
        JButton b = new JButton(text); b.setBackground(Palette.TEAL); b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 11)); b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(11, 16, 11, 16)); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); return b;
    }
    private JButton secondaryButton(String text) {
        JButton b = new JButton(text); b.setBackground(Color.WHITE); b.setForeground(Palette.TEXT);
        b.setFont(new Font("SansSerif", Font.BOLD, 10)); b.setFocusPainted(false);
        b.setBorder(new CompoundBorder(new LineBorder(Palette.LINE, 1, true), new EmptyBorder(9, 13, 9, 13))); return b;
    }
    private JButton dangerButton(String text) {
        JButton b = secondaryButton(text); b.setForeground(Palette.RED); return b;
    }

    private void openAddTask() {
        JTextField title = new JTextField(22);
        JComboBox<String> division = new JComboBox<>(divisions);
        JTextField person = new JTextField(22);
        JTextField deadline = new JTextField("10 Jan 2027", 22);
        JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));
        form.add(new JLabel("Nama tugas")); form.add(title);
        form.add(new JLabel("Divisi")); form.add(division);
        form.add(new JLabel("Penanggung jawab")); form.add(person);
        form.add(new JLabel("Deadline (contoh: 10 Jan 2027)")); form.add(deadline);
        int choice = JOptionPane.showConfirmDialog(this, form, "Tambah checklist", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice == JOptionPane.OK_OPTION) {
            try {
                String taskName = title.getText().trim();
                String owner = person.getText().trim();
                String due = deadline.getText().trim();
                if (taskName.isEmpty() || owner.isEmpty() || due.isEmpty()) throw new IllegalArgumentException("Semua kolom wajib diisi.");
                tasks.add(new EventTask(taskName, (String) division.getSelectedItem(), owner, due, false));
                repository.save(tasks); refreshAll();
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Input belum lengkap", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void toggleSelectedTask() {
        int row = taskTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih tugas terlebih dahulu."); return; }
        String taskName = (String) tableModel.getValueAt(row, 1);
        for (EventTask t : tasks) if (t.title.equals(taskName)) { t.completed = !t.completed; break; }
        repository.save(tasks); refreshAll();
    }

    private void deleteSelectedTask() {
        int row = taskTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih tugas yang ingin dihapus."); return; }
        String taskName = (String) tableModel.getValueAt(row, 1);
        int confirm = JOptionPane.showConfirmDialog(this, "Hapus tugas \"" + taskName + "\"?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            tasks.removeIf(t -> t.title.equals(taskName));
            repository.save(tasks); refreshAll();
        }
    }

    private void refreshAll() {
        refreshTable("Semua divisi");
        if (dashboardPanel != null) updateDashboard();
        Component[] pages = pageHost.getComponents();
        for (Component c : pages) if (c instanceof JPanel p) updateDivisionCards(p);
    }

    private void refreshTable(String filter) {
        if (tableModel == null) return;
        tableModel.setRowCount(0);
        int number = 1;
        for (EventTask t : tasks) {
            if (!"Semua divisi".equals(filter) && !t.division.equals(filter)) continue;
            tableModel.addRow(new Object[]{number++, t.title, t.division, t.person, t.deadline, t.completed ? "SELESAI" : "PROSES"});
        }
    }

    private void updateDashboard() {
        int total = tasks.size(), done = 0;
        for (EventTask t : tasks) if (t.completed) done++;
        int pending = total - done;
        int percent = total == 0 ? 0 : (done * 100 / total);
        Component[] comps = dashboardPanel.getComponents();
        for (Component c : comps) if (c instanceof JPanel outer) {
            findMetricValues(outer, total, done, pending, percent);
        }
    }

    private void findMetricValues(Container parent, int total, int done, int pending, int percent) {
        for (Component c : parent.getComponents()) {
            if (c instanceof JPanel p) {
                Object v = p.getClientProperty("metricValue");
                if (v instanceof JLabel label) {
                    // Switch statement maps each metric card to its current value.
                    String cardLabel = "";
                    for (Component x : p.getComponents()) if (x instanceof JLabel l && l != label) cardLabel += l.getText() + " ";
                    if (cardLabel.contains("TOTAL")) label.setText(String.valueOf(total));
                    else if (cardLabel.contains("BELUM")) label.setText(String.valueOf(pending));
                    else if (cardLabel.contains("SELESAI")) label.setText(String.valueOf(done));
                }
                if (p.getName() != null && p.getName().equals("recentList")) updateRecent(p);
                findMetricValues(p, total, done, pending, percent);
            } else if (c instanceof JLabel l && "progressPercent".equals(l.getName())) l.setText(percent + "%");
            else if (c instanceof JProgressBar b && "progressBar".equals(b.getName())) b.setValue(percent);
        }
    }

    private void updateRecent(JPanel list) {
        list.removeAll();
        int shown = 0;
        for (EventTask t : tasks) {
            if (!t.completed && shown < 4) {
                JPanel line = new JPanel(new BorderLayout(10, 0)); line.setOpaque(false);
                JLabel dot = new JLabel("●"); dot.setForeground(Palette.ORANGE);
                JLabel name = new JLabel(t.title + "  ·  " + t.division);
                name.setForeground(Palette.TEXT); name.setFont(new Font("SansSerif", Font.PLAIN, 11));
                line.add(dot, BorderLayout.WEST); line.add(name, BorderLayout.CENTER);
                line.setMaximumSize(new Dimension(Integer.MAX_VALUE, 31)); list.add(line); shown++;
            }
        }
        if (shown == 0) list.add(new JLabel("Semua tugas sudah selesai. Mantap!"));
        list.revalidate(); list.repaint();
    }

    private void updateDivisionCards(JPanel page) {
        for (Component c : page.getComponents()) if (c instanceof JPanel grid && "divisionGrid".equals(grid.getName())) {
            for (Component item : grid.getComponents()) if (item instanceof JPanel card) {
                String division = (String) card.getClientProperty("division");
                if (division == null) continue;
                int total = 0, done = 0;
                for (EventTask t : tasks) if (t.division.equals(division)) { total++; if (t.completed) done++; }
                int pct = total == 0 ? 0 : done * 100 / total;
                ((JLabel) card.getClientProperty("stats")).setText(done + " dari " + total + " tugas selesai  •  " + pct + "%");
                ((JProgressBar) card.getClientProperty("bar")).setValue(pct);
            }
        }
    }
}
