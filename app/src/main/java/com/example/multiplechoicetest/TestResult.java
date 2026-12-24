package com.example.multiplechoicetest;

public class TestResult {

    private final String name;
    private final long testTime;   // when the test started, in milliseconds
    private final int score;
    private final int total;
    private final long duration;   // time taken, in milliseconds

    public TestResult(String name, long testTime, int score, int total, long duration) {
        this.name = name;
        this.testTime = testTime;
        this.score = score;
        this.total = total;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public long getTestTime() {
        return testTime;
    }

    public int getScore() {
        return score;
    }

    public int getTotal() {
        return total;
    }

    public long getDuration() {
        return duration;
    }
}