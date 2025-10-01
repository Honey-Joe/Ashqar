import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class ScheduleManager {
    private List<Task> tasks = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        System.out.println("=== Astronaut Schedule Organizer ===");
        while (true) {
            showMenu();
            int choice = getChoice();
            switch (choice) {
                case 1: addTask(); break;
                case 2: removeTask(); break;
                case 3: viewTasks(); break;
                case 4: System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\n1. Add Task\n2. Remove Task\n3. View Tasks\n4. Exit");
        System.out.print("Choose option: ");
    }

    private int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void addTask() {
        System.out.print("Description: ");
        String description = scanner.nextLine();
        
        LocalTime startTime = getTime("Start time (HH:MM): ");
        if (startTime == null) return;
        
        LocalTime endTime = getTime("End time (HH:MM): ");
        if (endTime == null) return;
        
        System.out.print("Priority (1-5): ");
        int priority = getPriority();
        if (priority == -1) return;

        tasks.add(new Task(description, startTime, endTime, priority));
        System.out.println("Task added successfully!");
    }

    private LocalTime getTime(String prompt) {
        System.out.print(prompt);
        try {
            return LocalTime.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("HH:mm"));
        } catch (DateTimeParseException e) {
            System.out.println("Invalid time format. Use HH:MM");
            return null;
        }
    }

    private int getPriority() {
        try {
            int priority = Integer.parseInt(scanner.nextLine());
            return (priority >= 1 && priority <= 5) ? priority : -1;
        } catch (NumberFormatException e) {
            System.out.println("Invalid priority. Use 1-5");
            return -1;
        }
    }

    private void removeTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to remove.");
            return;
        }
        
        viewTasks();
        System.out.print("Enter task number to remove: ");
        try {
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            if (index >= 0 && index < tasks.size()) {
                tasks.remove(index);
                System.out.println("Task removed successfully!");
            } else {
                System.out.println("Invalid task number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled.");
            return;
        }
        
        tasks.sort(Comparator.comparing(Task::getStartTime));
        System.out.println("\n=== Daily Schedule ===");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }
}