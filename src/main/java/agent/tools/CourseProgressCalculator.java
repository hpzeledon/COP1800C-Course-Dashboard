package agent.tools;



import agent.model.Assignment;
import agent.model.CourseSummary;

import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

public class CourseProgressCalculator {
    public static CourseSummary calculateCourseSummary(
            String course,
            List<Assignment> assignments
    ) {

        if (course == null || course.isBlank()) {
            throw new IllegalArgumentException(
                    "Course must not be blank."
            );
        }

        if (assignments == null) {
            throw new IllegalArgumentException(
                    "Assignments list must not be null."
            );
        }

        int totalTasks = 0;
        int completedTasks = 0;
        double completedHours = 0.0;
        double pendingHours = 0.0;

        String normalizedCourse = course.trim().toUpperCase(Locale.ROOT);

        for (Assignment a : assignments) {
            String assignmentCourse = a.getCourse().trim().toUpperCase(Locale.ROOT);

            if (assignmentCourse.equals(normalizedCourse)) {
                totalTasks++;

                if (a.isCompleted()) {
                    completedTasks++;
                    completedHours += a.getEstimatedHours();

                } else {
                    pendingHours += a.getEstimatedHours();
                }

            }
        }

        return new CourseSummary(
                course,
                totalTasks,
                completedTasks,
                completedHours,
                pendingHours
        );
    }

    public static List<CourseSummary> calculateAllCourseSummaries(
            List<String> registeredCourses,
            List<Assignment> assignments
    )
    {
        if (registeredCourses == null || assignments == null) {
            throw new IllegalArgumentException("Lists must not be null.");
        }


        List<CourseSummary> summaries = new ArrayList<>();
        for (String course : registeredCourses) {

            CourseSummary summary = calculateCourseSummary(
                    course, assignments
            );
            summaries.add(summary);

        }
        return summaries;
    }
}