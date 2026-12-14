package agent.tools;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class CoursePersistenceDemo {

    public static void main(String[] args) throws IOException {

        Path path = Files.createTempDirectory("dashboard-test")
                .resolve("assignments.json");

        PendingAssignmentsTool tool = new PendingAssignmentsTool(path);

        System.out.println("Initial courses: "
                + tool.getRegisteredCourses());

        System.out.println("Course added: "
                + tool.addCourse("Statistics"));

        System.out.println("Duplicate added: "
                + tool.addCourse("statistics"));

        // Simulate restarting the program
        PendingAssignmentsTool reloaded = new PendingAssignmentsTool(path);

        System.out.println("Reloaded courses: "
                + reloaded.getRegisteredCourses());

        System.out.println("Total assignments: "
                + reloaded.getAllAssignments().size());

        System.out.println("JSON location: " + path);
    }
}