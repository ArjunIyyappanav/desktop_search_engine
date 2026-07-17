package com.arjun.desktop_search_engine.mapreduce;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class JobScheduler<K1, V1, K2, V2, K3, V3> {
    private final JobContext<K1, V1, K2, V2, K3, V3> context;

    public JobScheduler(JobContext<K1, V1, K2, V2, K3, V3> context) {
        this.context = context;
    }

    public List<Pair<K3, V3>> schedule() throws InterruptedException {
        int numWorkers = context.getNumWorkers();
        ExecutorService executor = Executors.newFixedThreadPool(numWorkers);

        List<Callable<List<Pair<K2, V2>>>> mapTasks = new ArrayList<>();
        for (InputSplit<K1, V1> split : context.getInputSplits()) {
            mapTasks.add(new Worker<>(new MapTask<>(context.getMapper(), split)));
        }

        List<Future<List<Pair<K2, V2>>>> mapFutures = executor.invokeAll(mapTasks);
        List<Pair<K2, V2>> mapResults = new ArrayList<>();
        try {
            for (Future<List<Pair<K2, V2>>> future : mapFutures) {
                mapResults.addAll(future.get());
            }
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        ShuffleManager<K2, V2> shuffleManager = new ShuffleManager<>();
        Map<K2, List<V2>> shuffled = shuffleManager.shuffle(mapResults);

        List<Callable<List<Pair<K3, V3>>>> reduceTasks = new ArrayList<>();
        for (Map.Entry<K2, List<V2>> entry : shuffled.entrySet()) {
            reduceTasks.add(new Worker<>(new ReduceTask<>(context.getReducer(), entry.getKey(), entry.getValue())));
        }

        List<Future<List<Pair<K3, V3>>>> reduceFutures = executor.invokeAll(reduceTasks);
        List<Pair<K3, V3>> finalResults = new ArrayList<>();
        try {
            for (Future<List<Pair<K3, V3>>> future : reduceFutures) {
                List<Pair<K3, V3>> res = future.get();
                if (res != null) {
                    finalResults.addAll(res);
                }
            }
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        executor.shutdown();
        return finalResults;
    }
}
