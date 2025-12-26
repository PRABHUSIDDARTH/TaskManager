import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskMan tasks = new TaskMan();
        while(true) {
            System.out.println("Enter Choice: ");
            System.out.println("1 --- Create Task");
            System.out.println("2 --- update Task");
            System.out.println("3 --- Delete Task");
            System.out.println("4 --- Display Tasks and Exit");
            int c = sc.nextInt();
            sc.nextLine();  //consume newline
            switch (c) {
                case 1:
                    System.out.println("Enter Task Name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter Status: ");
                    System.out.println("0 -- ToDo");
                    System.out.println("1 -- In-Progress");
                    System.out.println("2 -- Done");
                    int st = sc.nextInt();
                    tasks.addTask(name, st);
                    tasks.displayTasks();
                    break;
                case 2:
                    System.out.println("Enter Id of Task: ");
                    int id = sc.nextInt();
                    System.out.println("Enter Status: ");
                    System.out.println("0 -- ToDo");
                    System.out.println("1 -- In-Progress");
                    System.out.println("2 -- Done");
                    int s = sc.nextInt();
                    tasks.updateTaskStatus(id, s);
                    tasks.displayTasks();
                    break;
                case 3:
                    System.out.println("Enter Id of Task: ");
                    int idd = sc.nextInt();
                    tasks.deleteTask(idd);
                    tasks.displayTasks();
                    break;
                case 4:
                    tasks.displayTasks();
                    return;
                default:
                    System.out.println("Enter Valid Option");
                    break;


            }
        }




    }
}