package com.backend.training;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.*;

public class TaskEngine <R, T extends Task<R>>{
    PriorityBlockingQueue <T> priorityBlockingQueue = new PriorityBlockingQueue<T>(10, Comparator.comparingInt(Task::getPriority));

    public void addTask (T task){
        priorityBlockingQueue.add(task);
    }

    public List<T> getPendingTasks (){

        List<T> pendingTasks = new ArrayList<>();
        for(T task: priorityBlockingQueue){
            if(task.getStatus() == TaskStatus.PENDING){
                pendingTasks.add(task);
            }
        }
        pendingTasks.sort(Comparator.comparingInt(Task::getPriority));
        return pendingTasks;
    }

    void processTasksAsync (int threadCount){

        List<T> batch = new ArrayList<>();

        priorityBlockingQueue.drainTo(batch);

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        List<Future<R>> futures = new ArrayList<>();

        for (T task: batch){
            if (task.getStatus() == TaskStatus.PENDING){
                futures.add(executor.submit(() -> task.execute()));
            }
        }

        for(Future<R> f: futures){
            try{
                System.out.println(f.get());
            } catch (ExecutionException | InterruptedException e) {
                e.printStackTrace();
            }
        }

        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }
}
