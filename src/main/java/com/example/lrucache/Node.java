package com.example.lrucache;

class Node {
    int key, value;
    Node next, prev;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
        next = prev = null;
    }
}
