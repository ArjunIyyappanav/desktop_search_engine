package com.arjun.desktop_search_engine.mapreduce;

import java.util.concurrent.Callable;

public class Worker<T> implements Callable<T> {
    private final Callable<T> task;

    public Worker(Callable<T> task) {
        this.task = task;
    }

    @Override
    public T call() throws Exception {
        return task.call();
    }
}
