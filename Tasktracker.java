// TaskTrackerSimple.java
// Very basic program with >20 lines for Git demo

public class TaskTrackerSimple {
    public static void main(String[] args) {
        // Create an array of tasks
        String[] tasks = new String[5];
        tasks[0] = "Learn Git basics";
        tasks[1] = "Write simple Java program";
        tasks[2] = "Delete 10 lines for versioning demo";
        tasks[3] = "Push code to GitHub";
        tasks[4] = "Pull updates from collaborator";

        // Print tasks
        System.out.println("My Task List:");
        for (int i = 0; i < tasks.length; i++) {
            System.out.println((i+1) + ". " + tasks[i]);
        }

        // Mark one task as done
        System.out.println("\nMarking task 1 as done...");
        tasks[0] = tasks[0] + " ✅";

        // Print updated tasks
        System.out.println("\nUpdated Task List:");
        for (int i = 0; i < tasks.length; i++) {
            System.out.println((i+1) + ". " + tasks[i]);
        }
    }
}
