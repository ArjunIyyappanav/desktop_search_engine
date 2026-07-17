package com.arjun.desktop_search_engine;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SearchController {
    
    private final SearchEngineService searchEngineService;

    public SearchController(SearchEngineService searchEngineService) {
        this.searchEngineService = searchEngineService;
    }

    @PostMapping("/index")
    public String buildIndex(@RequestBody Map<String, String> request) {
        String directoryPath = request.get("path");
        if (directoryPath == null || directoryPath.trim().isEmpty()) {
            return "Path is required";
        }
        searchEngineService.buildIndex(directoryPath);
        return "Index built successfully for path: " + directoryPath;
    }

    @GetMapping("/search")
    public List<String> search(@RequestParam String q) {
        return searchEngineService.search(q);
    }
}
