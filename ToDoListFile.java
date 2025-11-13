import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ToDoListFile {
    static final String FILE_NAME = "tasks.txt";

    public static void main(String[] args) {
        ArrayList<String> tasks = loadTasks(); // Load tasks from file
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== TO-DO LIST ======");
            System.out.println("1. Add a task");
            System.out.println("2. View all tasks");
            System.out.println("3. Remove a task");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter a new task: ");
                    String task = sc.nextLine();
                    tasks.add(task);
                    saveTasks(tasks);
                    System.out.println("✅ Task added!");
                    break;

                case 2:
                    System.out.println("\nYour Tasks:");
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks found!");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter task number to remove: ");
                    int num = sc.nextInt();
                    if (num > 0 && num <= tasks.size()) {
                        tasks.remove(num - 1);
                        saveTasks(tasks);
                        System.out.println("🗑️ Task removed!");
                    } else {
                        System.out.println("❌ Invalid task number!");
                    }
                    break;

                case 4:
                    System.out.println("👋 Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("❗ Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }

    // ✅ Function to load tasks from file
    private static ArrayList<String> loadTasks() {
        ArrayList<String> tasks = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                tasks.add(line);
            }
        } catch (IOException e) {
            // No file yet, ignore
        }
        return tasks;
    }

    // ✅ Function to save tasks to file
    private static void saveTasks(ArrayList<String> tasks) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String task : tasks) {
                bw.write(task);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error saving tasks: " + e.getMessage());
        }
    }
}
