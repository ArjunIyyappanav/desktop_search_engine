package com.arjun.desktop_search_engine;

import com.arjun.desktop_search_engine.mapreduce.Job;
import com.arjun.desktop_search_engine.mapreduce.JobContext;
import com.arjun.desktop_search_engine.mapreduce.InputSplit;
import com.arjun.desktop_search_engine.mapreduce.Pair;
import com.arjun.desktop_search_engine.mapreduce.Record;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Stream;
import java.nio.file.Path;

@Service
public class SearchEngineService {
    private final InvertedIndexMapper mapper;
    private final InvertedIndexReducer reducer;
    private final Map<String, List<String>> invertedIndex = new HashMap<>();

    public SearchEngineService(InvertedIndexMapper mapper, InvertedIndexReducer reducer) {
        this.mapper = mapper;
        this.reducer = reducer;
    }

    public void buildIndex(String directoryPath) {
        try {
            List<InputSplit<String, Record>> splits = new ArrayList<>();
            List<Pair<String, Record>> allRecords = new ArrayList<>();

            try (Stream<Path> paths = Files.walk(Paths.get(directoryPath))) {
                paths.filter(Files::isRegularFile)
                     .filter(path -> path.toString().endsWith(".txt") || path.toString().endsWith(".java"))
                     .forEach(path -> {
                         try {
                             List<String> lines = Files.readAllLines(path);
                             for (int i = 0; i < lines.size(); i++) {
                                 Record record = new Record(path.toString(), i + 1, lines.get(i));
                                 allRecords.add(new Pair<>(path.toString(), record));
                             }
                         } catch (Exception e) {
                             // skip files that can't be read
                         }
                     });
            }

            int chunkSize = 1000;
            for (int i = 0; i < allRecords.size(); i += chunkSize) {
                int end = Math.min(i + chunkSize, allRecords.size());
                splits.add(new InputSplit<>(allRecords.subList(i, end)));
            }

            JobContext<String, Record, String, String, String, List<String>> context = 
                    new JobContext<>(mapper, reducer, splits, 4);
            Job<String, Record, String, String, String, List<String>> job = new Job<>(context);
            
            List<Pair<String, List<String>>> results = job.run();
            
            invertedIndex.clear();
            for (Pair<String, List<String>> pair : results) {
                invertedIndex.put(pair.getKey(), pair.getValue());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> search(String query) {
        return invertedIndex.getOrDefault(query.toLowerCase(), Collections.emptyList());
    }
}
