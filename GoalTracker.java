package com.placement;

/**
 * Manages goals for DSA problems and study hours
 * Tracks targets and calculates progress
 */
public class GoalTracker {
    private int targetProblems;
    private double targetHours;
    
    public GoalTracker() {
        this.targetProblems = 0;
        this.targetHours = 0;
    }
    
    public GoalTracker(int targetProblems, double targetHours) {
        this.targetProblems = targetProblems;
        this.targetHours = targetHours;
    }
    
    // Getters and Setters
    public int getTargetProblems() { return targetProblems; }
    public double getTargetHours() { return targetHours; }
    public void setTargetProblems(int targetProblems) { this.targetProblems = targetProblems; }
    public void setTargetHours(double targetHours) { this.targetHours = targetHours; }
    
    /**
     * Calculates completion percentage for problems
     */
    public double getProblemCompletionPercentage(int solvedProblems) {
        if (targetProblems == 0) return 0;
        return (double) solvedProblems / targetProblems * 100;
    }
    
    /**
     * Calculates completion percentage for study hours
     */
    public double getHoursCompletionPercentage(double studiedHours) {
        if (targetHours == 0) return 0;
        return studiedHours / targetHours * 100;
    }
    
    /**
     * Gets remaining problems to reach target
     */
    public int getRemainingProblems(int solvedProblems) {
        return Math.max(0, targetProblems - solvedProblems);
    }
    
    /**
     * Gets remaining hours to reach target
     */
    public double getRemainingHours(double studiedHours) {
        return Math.max(0, targetHours - studiedHours);
    }
    
    /**
     * Displays goal status with progress
     */
    public void displayGoalStatus(int solvedProblems, double studiedHours) {
        if (targetProblems == 0 && targetHours == 0) {
            System.out.println("No goals set yet. Please set your goals first.");
            return;
        }
        
        System.out.println("\nGoal Status:");
        System.out.println("-------------");
        
        if (targetProblems > 0) {
            System.out.printf("DSA Problems Target: %d%n", targetProblems);
            System.out.printf("Solved: %d (%.1f%% completed)%n", 
                            solvedProblems, getProblemCompletionPercentage(solvedProblems));
            System.out.printf("Remaining: %d%n", getRemainingProblems(solvedProblems));
        }
        
        if (targetHours > 0) {
            System.out.printf("Study Hours Target: %.1f%n", targetHours);
            System.out.printf("Studied: %.1f (%.1f%% completed)%n", 
                            studiedHours, getHoursCompletionPercentage(studiedHours));
            System.out.printf("Remaining: %.1f%n", getRemainingHours(studiedHours));
        }
    }
    
    @Override
    public String toString() {
        return targetProblems + "," + targetHours;
    }
    
    public static GoalTracker fromString(String data) {
        if (data != null && !data.isEmpty()) {
            String[] parts = data.split(",");
            if (parts.length == 2) {
                return new GoalTracker(Integer.parseInt(parts[0]), 
                                     Double.parseDouble(parts[1]));
            }
        }
        return new GoalTracker();
    }
}