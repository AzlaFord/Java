import java.util.ArrayList;

public class ToDoList {
    ArrayList<Task> tasks;
    public ToDoList(){
        tasks = new ArrayList<>();
    }
    public void addTask(Task t){
        tasks.add(t);
    }
    public void deleteTask(int index){
        if(index >=0 && index < tasks.size()){
            tasks.remove(index);
        }else{
            System.out.println("Index gresit, nu a fost gasit task-ul!");
        }
    }
    public void markAsDone(int index){
        if (index >=0 && index < tasks.size()){
            tasks.get(index).markDone();
        }else{
            System.out.println("Index gresit, nu a fost gasit task-ul!");
        }
    }
    public void listTasks(){
        if(tasks.isEmpty()) {
            System.out.println("Lista este goala!");
            return;
        }else{
            for(int i=0; i< tasks.size();i++){
                System.out.println(i+": "+ tasks.get(i));
            }
        }
    }
}
