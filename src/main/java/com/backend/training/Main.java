package com.backend.training;

public class Main {

    public static void main (String[] args){
        TaskEngine<String, DataTask> taskEngine = new TaskEngine<String, DataTask>();
        DataTask task1 = new DataTask(0, "Task 1", 2);
        DataTask task2 = new DataTask(0, "Task 1", 2);
        DataTask task3 = new DataTask(0, "Task 1", 2);
        DataTask task4 = new DataTask(0, "Task 1", 2);
        DataTask task5 = new DataTask(0, "Task 1", 2);

        task2.setStatus(TaskStatus.COMPLETED);
        task3.setStatus(TaskStatus.FAILED);
        taskEngine.addTask(task1);
        taskEngine.addTask(task2);
        taskEngine.addTask(task3);
        taskEngine.addTask(task4);
        taskEngine.addTask(task5);

        taskEngine.processTasksAsync(2);

        TaskInspector taskInspector = new TaskInspector();
        taskInspector.inspectObject(task5);
    }
}
