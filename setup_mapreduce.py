import os

base_dir = "c:/Users/Arjun I/Documents/Projects/desktop_search_engine/src/main/java/com/arjun/desktop_search_engine/mapreduce"

mapper_code = """package com.arjun.desktop_search_engine.mapreduce;

import java.util.List;

public interface Mapper<K1, V1, K2, V2> {
    List<Pair<K2, V2>> map(K1 key, V1 value);
}
"""

reducer_code = """package com.arjun.desktop_search_engine.mapreduce;

import java.util.List;

public interface Reducer<K2, V2, K3, V3> {
    List<Pair<K3, V3>> reduce(K2 key, List<V2> values);
}
"""

input_split_code = """package com.arjun.desktop_search_engine.mapreduce;

import java.util.List;

public class InputSplit<K, V> {
    private final List<Pair<K, V>> data;

    public InputSplit(List<Pair<K, V>> data) {
        this.data = data;
    }

    public List<Pair<K, V>> getData() {
        return data;
    }
}
"""

job_context_code = """package com.arjun.desktop_search_engine.mapreduce;

import java.util.List;

public class JobContext<K1, V1, K2, V2, K3, V3> {
    private Mapper<K1, V1, K2, V2> mapper;
    private Reducer<K2, V2, K3, V3> reducer;
    private List<InputSplit<K1, V1>> inputSplits;
    private int numWorkers;

    public JobContext(Mapper<K1, V1, K2, V2> mapper, Reducer<K2, V2, K3, V3> reducer, List<InputSplit<K1, V1>> inputSplits, int numWorkers) {
        this.mapper = mapper;
        this.reducer = reducer;
        this.inputSplits = inputSplits;
        this.numWorkers = numWorkers;
    }

    public Mapper<K1, V1, K2, V2> getMapper() {
        return mapper;
    }

    public Reducer<K2, V2, K3, V3> getReducer() {
        return reducer;
    }

    public List<InputSplit<K1, V1>> getInputSplits() {
        return inputSplits;
    }

    public int getNumWorkers() {
        return numWorkers;
    }
}
"""

job_code = """package com.arjun.desktop_search_engine.mapreduce;

import java.util.List;

public class Job<K1, V1, K2, V2, K3, V3> {
    private final JobContext<K1, V1, K2, V2, K3, V3> context;

    public Job(JobContext<K1, V1, K2, V2, K3, V3> context) {
        this.context = context;
    }

    public List<Pair<K3, V3>> run() throws InterruptedException {
        JobScheduler<K1, V1, K2, V2, K3, V3> scheduler = new JobScheduler<>(context);
        return scheduler.schedule();
    }
}
"""

map_task_code = """package com.arjun.desktop_search_engine.mapreduce;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class MapTask<K1, V1, K2, V2> implements Callable<List<Pair<K2, V2>>> {
    private final Mapper<K1, V1, K2, V2> mapper;
    private final InputSplit<K1, V1> split;

    public MapTask(Mapper<K1, V1, K2, V2> mapper, InputSplit<K1, V1> split) {
        this.mapper = mapper;
        this.split = split;
    }

    @Override
    public List<Pair<K2, V2>> call() {
        List<Pair<K2, V2>> result = new ArrayList<>();
        for (Pair<K1, V1> pair : split.getData()) {
            List<Pair<K2, V2>> mapped = mapper.map(pair.getKey(), pair.getValue());
            if (mapped != null) {
                result.addAll(mapped);
            }
        }
        return result;
    }
}
"""

reduce_task_code = """package com.arjun.desktop_search_engine.mapreduce;

import java.util.List;
import java.util.concurrent.Callable;

public class ReduceTask<K2, V2, K3, V3> implements Callable<List<Pair<K3, V3>>> {
    private final Reducer<K2, V2, K3, V3> reducer;
    private final K2 key;
    private final List<V2> values;

    public ReduceTask(Reducer<K2, V2, K3, V3> reducer, K2 key, List<V2> values) {
        this.reducer = reducer;
        this.key = key;
        this.values = values;
    }

    @Override
    public List<Pair<K3, V3>> call() {
        return reducer.reduce(key, values);
    }
}
"""

shuffle_manager_code = """package com.arjun.desktop_search_engine.mapreduce;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShuffleManager<K2, V2> {
    public Map<K2, List<V2>> shuffle(List<Pair<K2, V2>> mapResults) {
        Map<K2, List<V2>> shuffled = new HashMap<>();
        for (Pair<K2, V2> pair : mapResults) {
            shuffled.computeIfAbsent(pair.getKey(), k -> new ArrayList<>()).add(pair.getValue());
        }
        return shuffled;
    }
}
"""

worker_code = """package com.arjun.desktop_search_engine.mapreduce;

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
"""

job_scheduler_code = """package com.arjun.desktop_search_engine.mapreduce;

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
"""

files = {
    "Mapper.java": mapper_code,
    "Reducer.java": reducer_code,
    "InputSplit.java": input_split_code,
    "JobContext.java": job_context_code,
    "Job.java": job_code,
    "MapTask.java": map_task_code,
    "ReduceTask.java": reduce_task_code,
    "ShuffleManager.java": shuffle_manager_code,
    "Worker.java": worker_code,
    "JobScheduler.java": job_scheduler_code
}

for filename, content in files.items():
    with open(os.path.join(base_dir, filename), "w") as f:
        f.write(content)

print("MapReduce classes populated.")
