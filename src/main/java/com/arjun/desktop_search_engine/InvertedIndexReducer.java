package com.arjun.desktop_search_engine;

import com.arjun.desktop_search_engine.mapreduce.Pair;
import com.arjun.desktop_search_engine.mapreduce.Reducer;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class InvertedIndexReducer implements Reducer<String, String, String, List<String>> {
    @Override
    public List<Pair<String, List<String>>> reduce(String word, List<String> values) {
        List<Pair<String, List<String>>> result = new ArrayList<>();
        Set<String> uniqueLocations = new HashSet<>(values);
        result.add(new Pair<>(word, new ArrayList<>(uniqueLocations)));
        return result;
    }
}
