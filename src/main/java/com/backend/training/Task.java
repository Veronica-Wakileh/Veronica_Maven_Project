package com.backend.training;

public interface Task <R> {

    R execute();
    TaskStatus getStatus();

    int getPriority();
}
