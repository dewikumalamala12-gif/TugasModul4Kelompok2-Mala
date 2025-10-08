package org.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Task {
    private String name;
    private LocalDate deadline;
    private int importance;
    private int estHours;
    private boolean completed;

    public Task(String name, LocalDate deadline, int importance, int estHours, boolean completed) {
        this.name = name;
        this.deadline = deadline;
        this.importance = importance;
        this.estHours = estHours;
        this.completed = completed;
    }

    public double calculatePriority() {
        long daysUntil = ChronoUnit.DAYS.between(LocalDate.now(), deadline);
        if (daysUntil < 0) daysUntil = 0;
        return 0.5 * (1.0 / (daysUntil + 1))
                + 0.3 * (importance / 5.0)
                + 0.2 * (1.0 / (estHours + 1));
    }

    // Getters & Setters
    public String getName() { return name; }
    public LocalDate getDeadline() { return deadline; }
    public int getImportance() { return importance; }
    public int getEstHours() { return estHours; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
