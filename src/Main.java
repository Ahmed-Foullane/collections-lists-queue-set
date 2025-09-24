import QueueCollection.ITaskManager;
import QueueCollection.Task;
import QueueCollection.TaskManager;
import SetCollection.Account;
import SetCollection.Bank;
import SetCollection.IBank;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
//        ----------------------------------------------------------------
//        IBank bank = new Bank();
//        Account account = new Account(3, 55.22, "ahmed");
//        bank.addAccount(account);
//        bank.displayAllAccounts();
//        System.out.println(bank.getTotalAccounts());
//        System.out.println(bank.searchAccountByHolderName("ahmed")) ;
//        System.out.println(bank.removeByAccountNumber(3));
//        ----------------------------------------------------------------

        ITaskManager taskManager = new TaskManager();
        Task task = new Task(1, 5, "live coding");
        Task task1 = new Task(2, 3, "debriefing");
        Task task2 = new Task(2, 22, "debriefing");
        Task task3 = new Task(2, 22, "debriefing");
        Task task4 = new Task(2, 1, "debriefing");
        taskManager.addTask(task);
        taskManager.addTask(task3);
        taskManager.addTask(task2);
        taskManager.addTask(task4);
        taskManager.addTask(task1);
        taskManager.displayAllTaskByPriorityOrder();
    }
}