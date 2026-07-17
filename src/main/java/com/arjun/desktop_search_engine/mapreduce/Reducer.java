package com.arjun.desktop_search_engine.mapreduce;

import java.util.List;

public interface Reducer<K2, V2, K3, V3> {
    List<Pair<K3, V3>> reduce(K2 key, List<V2> values);
}
