package agent.model;

public class CourseSummaryDemo {

    public static void main(String[] args) {

        CourseSummary summary = new CourseSummary(
                "cop1800c", 5, 3, 6.5, 3.5
        );

        System.out.println("Course: " + summary.getCourse());
        System.out.println("Total tasks: " + summary.getTotalTasks());
        System.out.println("Completed: " + summary.getCompletedTasks());
        System.out.println("Pending: " + summary.getPendingTasks());
        System.out.println("Total hours: " + summary.getTotalHours());
        System.out.println("Progress: " + summary.getProgressPercentage() + "%");

        System.out.println("\n--- EMPTY COURSE TEST ---");

        CourseSummary emptyCourse = new CourseSummary(
                "Networking", 0, 0, 0.0, 0.0
        );

        System.out.println("Course: " + emptyCourse.getCourse());
        System.out.println("Pending: " + emptyCourse.getPendingTasks());
        System.out.println("Total hours: " + emptyCourse.getTotalHours());
        System.out.println("Progress: " + emptyCourse.getProgressPercentage() + "%");

        System.out.println("\n--- INVALID INPUT TEST ---");

        try {
            CourseSummary invalidCourse = new CourseSummary(
                    "Java", 3, 5, 10.0, 0.0
            );

            System.out.println("FAIL: Invalid object was created.");

        } catch (IllegalArgumentException e) {
            System.out.println("PASS: " + e.getMessage());
        }
    }
}