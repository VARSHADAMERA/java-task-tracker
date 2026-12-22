package main.java;


import java.util.Arrays;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        TaskManager taskManager = new TaskManager();

        //Load previously saved tasks
        taskManager.loadTasks();

        if(args.length == 0){
            System.out.println("Please enter the name of the task you would like to run.");
            return;
        }

        String command = args[0];

        switch (command.toLowerCase()) {
            case "add":
                if(args.length<2){
                    System.out.println("Usage: add \"task description\"");
                    return;
                }
                String description = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
                taskManager.addTask(description);
                break;

            case "list":
                if (args.length != 1) {
                    System.out.println("Usage: list");
                    return;
                }

                taskManager.listTasks();
                break;

            case "update":
                if (args.length < 3) {
                    System.out.println("Usage: update <id> \"new description\"");
                    return;
                }

                try {
                    int updateId = Integer.parseInt(args[1]);

                    String newDescription = String.join(" ",
                            java.util.Arrays.copyOfRange(args, 2, args.length));

                    taskManager.updateTask(updateId, newDescription);

                } catch (NumberFormatException e) {
                    System.out.println("Task ID must be a number.");
                }

                break;

            case "delete":

                if (args.length != 2) {
                    System.out.println("Usage: delete <id>");
                    return;
                }

                try {
                    int deleteId = Integer.parseInt(args[1]);
                    taskManager.deleteTask(deleteId);

                } catch (NumberFormatException e) {
                    System.out.println("Task ID must be a number.");
                }

                break;

            case "mark-in-progress":
            case "mark-done":
                if (args.length != 2) {
                    System.out.println("Usage: " + command + " <id>");
                    return;
                }

                Integer id = parseTaskId(args[1]);

                if (id == null) return;

                String status = command.equalsIgnoreCase("mark-done")
                        ? "done"
                        : "in-progress";

                taskManager.updateTaskStatus(id, status);
                break;

            default:
                System.out.println("Invalid command!");
                System.out.println("Available commands: add, list, update, delete, mark-in-progress,  mark-done");
        }
        }

    private static Integer parseTaskId(String value) {
        try {
            int id = Integer.parseInt(value);

            if (id <= 0) {
                System.out.println("Task ID must be a positive number.");
                return null;
            }

            return id;

        } catch (NumberFormatException e) {
            System.out.println("Invalid Task ID. Please enter a number.");
            return null;
        }
    }
    }



