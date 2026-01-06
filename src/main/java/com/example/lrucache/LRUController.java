package com.example.lrucache;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/cache")
public class LRUController {

    private LRUCache cache;
    private int hits = 0;
    private int misses = 0;
    private int capacity = 0;

    @PostMapping("/init")
    public void init(@RequestParam int capacity) {
        this.capacity = capacity;
        this.cache = new LRUCache(capacity);
        hits = 0;
        misses = 0;
    }

    @PostMapping("/put")
    public void put(@RequestParam int key, @RequestParam int value) {
        cache.put(key, value);
    }

    @GetMapping("/get")
    public int get(@RequestParam int key) {
        int val = cache.get(key);
        if (val == -1) {
            misses++;
        } else {
            hits++;
        }
        return val;
    }

    @GetMapping("/stats")
    public Map<String, Integer> stats() {
        Map<String, Integer> s = new HashMap<>();
        s.put("hits", hits);
        s.put("misses", misses);
        s.put("size", cache.size());
        s.put("capacity", capacity);
        return s;
    }

    @GetMapping("/data")
    public List<Map<String, Integer>> data() {
        return cache.getCacheData();
    }
}
