
import java.util.PriorityQueue;

public class PriorityTaskQueue {

    PriorityQueue<Task> pq = new PriorityQueue<>((a,b) -> a.priority - b.priority);

    public void add(Task t) {
        pq.add(t);
    }

    public void process() {
        if (pq.isEmpty()) {
            System.out.println("No tasks in priority queue.");
            return;
        }

        Task t = pq.poll();
        System.out.println("Processing Task: " + t);
    }
}
