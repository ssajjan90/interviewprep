package com.interviewprep.core.jvm;

import java.util.ArrayList;
import java.util.List;

public class GarbageCollectionExample {
    public static void main(String[] args) {
        List<byte[]> chunks = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            chunks.add(new byte[1024 * 256]); // Allocate 256KB repeatedly
        }
        System.out.println("Allocated temporary chunks: " + chunks.size());

        chunks = null; // Now eligible for GC
        System.gc(); // GC request (not guaranteed immediately)
        System.out.println("Requested GC after releasing references.");
    }
}
