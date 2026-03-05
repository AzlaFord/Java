public class Task {
    String task;
    boolean done;
    Task(String task , boolean done){
        this.task = task;
        this.done = done;
    }
    @Override
    public String toString(){
        return task + ":" +(done ? true: false);
    }
    public void markDone(){
        this.done = true;
    }
    public void toggleDone(){
        this.done = !this.done;
    }
}