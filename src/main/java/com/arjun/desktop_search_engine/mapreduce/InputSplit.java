package com.arjun.desktop_search_engine.mapreduce;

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
