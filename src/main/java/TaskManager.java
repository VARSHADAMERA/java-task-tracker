    package main.java;
    import com.fasterxml.jackson.databind.ObjectMapper;
    import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
    import java.io.File;
    import java.io.IOException;
    import com.fasterxml.jackson.core.type.TypeReference;
    import java.util.ArrayList;
    import java.util.Iterator;

    public class TaskManager {
       private ArrayList<Task> tasks = new ArrayList<Task>();    //to store Task objects

        private int nextId = 1;

        private final String FILE_NAME = "tasks.json";
        private final ObjectMapper mapper = new ObjectMapper().
                                                 registerModule(new JavaTimeModule());

        public void addTask(String description){
           Task task = new Task(nextId, description);
           tasks.add(task);
           nextId++;
           saveTasks();
           System.out.println("Task added successfully!");
        }

        //A method listTasks() that displays all tasks.
        public void listTasks(){
            if(tasks.isEmpty()){
                System.out.println("There are no tasks in the system!");
                return;
            }
            for(Task t:tasks){
                System.out.println(t.getId()+" "+t.getDescription()+" "+t.getStatus());
            }
        }

        //Update task
        public void updateTask(int id, String newDescription){
            for(Task t:tasks) {
                if (t.getId() == id) {
                    t.setDescription(newDescription);
                    saveTasks();
                    System.out.println("Task updated successfully!");
                    return;
                }
            }
            System.out.println("Task id not found!");
        }

        //Delete task
        public void deleteTask(int id) {
            Iterator<Task> iterator = tasks.iterator();
            while (iterator.hasNext()) {
                Task task = iterator.next();
                if (task.getId() == id) {
                    iterator.remove();
                    saveTasks();
                    System.out.println("Task deleted successfully!");
                    return;

                }
            }
            System.out.println("Task id does not exist!");
        }


        //update task status
        public void updateTaskStatus(int id, String status){
            for(Task t:tasks) {
                if (t.getId() == id) {
                    t.setStatus(status);
                    saveTasks();

                    System.out.println("Task updated successfully!");
                    return;
                }
            }
            System.out.println("Task id not found!");
        }

        //Save task - Convert ArrayList into JSON and save to file
        public void saveTasks(){
            try{
                mapper.writerWithDefaultPrettyPrinter()
                        .writeValue(new File(FILE_NAME), tasks);

                System.out.println("Tasks saved successfully!");
            }
            catch(IOException ioe){
                System.out.println("Error saving Tasks!"+ioe.getMessage());
            }
        }

        //load task - Read JSON and recreate Task objects
        public void loadTasks(){
            File file = new File(FILE_NAME);
            if(!file.exists()){
                System.out.println("No previous task data found. Starting fresh.");
                return;
            }
            try{
                ArrayList<Task> loadedTasks = mapper.readValue(
                        file,
                        new  TypeReference<ArrayList<Task>>(){}
                );

                tasks.clear();
                tasks.addAll(loadedTasks);

                // Continue IDs from the highest existing task ID.
                nextId = tasks.stream()
                        .mapToInt(Task::getId)
                        .max()
                        .orElse(0)+1;

                System.out.println("Tasks loaded successfully!");
            }
            catch(IOException e){
                System.out.println("Error loading Tasks!"+e.getMessage());
            }
        }

    }
