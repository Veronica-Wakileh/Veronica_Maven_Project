package com.backend.training;

public class DataTask implements Task<String> {

    int id;
    private String description;
    final int priority;
    TaskStatus status;

    DataTask (int id, String description, int priority){
        this.id = id;
        this.description = description;
        this.priority = priority;
        status = TaskStatus.PENDING;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public synchronized String execute() {
        if (status == TaskStatus.PENDING){
            System.out.println("Thread name: " + Thread.currentThread().getName() + "Description: " + description);
            status = TaskStatus.COMPLETED;
            return "SUCCESS: Processed task #" + id;
        }
        return null;
    }

    @Override
    public int getPriority() {
        return priority;
    }

    @Override
    public TaskStatus getStatus() {
        return status;
    }
}
