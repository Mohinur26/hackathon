package org.example;

public class RelationDetector {

    public static String check(Candidate c, String directorName) {

        String candidateName = c.name.toLowerCase();
        String director = directorName.toLowerCase();

        String candidateLast = getLastName(candidateName);
        String directorLast = getLastName(director);

        if (candidateName.equals(director)) {
            return "🚨 HIGH RISK: Same name as director";
        }

        if (candidateLast.equals(directorLast)) {
            return "⚠ Possible relation (same surname)";
        }

        String motivation = c.motivation.toLowerCase();

        if (motivation.contains("relative") ||
                motivation.contains("family") ||
                motivation.contains("uncle") ||
                motivation.contains("father") ||
                motivation.contains("mother")) {

            return "🚨 Mention of family relation detected";
        }

        if (c.score > 90 && c.experience < 1) {
            return "⚠ Suspicious: high score but low experience";
        }

        return "✔ No corruption risk detected";
    }

    private static String getLastName(String name) {
        String[] parts = name.trim().split(" ");
        return parts.length > 1 ? parts[parts.length - 1] : name;
    }
}