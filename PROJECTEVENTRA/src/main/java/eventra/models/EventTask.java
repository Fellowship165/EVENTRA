package eventra.models;

public class EventTask {
    private final int id;
    private final String title;
    private final String division;
    private final String priority;
    private boolean completed;

    public EventTask(int id, String title, String division, String priority) {
        this.id = id;
        this.title = title;
        this.division = division;
        this.priority = priority;
        this.completed = false;
    }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDivision() { return division; }
    public String getPriority() { return priority; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}