import java.util.*;

public class TaskScheduler {
    private PriorityQueue<Task> taskQueue;
    private Map<Integer, Task> taskFinder;
    private Stack<Task> history;

    public TaskScheduler() {
        taskQueue = new PriorityQueue<>();
        taskFinder = new HashMap<>();
        history = new Stack<>();
    }

    public void addTask(int id, String name, int priority) {
        Task newTask = new Task(id, name, priority);
        taskQueue.add(newTask);
        taskFinder.put(id, newTask);
        System.out.println("Success: '" + name + "' has been added.");
    }

    public void processNext() {
        if (!taskQueue.isEmpty()) {
            Task processed = taskQueue.poll();
            taskFinder.remove(processed.id);
            history.push(processed);
            System.out.println("Action: Now processing " + processed.name);
        } else {
            System.out.println("Notice: No tasks currently in queue.");
        }
    }

    public void undo() {
        if (!history.isEmpty()) {
            Task recovered = history.pop();
            taskQueue.add(recovered);
            taskFinder.put(recovered.id, recovered);
            System.out.println("Undo: '" + recovered.name + "' restored to queue.");
        } else {
            System.out.println("Notice: Nothing to undo.");
        }
    }

    public void displayAll() {
        System.out.println("\n--- Current Task List ---");
        if (taskQueue.isEmpty()) System.out.println("Empty");
        for (Task t : taskQueue) System.out.println(t);
    }
    public void search(int id) {
        if (taskFinder.containsKey(id)) {
            Task found = taskFinder.get(id);
            System.out.println("--> Task Found: " + found.name + " [Priority: " + found.priority + "]");
        } else {
            System.out.println("--> Search Error: Task ID " + id + " not found.");
        }
    }
}