package com.placement;

import java.util.*;

/**
 * Tracks DSA progress across different topics
 * Uses HashMap for efficient topic-wise storage
 */
public class DSAProgress {
    private Map<String, Integer> topicProgress;
    
    public DSAProgress() {
        topicProgress = new HashMap<>();
        // Initialize with default topics
        String[] topics = {"Arrays", "Strings", "Linked List", "Stack", 
                          "Queue", "Trees", "Graphs", "Dynamic Programming"};
        for (String topic : topics) {
            topicProgress.put(topic, 0);
        }
    }
    
    /**
     * Adds solved problems count for a topic
     */
    public void addProblems(String topic, int count) {
        if (topicProgress.containsKey(topic)) {
            int current = topicProgress.get(topic);
            topicProgress.put(topic, current + count);
        } else {
            topicProgress.put(topic, count);
        }
    }
    
    /**
     * Updates problem count for a topic (sets to specific value)
     */
    public void updateProblems(String topic, int count) {
        if (topicProgress.containsKey(topic)) {
            topicProgress.put(topic, count);
        }
    }
    
    /**
     * Gets problem count for a specific topic
     */
    public int getProblemsForTopic(String topic) {
        return topicProgress.getOrDefault(topic, 0);
    }
    
    /**
     * Gets total problems solved across all topics
     */
    public int getTotalProblems() {
        int total = 0;
        for (int count : topicProgress.values()) {
            total += count;
        }
        return total;
    }
    
    /**
     * Gets the most practiced topic
     */
    public String getMostPracticedTopic() {
        String maxTopic = "";
        int maxCount = -1;
        for (Map.Entry<String, Integer> entry : topicProgress.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxTopic = entry.getKey();
            }
        }
        return maxTopic;
    }
    
    /**
     * Displays topic-wise progress
     */
    public void displayProgress() {
        System.out.println("\nTopic-wise Progress:");
        System.out.println("-------------------");
        for (Map.Entry<String, Integer> entry : topicProgress.entrySet()) {
            System.out.printf("%-20s: %d problems%n", entry.getKey(), entry.getValue());
        }
        System.out.println("-------------------");
        System.out.println("Total Problems Solved: " + getTotalProblems());
    }
    
    /**
     * Converts progress to string for file storage
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : topicProgress.entrySet()) {
            sb.append(entry.getKey()).append(":").append(entry.getValue()).append(";");
        }
        return sb.toString();
    }
    
    /**
     * Loads progress from string
     */
    public static DSAProgress fromString(String data) {
        DSAProgress progress = new DSAProgress();
        if (data != null && !data.isEmpty()) {
            String[] entries = data.split(";");
            for (String entry : entries) {
                String[] parts = entry.split(":");
                if (parts.length == 2) {
                    progress.updateProblems(parts[0], Integer.parseInt(parts[1]));
                }
            }
        }
        return progress;
    }
    
    public Map<String, Integer> getTopicProgress() {
        return topicProgress;
    }
}