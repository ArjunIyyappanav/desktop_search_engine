package com.arjun.desktop_search_engine.mapreduce;

import java.util.List;

public interface Mapper<K1, V1, K2, V2> {
    List<Pair<K2, V2>> map(K1 key, V1 value);
}
