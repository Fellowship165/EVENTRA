package eventra.views;

import eventra.models.EventTask;
import eventra.services.EventraService;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private static final Color NAVY = new Color(16, 29, 54);
    private static final Color GOLD = new Color(217, 168, 73);
    private static final Color BG = new Color(245, 247, 250);
    private static final Color MUTED = new Color(105, 115, 130);

    private final EventraService service;
    private final DefaultTableModel tableModel = new DefaultTableModel(
        new Object[]{"ID", "Nama Tugas", "Divisi", "Prioritas", "Status"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable taskTable = new JTable(tableModel);
    private final JLabel totalValue = metricValue();
    private final JLabel doneValue = metricValue();
    private final JLabel percentValue = metricValue();
    private final JLabel riskValue = metricValue();
    private final JPanel divisionPanel = new JPanel();
    private JLabel recommendationText;

    public MainFrame(EventraService service) {
        this.service = service;
        setTitle("EVENTRA | Campus Event Risk & Readiness");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 720);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabs.addTab("  Dashboard  ", buildDashboard());
        tabs.addTab("  Kelola Tugas  ", buildTasks());
        add(tabs, BorderLayout.CENTER);
        refresh();
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout(15, 0));
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(17, 28, 17, 28));

        JLabel brand = new JLabel("EVENTRA");
        brand.setFont(new Font("SansSerif", Font.BOLD, 25));
        brand.setForeground(Color.WHITE);
        JLabel subtitle = new JLabel("CAMPUS EVENT RISK & READINESS SYSTEM");
        subtitle.setFont(new Font("SansSerif", Font.BOLD, 10));
        subtitle.setForeground(GOLD);
        JPanel identity = new JPanel();
        identity.setOpaque(false);
        identity.setLayout(new BoxLayout(identity, BoxLayout.Y_AXIS));
        identity.add(brand);
        identity.add(Box.createVerticalStrut(2));
        identity.add(subtitle);

        JButton logout = new JButton("Keluar");
        styleSecondaryButton(logout);
        logout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        header.add(identity, BorderLayout.WEST);
        header.add(logout, BorderLayout.EAST);
        return header;
    }

    private JPanel buildDashboard() {
        JPanel page = new JPanel(new BorderLayout(18, 18));
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(24, 26, 24, 26));

        JLabel title = new JLabel("Ringkasan Kesiapan Acara");
        title.setFont(new Font("SansSerif", Font.BOLD, 23));
        JLabel description = new JLabel("Pantau progres pekerjaan dan risiko persiapan event kampus.");
        description.setForeground(MUTED);
        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.add(title);
        heading.add(Box.createVerticalStrut(5));
        heading.add(description);

        JPanel metrics = new JPanel(new GridLayout(1, 4, 14, 0));
        metrics.setOpaque(false);
        metrics.add(metricCard("TOTAL TUGAS", totalValue, "Seluruh pekerjaan"));
        metrics.add(metricCard("TUGAS SELESAI", doneValue, "Sudah dituntaskan"));
        metrics.add(metricCard("PROGRES KESELURUHAN", percentValue, "Persentase selesai"));
        metrics.add(metricCard("TINGKAT RISIKO", riskValue, "Berdasarkan kesiapan"));

        JPanel top = new JPanel(new BorderLayout(0, 17));
        top.setOpaque(false);
        top.add(heading, BorderLayout.NORTH);
        top.add(metrics, BorderLayout.CENTER);

        divisionPanel.setBackground(Color.WHITE);
        divisionPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 230, 236)),
            new EmptyBorder(18, 20, 18, 20)));
        divisionPanel.setLayout(new BoxLayout(divisionPanel, BoxLayout.Y_AXIS));

        JLabel divisionTitle = new JLabel("Kesiapan per Divisi");
        divisionTitle.setFont(new Font("SansSerif", Font.BOLD, 17));
        JPanel divisionCard = new JPanel(new BorderLayout(0, 13));
        divisionCard.setOpaque(false);
        divisionCard.add(divisionTitle, BorderLayout.NORTH);
        divisionCard.add(divisionPanel, BorderLayout.CENTER);

        JPanel recommendation = new JPanel(new BorderLayout(8, 7));
        recommendation.setBackground(new Color(255, 250, 239));
        recommendation.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(238, 220, 180)),
            new EmptyBorder(14, 18, 14, 18)));
        JLabel recTitle = new JLabel("REKOMENDASI SISTEM");
        recTitle.setForeground(new Color(135, 95, 25));
        recTitle.setFont(new Font("SansSerif", Font.BOLD, 11));
        recommendationText = new JLabel("Memuat rekomendasi...");
        recommendationText.setFont(new Font("SansSerif", Font.PLAIN, 13));
        recommendation.add(recTitle, BorderLayout.NORTH);
        recommendation.add(recommendationText, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setOpaque(false);
        center.add(divisionCard, BorderLayout.CENTER);
        center.add(recommendation, BorderLayout.SOUTH);

        page.add(top, BorderLayout.NORTH);
        page.add(center, BorderLayout.CENTER);
        return page;
    }

    private JPanel buildTasks() {
        JPanel page = new JPanel(new BorderLayout(12, 15));
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(24, 26, 24, 26));

        JLabel title = new JLabel("Daftar Tugas Panitia");
        title.setFont(new Font("SansSerif", Font.BOLD, 23));
        JLabel hint = new JLabel("Tambahkan pekerjaan, tentukan divisi, lalu perbarui statusnya.");
        hint.setForeground(MUTED);
        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.add(title);
        heading.add(Box.createVerticalStrut(5));
        heading.add(hint);

        taskTable.setRowHeight(34);
        taskTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.setGridColor(new Color(232, 235, 240));
        taskTable.setShowVerticalLines(false);
        taskTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        taskTable.getTableHeader().setBackground(new Color(237, 240, 245));
        taskTable.getTableHeader().setForeground(NAVY);
        taskTable.setFillsViewportHeight(true);
        taskTable.getColumnModel().getColumn(0).setPreferredWidth(45);
        taskTable.getColumnModel().getColumn(1).setPreferredWidth(390);
        taskTable.getColumnModel().getColumn(2).setPreferredWidth(130);
        taskTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        taskTable.getColumnModel().getColumn(4).setPreferredWidth(130);
        taskTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean selected, boolean focused, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, selected, focused, row, column);
                if (!selected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(249, 250, 252));
                    c.setForeground(NAVY);
                }
                setBorder(new EmptyBorder(0, 10, 0, 10));
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(taskTable);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(226, 230, 236)));
        scroll.getViewport().setBackground(Color.WHITE);

        JButton toggle = new JButton("Ubah Status");
        styleSecondaryButton(toggle);
        JButton add = new JButton("+ Tambah Tugas");
        stylePrimaryButton(add);
        add.addActionListener(e -> showAddTaskDialog());
        toggle.addActionListener(e -> toggleSelectedTask());

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        actions.add(toggle);
        actions.add(add);

        page.add(heading, BorderLayout.NORTH);
        page.add(scroll, BorderLayout.CENTER);
        page.add(actions, BorderLayout.SOUTH);
        return page;
    }

    private JLabel metricValue() {
        JLabel label = new JLabel("0");
        label.setFont(new Font("SansSerif", Font.BOLD, 27));
        label.setForeground(NAVY);
        return label;
    }

    private JPanel metricCard(String caption, JLabel value, String detail) {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 230, 236)),
            new EmptyBorder(15, 16, 15, 16)));
        JLabel label = new JLabel(caption);
        label.setForeground(MUTED);
        label.setFont(new Font("SansSerif", Font.BOLD, 10));
        JLabel note = new JLabel(detail);
        note.setForeground(new Color(145, 151, 162));
        note.setFont(new Font("SansSerif", Font.PLAIN, 11));
        card.add(label);
        card.add(Box.createVerticalStrut(11));
        card.add(value);
        card.add(Box.createVerticalStrut(5));
        card.add(note);
        return card;
    }

    private void stylePrimaryButton(JButton button) {
        button.setBackground(NAVY);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 16, 10, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void styleSecondaryButton(JButton button) {
        button.setBackground(Color.WHITE);
        button.setForeground(NAVY);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(205, 212, 222)),
            new EmptyBorder(8, 14, 8, 14)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void refresh() {
        totalValue.setText(String.valueOf(service.getTotalTasks()));
        doneValue.setText(String.valueOf(service.getCompletedTasks()));
        percentValue.setText(service.getCompletionPercent() + "%");
        String risk = service.getRiskLevel();
        riskValue.setText(risk);
        if ("TINGGI".equals(risk)) riskValue.setForeground(new Color(190, 55, 55));
        else if ("SEDANG".equals(risk)) riskValue.setForeground(new Color(180, 125, 30));
        else riskValue.setForeground(new Color(35, 135, 85));

        divisionPanel.removeAll();
        for (String division : service.getDivisions()) {
            int percent = service.getDivisionPercent(division);
            JPanel line = new JPanel(new BorderLayout(12, 4));
            line.setOpaque(false);
            line.setBorder(new EmptyBorder(3, 0, 7, 0));
            JLabel name = new JLabel(division);
            name.setPreferredSize(new Dimension(105, 25));
            name.setFont(new Font("SansSerif", Font.PLAIN, 12));
            JProgressBar bar = new JProgressBar(0, 100);
            bar.setValue(percent);
            bar.setStringPainted(true);
            bar.setString(percent + "%");
            bar.setForeground(new Color(42, 119, 91));
            bar.setBackground(new Color(232, 237, 241));
            line.add(name, BorderLayout.WEST);
            line.add(bar, BorderLayout.CENTER);
            divisionPanel.add(line);
        }

        tableModel.setRowCount(0);
        for (EventTask task : service.getTasks()) {
            tableModel.addRow(new Object[]{task.getId(), task.getTitle(), task.getDivision(),
                task.getPriority(), task.isCompleted() ? "Selesai" : "Belum selesai"});
        }
        if (recommendationText != null) recommendationText.setText(service.getRecommendation());
        divisionPanel.revalidate();
        divisionPanel.repaint();
    }

    private void showAddTaskDialog() {
        JTextField title = new JTextField(20);
        JComboBox<String> division = new JComboBox<>(service.getDivisions());
        JComboBox<String> priority = new JComboBox<>(new String[]{"Tinggi", "Sedang", "Rendah"});
        JPanel form = new JPanel(new GridLayout(0, 2, 9, 12));
        form.setBorder(new EmptyBorder(8, 8, 8, 8));
        form.add(new JLabel("Nama tugas"));
        form.add(title);
        form.add(new JLabel("Divisi"));
        form.add(division);
        form.add(new JLabel("Prioritas"));
        form.add(priority);

        int result = JOptionPane.showConfirmDialog(this, form, "Tambah Tugas",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                service.addTask(title.getText(), (String) division.getSelectedItem(),
                    (String) priority.getSelectedItem());
                refresh();
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Input tidak valid", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void toggleSelectedTask() {
        int row = taskTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih tugas terlebih dahulu.",
                "Belum ada pilihan", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try {
            int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
            service.toggleTask(id);
            refresh();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID tugas tidak valid.",
                "Kesalahan data", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }
}