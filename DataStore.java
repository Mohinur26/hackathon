package org.example;

import java.util.*;

public class DataStore {

    public static List<Candidate> candidates = new ArrayList<>();
    public static Map<String, Integer> subjectCount = new HashMap<>();

    public static void add(Candidate c) {
        candidates.add(c);
        subjectCount.put(c.subject,
                subjectCount.getOrDefault(c.subject, 0) + 1);
    }

    public static List<Candidate> getSorted() {
        return candidates.stream()
                .sorted((a, b) -> b.score - a.score)
                .toList();
    }
}