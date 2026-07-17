package com.arjun.desktop_search_engine.mapreduce;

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
