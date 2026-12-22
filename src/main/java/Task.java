package main.java;

import java.time.LocalDateTime;
import java.util.Locale;

public class Task {
    private int id;
    private String description;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Task(){

    }

    public Task(int id, String description) {

        LocalDateTime now = LocalDateTime.now();

        this.id = id;
        this.description = description;
        this.status = "todo";
        this.createdAt = now;
        this.updatedAt = now;
    }


    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setDescription(String description) {
        if(description==null || description.isBlank()){
            System.out.println("Description cannot be empty");
            return;
        }
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }


    public void setStatus(String status) {
        if(status==null || status.isBlank()){
            System.out.println("Status cannot be empty");
            return;
        }
        if(status.equalsIgnoreCase("done")||status.equalsIgnoreCase("in-progress")|| status.equalsIgnoreCase("todo")){
            this.status = status.toLowerCase();
            this.updatedAt = LocalDateTime.now();
        }
        else{
            System.out.println("Invalid status");
            return;
        }
    }


}
