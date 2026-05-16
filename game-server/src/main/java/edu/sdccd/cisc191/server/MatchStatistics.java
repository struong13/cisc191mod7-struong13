package edu.sdccd.cisc191.server;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class MatchStatistics {

    private final AtomicInteger totalJoins = new AtomicInteger(0);
    private final AtomicInteger rankedJoins = new AtomicInteger(0);
    private final AtomicInteger casualJoins = new AtomicInteger(0);
    private final AtomicInteger completedMatchCount = new AtomicInteger(0);

    private final ConcurrentHashMap<String, AtomicInteger> difficultyCounts =
            new ConcurrentHashMap<>();

    public void recordJoin(String difficulty, boolean ranked) {

        totalJoins.incrementAndGet();

        if (ranked) {
            rankedJoins.incrementAndGet();
        } else {
            casualJoins.incrementAndGet();
        }

        String effectiveDifficulty =
                (difficulty == null || difficulty.isBlank())
                        ? "Normal"
                        : difficulty.trim();

        difficultyCounts
                .computeIfAbsent(effectiveDifficulty, d -> new AtomicInteger(0))
                .incrementAndGet();
    }

    public void recordCompletion() {
        completedMatchCount.incrementAndGet();
    }

    public int getTotalJoins() {
        return totalJoins.get();
    }

    // compatibility with existing tests
    public int getJoinedMatchCount() {
        return totalJoins.get();
    }

    public int getCompletedMatchCount() {
        return completedMatchCount.get();
    }

    public int getRankedJoins() {
        return rankedJoins.get();
    }

    public int getCasualJoins() {
        return casualJoins.get();
    }

    public int getJoinCountForDifficulty(String difficulty) {

        String effectiveDifficulty =
                (difficulty == null || difficulty.isBlank())
                        ? "Normal"
                        : difficulty.trim();

        AtomicInteger count = difficultyCounts.get(effectiveDifficulty);

        return count == null ? 0 : count.get();
    }

    public String buildStatusLine() {
        return "Server stats: "
                + totalJoins.get()
                + " joined, "
                + completedMatchCount.get()
                + " completed";
    }
}