package eventra.services;

import eventra.models.EventTask;
import java.util.ArrayList;
import java.util.List;

public class EventraService {
    private final ArrayList<EventTask> tasks = new ArrayList<>();
    private final String[] divisions = {"Acara", "Logistik", "Publikasi", "Konsumsi", "Keamanan"};
    private int nextId = 1;

    public EventraService() {
        addSample("Finalisasi rundown acara", "Acara", "Tinggi");
        addSample("Cek sound system dan panggung", "Logistik", "Tinggi");
        addSample("Publikasikan poster digital", "Publikasi", "Sedang");
        addSample("Konfirmasi konsumsi panitia", "Konsumsi", "Sedang");
        addSample("Susun jalur evakuasi", "Keamanan", "Tinggi");
        addSample("Briefing seluruh koordinator", "Acara", "Rendah");
    }
    private void addSample(String title, String division, String priority) {
        tasks.add(new EventTask(nextId++, title, division, priority));
    }
    public String[] getDivisions() { return divisions.clone(); }
    public List<EventTask> getTasks() { return new ArrayList<>(tasks); }

    public void addTask(String title, String division, String priority) {
        if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Nama tugas wajib diisi.");
        boolean validDivision = false;
        for (String item : divisions) if (item.equals(division)) validDivision = true;
        if (!validDivision) throw new IllegalArgumentException("Divisi tidak dikenal.");
        if (!("Tinggi".equals(priority) || "Sedang".equals(priority) || "Rendah".equals(priority)))
            throw new IllegalArgumentException("Prioritas tidak valid.");
        tasks.add(new EventTask(nextId++, title.trim(), division, priority));
    }
    public void toggleTask(int id) {
        for (EventTask task : tasks) {
            if (task.getId() == id) { task.setCompleted(!task.isCompleted()); return; }
        }
        throw new IllegalArgumentException("Tugas tidak ditemukan.");
    }
    public int getTotalTasks() { return tasks.size(); }
    public int getCompletedTasks() {
        int count = 0;
        for (EventTask task : tasks) if (task.isCompleted()) count++;
        return count;
    }
    public int getCompletionPercent() {
        if (tasks.isEmpty()) return 0;
        return (getCompletedTasks() * 100) / tasks.size();
    }
    public int getDivisionPercent(String division) {
        int total = 0, completed = 0;
        for (EventTask task : tasks) {
            if (task.getDivision().equals(division)) {
                total++;
                if (task.isCompleted()) completed++;
            }
        }
        return total == 0 ? 0 : (completed * 100) / total;
    }
    public int getHighPriorityPending() {
        int count = 0;
        for (EventTask task : tasks)
            if (!task.isCompleted() && "Tinggi".equals(task.getPriority())) count++;
        return count;
    }
    public String getRiskLevel() {
        int percent = getCompletionPercent();
        if (percent >= 80 && getHighPriorityPending() == 0) return "RENDAH";
        else if (percent >= 50) return "SEDANG";
        return "TINGGI";
    }
    public String getRecommendation() {
        switch (getRiskLevel()) {
            case "RENDAH": return "Kesiapan baik. Pertahankan koordinasi dan lakukan pemeriksaan akhir.";
            case "SEDANG": return "Periksa tugas yang tertunda dan pastikan setiap divisi memiliki PIC.";
            default: return "Prioritaskan tugas berisiko tinggi dan lakukan briefing lintas divisi.";
        }
    }
}