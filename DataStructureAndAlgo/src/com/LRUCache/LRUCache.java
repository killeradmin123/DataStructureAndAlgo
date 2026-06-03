package com.LRUCache;

import java.util.HashMap;

public class LRUCache {
    class Node{
        int key;
        int value;
        Node prev;
        Node next;
        Node(int key,int value){
            this.key=key;
            this.value=value;
        }
    }

    private final int capacity;
    private final HashMap<Integer,Node> map;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity){
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(0,0);
        tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key){
        if(!map.containsKey(key)){
            return -1;
        }
        Node node= map.get(key);

        remove(node);
        insertToHead(node);
        
        return node.value;
    }

    public void put(int key, int value){
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.value = value;
            remove(node);
            insertToHead(node);
        } else {
            if(map.size() == capacity){
                Node lru = tail.prev;

                remove(lru);
                map.remove(lru.key);
            }
            Node node=new Node(key, value);
            insertToHead(node);
            map.put(key,node);
        }
    }
    //head and tail node is a dummy node
    //head <-> A <-> B <-> C <-> tail
    //A = most recently used
    //C = least recently used
    private void insertToHead(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev=node;
        head.next = node;
    }
    // Utility method to print cache order
    public void printCache() {
        Node curr = head.next;

        System.out.print("Cache: ");
        while(curr != tail) {
            System.out.print("(" + curr.key + "," + curr.value + ") ");
            curr = curr.next;
        }
        System.out.println();
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(3);
        cache.put(1,10);
        cache.printCache();

        cache.put(2,20);
        cache.printCache();

        cache.put(3,30);
        cache.printCache();

        System.out.println("Get 1: " + cache.get(1));
        cache.printCache();

        cache.put(4,40); // should remove least recently used (key 2)
        cache.printCache();

        System.out.println("Get 2: " + cache.get(2)); // should return -1
        cache.printCache();

        cache.put(5,50); // should remove LRU
        cache.printCache();
    }
}
