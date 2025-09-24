package QueueCollection;

import java.util.PriorityQueue;
import java.util.Queue;

public class TaskManager implements ITaskManager {
    private Queue<Task> tasks = new PriorityQueue<>();

    @Override
    public void addTask(Task task) {
        tasks.offer(task);
    }

    @Override
    public void displayAllTaskByPriorityOrder() {
        for (Task t: tasks){
            System.out.println(t);
        }
        System.out.println("-------------");
        while (!tasks.isEmpty()){
            System.out.println(tasks.poll());
        }
    }

    @Override
    public int showTotalOfTasks() {
        return tasks.size();
    }

    @Override
    public boolean removeTaskById(int id) {
        for (Task t: tasks){
            if (t.getId() == id){
                tasks.remove(t);
                return true;
            }
        }
        return false;
    }

    @Override
    public Task searchByDescription(String description) {
        for (Task t: tasks){
            if (t.getDescription().equals(description)){
                System.out.println(t);
            }

        }
        return null;
    }
}
