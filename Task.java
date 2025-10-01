import java.time.LocalTime;

public class Task {
    private String description;
    private LocalTime startTime;
    private LocalTime endTime;
    private int priority;

    public Task(String description, LocalTime startTime, LocalTime endTime, int priority) {
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priority = priority;
    }

    public String getDescription() { return description; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public int getPriority() { return priority; }

    @Override
    public String toString() {
        return String.format("[Priority %d] %s (%s - %s)", 
            priority, description, startTime, endTime);
    }
}