package com.arjun.desktop_search_engine.mapreduce;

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
