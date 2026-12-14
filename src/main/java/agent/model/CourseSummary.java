package agent.model;

import java.util.Locale;

public class CourseSummary {

    private final String course;
    private final int totalTasks;
    private final int completedTasks;
    private final double completedHours;
    private final double pendingHours;

public CourseSummary(
        String course,
        int totalTasks,
        int completedTasks,
        double completedHours,
        double pendingHours

) {
    // This is for validating the course name and the user will not be able to put blank spaces
if (course == null || course.isBlank())
        {
            throw new IllegalArgumentException("Course must not be in blank");
        }
if  (completedTasks > totalTasks) {
    throw new IllegalArgumentException(
        "Completed tasks cannot exceed total tasks");
}
// These are for validation for tasks counts
if (totalTasks < 0 || completedTasks < 0) {
    throw new IllegalArgumentException
    ("Tasks cannot be negative");
}

// This is for validating estimated hours
if (!Double.isFinite(completedHours)
        || !Double.isFinite(pendingHours)
        || completedHours < 0
        || pendingHours < 0
        || !Double.isFinite(completedHours + pendingHours)) {

    throw new IllegalArgumentException(
        "Hours must be finite and non-negative."
    );
}

// This is to validate the consistency
if (completedTasks == 0 && completedHours > 0 || completedTasks > 0 && completedHours == 0) {
    throw new IllegalArgumentException(
            "Inconsistent completed hours and tasks"
    );
}

int pendingTasks = totalTasks - completedTasks;

if (pendingTasks == 0 && pendingHours > 0 || pendingTasks > 0 && pendingHours == 0) {
    throw new IllegalArgumentException(
            "Inconsistent pending tasks and hours"
    );
}

// In this part of the code, here were gonna initialize the atributes
    this.course = course.trim().toUpperCase(Locale.ROOT);
    this.totalTasks = totalTasks;
    this.completedTasks = completedTasks;
    this.completedHours = completedHours;
    this.pendingHours = pendingHours;
}

public String getCourse() {
    return course;
}

public int getTotalTasks() {
    return totalTasks;
}

public int getPendingTasks() {
    return totalTasks - completedTasks;
}

public int getCompletedTasks() {
    return completedTasks;
}

public double getCompletedHours() {
    return completedHours;

}

public double getPendingHours() {
    return pendingHours;
}

public double getTotalHours() {
    return  completedHours + pendingHours;
}

public double getProgressPercentage() {
    if (totalTasks == 0) {
        return 0.0;
    }
    return (completedTasks * 100.0) / totalTasks;
}
}