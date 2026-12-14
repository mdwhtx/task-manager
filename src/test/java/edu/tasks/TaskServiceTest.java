package edu.tasks;

public final class TaskServiceTest {
    public static void main(String[] args) {
        TaskService service = new TaskService();
        Task task = service.add("Prepare report");
        if (task.id() != 1 || task.done()
                || service.list().size() != 1
                || !task.title().equals("Prepare report")) {
            throw new AssertionError("TC-02: task was not added correctly");
        }
        System.out.println("TC-02 PASS: new task is saved in the list");
    }
}
