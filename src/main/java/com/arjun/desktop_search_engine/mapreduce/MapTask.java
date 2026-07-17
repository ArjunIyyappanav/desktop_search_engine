package com.arjun.desktop_search_engine.mapreduce;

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
