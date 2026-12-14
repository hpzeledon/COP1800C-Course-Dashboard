package agent.tools;

import agent.model.Assignment;
import agent.model.CourseSummary;
import java.util.ArrayList;
import java.util.List;

public class CourseProgressCalculatorDemo {

    public static void main(String[] args) {

        List<Assignment> assignments = new ArrayList<>();

        assignments.add(new Assignment(
                "ASG-1", "COP1800C", "Java Quiz",
                4.0, "TBD", true
        ));

        assignments.add(new Assignment(
                "ASG-2", "cop1800c", "Final Project",
                6.0, "TBD", false
        ));

        assignments.add(new Assignment(
                "ASG-3", "Networking", "VLAN Lab",
                3.0, "TBD", false
        ));


        CourseSummary summary =
                CourseProgressCalculator.calculateCourseSummary(
                        "COP1800C", assignments
                );

        System.out.println("Course: " + summary.getCourse());
        System.out.println("Total: " + summary.getTotalTasks());
        System.out.println("Completed: " + summary.getCompletedTasks());
        System.out.println("Pending: " + summary.getPendingTasks());
        System.out.println("Total hours: " + summary.getTotalHours());
        System.out.println("Progress: " + summary.getProgressPercentage() + "%");
    }


}