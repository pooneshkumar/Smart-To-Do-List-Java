
import java.util.*;

public class Main {

    static TaskLinkedList taskList = new TaskLinkedList();
    static UndoStack undoStack = new UndoStack();
    static PriorityTaskQueue priorityQueue = new PriorityTaskQueue();
    static HashMap<Integer, Task> taskMap = new HashMap<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\nSMART TO-DO LIST MANAGER");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. View Tasks");
            System.out.println("4. Search Task");
            System.out.println("5. Process Priority Task");
            System.out.println("6. Undo Delete");
            System.out.println("7. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Task Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Priority (1 High - 5 Low): ");
                    int priority = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Deadline: ");
                    String deadline = sc.nextLine();

                    Task task = new Task(id, name, priority, deadline);

                    taskList.addTask(task);
                    taskMap.put(id, task);
                    priorityQueue.add(task);

                    System.out.println("Task Added!");
                    break;

                case 2:
                    System.out.print("Enter Task ID to delete: ");
                    int deleteId = sc.nextInt();

                    Task removed = taskList.deleteTask(deleteId);

                    if (removed != null) {
                        undoStack.push(removed);
                        taskMap.remove(deleteId);
                        System.out.println("Task Deleted.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case 3:
                    taskList.displayTasks();
                    break;

                case 4:
                    System.out.print("Enter Task ID to search: ");
                    int searchId = sc.nextInt();

                    Task found = taskMap.get(searchId);

                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case 5:
                    priorityQueue.process();
                    break;

                case 6:
                    Task undoTask = undoStack.undo();
                    if (undoTask != null) {
                        taskList.addTask(undoTask);
                        taskMap.put(undoTask.id, undoTask);
                        priorityQueue.add(undoTask);
                        System.out.println("Undo successful.");
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
