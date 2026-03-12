
import java.util.Stack;

public class UndoStack {

    Stack<Task> stack = new Stack<>();

    public void push(Task task) {
        stack.push(task);
    }

    public Task undo() {
        if (stack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return null;
        }
        return stack.pop();
    }
}
