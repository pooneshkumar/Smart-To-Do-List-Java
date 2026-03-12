
public class TaskLinkedList {

    Task head;

    public void addTask(Task task) {
        if (head == null) {
            head = task;
            return;
        }

        Task temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = task;
    }

    public Task deleteTask(int id) {
        if (head == null) return null;

        if (head.id == id) {
            Task removed = head;
            head = head.next;
            return removed;
        }

        Task prev = head;
        Task curr = head.next;

        while (curr != null) {
            if (curr.id == id) {
                prev.next = curr.next;
                return curr;
            }
            prev = curr;
            curr = curr.next;
        }

        return null;
    }

    public Task searchTask(int id) {
        Task temp = head;

        while (temp != null) {
            if (temp.id == id) {
                return temp;
            }
            temp = temp.next;
        }

        return null;
    }

    public void displayTasks() {
        Task temp = head;

        if (temp == null) {
            System.out.println("No tasks available.");
            return;
        }

        while (temp != null) {
            System.out.println(temp);
            temp = temp.next;
        }
    }
}
