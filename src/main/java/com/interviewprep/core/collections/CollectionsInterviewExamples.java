package com.interviewprep.core.collections;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class CollectionsInterviewExamples {
    public static void main(String[] args) {
        listComparison();
        setExamples();
        mapExamples();
        failFastVsFailSafe();
    }

    static void listComparison() {
        List<String> arrayList = new ArrayList<>();
        List<String> linkedList = new LinkedList<>();
        arrayList.add("A");
        linkedList.add("A");
        System.out.println("ArrayList get(0): " + arrayList.get(0));
        System.out.println("LinkedList get(0): " + linkedList.get(0));
    }

    static void setExamples() {
        Set<String> hashSet = new HashSet<>(List.of("b", "a", "c"));
        Set<String> linkedHashSet = new LinkedHashSet<>(List.of("b", "a", "c"));
        Set<String> treeSet = new TreeSet<>(List.of("b", "a", "c"));
        System.out.println("HashSet: " + hashSet);
        System.out.println("LinkedHashSet: " + linkedHashSet);
        System.out.println("TreeSet: " + treeSet);
    }

    static void mapExamples() {
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("user-1", 1);
        hashMap.put("user-2", 2);
        System.out.println("HashMap lookup: " + hashMap.get("user-1"));

        ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put("active-users", 120);
        System.out.println("ConcurrentHashMap: " + concurrentHashMap);
    }

    static void failFastVsFailSafe() {
        List<Integer> failFast = new ArrayList<>(List.of(1, 2, 3));
        try {
            for (Integer i : failFast) {
                if (i == 2) failFast.add(4); // Triggers ConcurrentModificationException
            }
        } catch (ConcurrentModificationException ex) {
            System.out.println("Fail-fast iterator detected concurrent modification.");
        }

        CopyOnWriteArrayList<Integer> failSafe = new CopyOnWriteArrayList<>(List.of(1, 2, 3));
        for (Integer i : failSafe) {
            if (i == 2) failSafe.add(4); // Safe due to snapshot semantics
        }
        System.out.println("Fail-safe list: " + failSafe);
    }
}
