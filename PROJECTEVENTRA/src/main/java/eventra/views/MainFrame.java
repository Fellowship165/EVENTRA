package eventra.views;

import eventra.models.EventTask;
import eventra.services.EventraService;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private static final Color NAVY = new Color(16, 29, 54);
    private static final Color GOLD = new Color(217, 168, 73);
    private static final Color BG = new Color(245, 247, 250);
    private final EventraService service;
    private final DefaultTableModel tableModel = new DefaultTableModel(
        new Object[]{"ID", "Tugas", "Divisi", "Prioritas", "Status"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable taskTable = new JTable(tableModel);
    private final JLabel totalValue = metricValue();
    private final JLabel doneValue = metricValue();
    private final JLabel percentValue = metricValue();
    private final JLabel riskValue = metricValue();
    private final JPanel divisionPanel = new JPanel();

    public MainFrame(EventraService service) {
        this.service = service;
        setTitle("EVENTRA | Campus Event Readiness");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 720);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("  Dashboard  ", buildDashboard());
        tabs.addTab("  Kelola Tugas  ", buildTasks());
        add(tabs, BorderLayout.CENTER);
        refresh();
    }
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(18, 28, 18, 28));
        JLabel brand = new JLabel("EVENTRA");
        brand.setFont(new Font("SansSerif", Font.BOLD, 23)); brand.setForeground(Color.WHITE);
        JLabel subtitle = new JLabel("CAMPUS EVENT RISK & READINESS SYSTEM");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 10)); subtitle.setForeground(GOLD);
        JPanel left = new JPanel(); left.setOpaque(false); left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(brand); left.add(subtitle);
        JButton logout = new JButton("Keluar");
        logout.addActionListener(e -> { new LoginFrame().setVisible(true); dispose(); });
        header.add(left, BorderLayout.WEST); header.add(logout, BorderLayout.EAST);
        return header;
    }
    private JPanel buildDashboard() {
        JPanel page = new JPanel(new BorderLayout(18, 18)); page.setBackground(BG);
        page.setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));
        JLabel title = new JLabel("Ringkasan Kesiapan Acara");
        title.setFont(new Font("SansSerif", Font.BOLD, 23));
        JPanel metrics = new JPanel(new GridLayout(1, 4, 14, 0)); metrics.setOpaque(false);
        metrics.add(metricCard("TOTAL TUGAS", totalValue));
        metrics.add(metricCard("TUGAS SELESAI", doneValue));
        metrics.add(metricCard("PROGRES", percentValue));
        metrics.add(metricCard("TINGKAT RISIKO", riskValue));
        divisionPanel.setBackground(Color.WHITE);
        divisionPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226,230,236)),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)));
        divisionPanel.setLayout(new BoxLayout(divisionPanel, BoxLayout.Y_AXIS));
        JLabel divisionTitle = new JLabel("Kesiapan per Divisi");
        divisionTitle.setFont(new Font("SansSerif", Font.BOLD, 17));
        JPanel recommendation = new JPanel(new BorderLayout(10, 5));
        recommendation.setBackground(new Color(255, 250, 239));
        recommendation.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(238, 220, 180)),
            BorderFactory.createEmptyBorder(14, 18, 14, 18)));
        JLabel recTitle = new JLabel("REKOMENDASI SISTEM");
        recTitle.setForeground(new Color(135, 95, 25)); recTitle.setFont(new Font("SansSerif", Font.BOLD, 11));
        JLabel recText = new JLabel();
        recText.setName("recommendationText");
        recommendation.add(recTitle, BorderLayout.NORTH); recommendation.add(recText, BorderLayout.CENTER);
        JPanel center = new JPanel(new BorderLayout(0, 12)); center.setOpaque(false);
        center.add(divisionTitle, BorderLayout.NORTH); center.add(divisionPanel, BorderLayout.CENTER);
        JPanel top = new JPanel(new BorderLayout(0, 16)); top.setOpaque(false);
        top.add(title, BorderLayout.NORTH); top.add(metrics, BorderLayout.CENTER);
        page.add(top, BorderLayout.NORTH); page.add(center, BorderLayout.CENTER); page.add(recommendation, BorderLayout.SOUTH);
        return page;
    }
    private JPanel buildTasks() {
        JPanel page = new JPanel(new BorderLayout(12, 14)); page.setBackground(BG);
        page.setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));
        JLabel title = new JLabel("Daftar Tugas Panitia");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        taskTable.setRowHeight(30); taskTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        taskTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(taskTable);
        JButton add = new JButton("+ Tambah Tugas");
        add.setBackground(NAVY); add.setForeground(Color.WHITE);
        JButton toggle = new JButton("Ubah Status Selesai");
        add.addActionListener(e -> showAddTaskDialog());
        toggle.addActionListener(e -> toggleSelectedTask());
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT)); actions.setOpaque(false);
        actions.add(toggle); actions.add(add);
        page.add(title, BorderLayout.NORTH); page.add(scroll, BorderLayout.CENTER); page.add(actions, BorderLayout.SOUTH);
        return page;
    }
    private JLabel metricValue() {
        JLabel label = new JLabel("0");
        label.setFont(new Font("SansSerif", Font.BOLD, 27)); label.setForeground(NAVY);
        return label;
    }
    private JPanel metricCard(String caption, JLabel value) {
        JPanel card = new JPanel(); card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(226,230,236)),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)));
        JLabel label = new JLabel(caption); label.setForeground(new Color(105,115,130));
        label.setFont(new Font("SansSerif", Font.BOLD, 10));
        card.add(label); card.add(Box.createVerticalStrut(12)); card.add(value);
        return card;
    }
    private void refresh() {
        totalValue.setText(String.valueOf(service.getTotalTasks()));
        doneValue.setText(String.valueOf(service.getCompletedTasks()));
        percentValue.setText(service.getCompletionPercent() + "%");
        riskValue.setText(service.getRiskLevel());
        riskValue.setForeground("TINGGI".equals(service.getRiskLevel()) ? new Color(190,55,55) :
            ("SEDANG".equals(service.getRiskLevel()) ? new Color(180,125,30) : new Color(35,135,85)));
        divisionPanel.removeAll();
        for (String division : service.getDivisions()) {
            JPanel line = new JPanel(new BorderLayout(12, 4)); line.setOpaque(false);
            JLabel name = new JLabel(division); name.setPreferredSize(new Dimension(110, 25));
            JProgressBar bar = new JProgressBar(0, 100);
            bar.setValue(service.getDivisionPercent(division));
            bar.setStringPainted(true); bar.setString(bar.getValue() + "%");
            line.add(name, BorderLayout.WEST); line.add(bar, BorderLayout.CENTER);
            divisionPanel.add(line); divisionPanel.add(Box.createVerticalStrut(12));
        }
        tableModel.setRowCount(0);
        for (EventTask task : service.getTasks()) {
            tableModel.addRow(new Object[]{task.getId(), task.getTitle(), task.getDivision(),
                task.getPriority(), task.isCompleted() ? "Selesai" : "Belum selesai"});
        }
        Component[] components = getContentPane().getComponents();
        for (Component component : components) if (component instanceof JTabbedPane) {
            JTabbedPane tabs = (JTabbedPane) component;
            JPanel dashboard = (JPanel) tabs.getComponentAt(0);
            updateRecommendation(dashboard);
        }
        divisionPanel.revalidate(); divisionPanel.repaint();
    }
    private void updateRecommendation(Container container) {
        for (Component component : container.getComponents()) {
            if (component instanceof JLabel && "recommendationText".equals(component.getName())) {
                ((JLabel) component).setText(service.getRecommendation()); return;
            }
            if (component instanceof Container) updateRecommendation((Container) component);
        }
    }
    private void showAddTaskDialog() {
        JTextField title = new JTextField(20);
        JComboBox<String> division = new JComboBox<>(service.getDivisions());
        JComboBox<String> priority = new JComboBox<>(new String[]{"Tinggi", "Sedang", "Rendah"});
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 10));
        form.add(new JLabel("Nama tugas")); form.add(title);
        form.add(new JLabel("Divisi")); form.add(division);
        form.add(new JLabel("Prioritas")); form.add(priority);
        int result = JOptionPane.showConfirmDialog(this, form, "Tambah Tugas",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                service.addTask(title.getText(), (String) division.getSelectedItem(), (String) priority.getSelectedItem());
                refresh();
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Input tidak valid", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
    private void toggleSelectedTask() {
        int row = taskTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih tugas terlebih dahulu."); return; }
        try {
            int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
            service.toggleTask(id);
            refresh();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID tugas tidak valid.", "Kesalahan data", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }
}