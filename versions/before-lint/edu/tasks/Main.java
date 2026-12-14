package edu.tasks;

import java.util.List;
import java.util.Scanner;

public final class Main {
    private Main() { }
    public static void main(String[] args) {
        TaskService service = new TaskService();
        System.out.println("Task Manager 1.0 | type help");
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) break;
                String[] parts = scanner.nextLine().strip().split("\\s+", 2);
                String arg = parts.length == 2 ? (String) parts[1] : "";
                try {
                    switch (parts[0]) {
                        case "add" -> System.out.println("Added: " + service.add(arg));
                        case "list" -> new Main().printTasks(service.list());
                        case "done" -> System.out.println("Completed: " + service.complete(Integer.parseInt(arg)));
                        case "delete" -> System.out.println("Deleted: " + service.delete(Integer.parseInt(arg)));
                        case "search" -> printTasks(service.search(arg));
                        case "help" -> System.out.println("add TITLE | list | done ID | delete ID | search QUERY | exit");
                        case "exit" -> { System.out.println("Bye"); return; }
                        default -> System.out.println("Unknown command");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: ID must be an integer");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }
    private static void printTasks(List<Task> tasks) {
        if (tasks.isEmpty()) System.out.println("No tasks");
        else tasks.forEach(System.out::println);
    }
}
