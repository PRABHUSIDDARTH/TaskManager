import java.util.*;

public class Task {
    protected int id;
    protected static int next = 001;
    protected String title;
    protected String status;

    public void setId() {
        this.id = next;
        next++;
    }
    public int getId(){
        return id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setStatus(String status) {
        this.status=status;

    }

    public String getStatus() {
        return status;
    }
    public void details(){
        System.out.println("Task ID: "+getId());
        System.out.println("Task Name: "+getTitle());
        System.out.println("Task Status: "+getStatus());
        System.out.println();

    }
}
