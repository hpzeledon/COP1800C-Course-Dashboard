package agent.model;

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
if (course == null || course.isBlank())
        {
            throw new IllegalArgumentException("Course must not be in blank");
        }
if  (completedTasks > totalTasks) {
    throw new IllegalArgumentException(
        "Completed tasks cannot exceed total tasks");
}

if (totalTasks < 0 || completedTasks < 0) {
    throw new IllegalArgumentException
    ("Tasks cannot be negative");
}

if (!Double.isFinite(completedHours)
        || !Double.isFinite(pendingHours)
        || completedHours < 0
        || pendingHours < 0) {

    throw new IllegalArgumentException(
        "Hours must be finite and non-negative."
    );
}

    this.course = course;
    this.totalTasks = totalTasks;
    this.completedTasks = completedTasks;
    this.completedHours = completedHours;
    this.pendingHours = pendingHours;
}
}