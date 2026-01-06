package com.example.lrucache;

import java.util.*;

public class LRUCache {

    int capacity;
    Map<Integer, Node> map;
    Node head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insert(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;

        Node node = map.get(key);
        remove(node);
        insert(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            remove(map.get(key));
        }

        if (map.size() == capacity) {
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }

        Node node = new Node(key, value);
        insert(node);
        map.put(key, node);
    }

    public List<Map<String, Integer>> getCacheData() {
        List<Map<String, Integer>> list = new ArrayList<>();
        Node curr = head.next;

        while (curr != tail) {
            Map<String, Integer> m = new HashMap<>();
            m.put("key", curr.key);
            m.put("value", curr.value);
            list.add(m);
            curr = curr.next;
        }
        return list;
    }

    public int size() {
        return map.size();
    }
}
