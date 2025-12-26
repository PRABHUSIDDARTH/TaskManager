import java.util.*;

public class TaskMan {
    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String title, int status){
        Task task = new Task();
        task.setId();
        task.setTitle(title);
        if(status==0) task.setStatus("ToDo");
        if(status==1) task.setStatus("In-Progress");
        if(status==2) task.setStatus("Done!");
        boolean add = tasks.add(task);
        if(add) System.out.println("Task added Successfully!");
        else System.out.println("Error in Adding");
    }

    public void updateTaskStatus(int id, int status) {
        boolean found = false;

        for (Task task : tasks) {
            if (task.getId() == id) {
                if(status==0) task.setStatus("ToDo");
                if(status==1) task.setStatus("In-Progress");
                if(status==2) task.setStatus("Done!");
                found = true;
                System.out.println("Task status updated successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Task not found!");
        }
    }

    public void deleteTask(int id){
        boolean found = false;

        for(Task task:tasks){
            if(task.getId()==id){
                tasks.remove(task);
                found = true;
                System.out.println("Task deleted Successfully!");
            }
        }
        if(!found){
            System.out.println("Task not found!");
        }
    }
    public void displayTasks(){
        for(Task task:tasks){
            task.details();

        }
    }


}
