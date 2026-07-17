package com.arjun.desktop_search_engine.mapreduce;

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
