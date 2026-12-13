package agent.model;

public class CourseSummary {

    private final String course;
    private final int totalTasks;
    private final int completedTasks;
    private final double completedHours;
    private final double pendingHours;
}
public CourseSummary(
        String course,
        int totalTasks,
        int completedTasks,
        double completedHours,
        double pendingHours

)
if (course == null || course.isBlank())
        {
            throw new IllegalArgumentException("Course must not be in blank");
        }

{
    this.course = course;
    this.totalTasks = totalTasks;
    this.completedTasks = completedTasks;
    this.completedHours = completedHours;
    this.pendingHours = pendingHours;
}
