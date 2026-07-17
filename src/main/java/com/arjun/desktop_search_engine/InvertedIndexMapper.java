package com.arjun.desktop_search_engine;

import com.arjun.desktop_search_engine.mapreduce.Mapper;
import com.arjun.desktop_search_engine.mapreduce.Pair;
import com.arjun.desktop_search_engine.mapreduce.Record;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class InvertedIndexMapper implements Mapper<String, Record, String, String> {
    @Override
    public List<Pair<String, String>> map(String filename, Record record) {
        List<Pair<String, String>> result = new ArrayList<>();
        if (record.getContent() == null) return result;
        
        String[] words = record.getContent().split("\\W+");
        for (String word : words) {
            if (!word.trim().isEmpty()) {
                result.add(new Pair<>(word.toLowerCase(), filename + ":" + record.getLineNumber()));
            }
        }
        return result;
    }
}
