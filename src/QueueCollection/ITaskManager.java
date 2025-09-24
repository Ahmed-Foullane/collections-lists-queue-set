package QueueCollection;

public interface ITaskManager {
    void addTask(Task task);
    void displayAllTaskByPriorityOrder();
    int showTotalOfTasks();
    boolean removeTaskById(int id);
    Task searchByDescription(String description);
}
