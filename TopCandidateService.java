package org.example;

import java.util.*;

public class TopCandidateService {

    public static Candidate getTop(List<Candidate> list) {

        return list.stream()
                .max(Comparator.comparingInt(c -> c.score))
                .orElse(null);
    }
}