package com.placement;

//import com.placement.*;
import java.time.format.DateTimeFormatter;

/**
 * Generates comprehensive progress reports
 * Combines data from all components
 */
public class ProgressReport {
    
    /**
     * Generates and displays a complete progress report
     */
    public void generateReport(StudentProfile profile, DSAProgress progress, 
                             DailyStudy study, GoalTracker goals) {
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           PROGRESS REPORT");
        System.out.println("=".repeat(60));
        
        // Student Information
        System.out.println("\nSTUDENT INFORMATION");
        System.out.println("-".repeat(40));
        profile.displayProfile();
        
        // DSA Progress Summary
        System.out.println("\nDSA PROGRESS SUMMARY");
        System.out.println("-".repeat(40));
        System.out.println("Total Problems Solved: " + progress.getTotalProblems());
        String mostPracticed = progress.getMostPracticedTopic();
        if (!mostPracticed.isEmpty()) {
            System.out.println("Most Practiced Topic: " + mostPracticed + 
                             " (" + progress.getProblemsForTopic(mostPracticed) + " problems)");
        }
        
        // Topic-wise breakdown
        System.out.println("\nTopic-wise Breakdown:");
        for (String topic : progress.getTopicProgress().keySet()) {
            int count = progress.getProblemsForTopic(topic);
            if (count > 0) {
                System.out.printf("  %-20s: %d problems%n", topic, count);
            }
        }
        
        // Study Summary
        System.out.println("\nSTUDY SUMMARY");
        System.out.println("-".repeat(40));
        System.out.printf("Total Study Hours: %.1f hours%n", study.getTotalHours());
        System.out.println("Study Entries: " + study.getStudyEntries().size());
        
        // Recent Study Activity
        System.out.println("\nRecent Study Activity (Last 7 days):");
        for (DailyStudy.StudyEntry entry : study.getRecentEntries(7)) {
            System.out.printf("  %s: %.1f hours%n", 
                            entry.getDate().format(DateTimeFormatter.ofPattern("MMM dd")), 
                            entry.getHours());
        }
        
        // Goal Progress
        System.out.println("\nGOAL PROGRESS");
        System.out.println("-".repeat(40));
        if (goals.getTargetProblems() > 0 || goals.getTargetHours() > 0) {
            int solved = progress.getTotalProblems();
            double hours = study.getTotalHours();
            
            if (goals.getTargetProblems() > 0) {
                double pct = goals.getProblemCompletionPercentage(solved);
                System.out.printf("DSA Problems: %d/%d (%.1f%%)%n", 
                                solved, goals.getTargetProblems(), pct);
                System.out.printf("Remaining: %d problems%n", 
                                goals.getRemainingProblems(solved));
            }
            
            if (goals.getTargetHours() > 0) {
                double pct = goals.getHoursCompletionPercentage(hours);
                System.out.printf("Study Hours: %.1f/%.1f (%.1f%%)%n", 
                                hours, goals.getTargetHours(), pct);
                System.out.printf("Remaining: %.1f hours%n", 
                                goals.getRemainingHours(hours));
            }
            
            // Overall completion
            double avgCompletion = 0;
            int count = 0;
            if (goals.getTargetProblems() > 0) {
                avgCompletion += goals.getProblemCompletionPercentage(solved);
                count++;
            }
            if (goals.getTargetHours() > 0) {
                avgCompletion += goals.getHoursCompletionPercentage(hours);
                count++;
            }
            if (count > 0) {
                System.out.printf("\nOverall Goal Completion: %.1f%%%n", 
                                avgCompletion / count);
            }
        } else {
            System.out.println("No goals set. Set goals to track progress.");
        }
        
        // Recommendations
        System.out.println("\nRECOMMENDATIONS");
        System.out.println("-".repeat(40));
        generateRecommendations(profile, progress, study, goals);
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Report Generated: " + 
                         java.time.LocalDateTime.now().format(
                             DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("=".repeat(60) + "\n");
    }
    
    /**
     * Generates personalized recommendations based on progress
     */
    private void generateRecommendations(StudentProfile profile, DSAProgress progress, 
                                       DailyStudy study, GoalTracker goals) {
        int totalProblems = progress.getTotalProblems();
        double totalHours = study.getTotalHours();
        
        // DSA recommendations
        if (totalProblems < 100) {
            System.out.println("• Focus on solving more DSA problems. Aim for at least 100 problems.");
        } else if (totalProblems < 300) {
            System.out.println("• Good progress! Continue practicing diverse problem types.");
        } else {
            System.out.println("• Excellent DSA practice! Focus on problem-solving speed.");
        }
        
        // Study hour recommendations
        if (totalHours < 50) {
            System.out.println("• Increase daily study hours. Aim for 2-3 hours of focused study.");
        } else if (totalHours < 150) {
            System.out.println("• Consistent study pattern. Maintain regular study schedule.");
        } else {
            System.out.println("• Great dedication! Focus on quality over quantity now.");
        }
        
        // Identify weak topics
        String[] topics = {"Graphs", "Dynamic Programming", "Trees"};
        boolean hasWeakness = false;
        for (String topic : topics) {
            if (progress.getProblemsForTopic(topic) < 10) {
                System.out.println("• Spend more time on " + topic + " - they're crucial for interviews.");
                hasWeakness = true;
            }
        }
        
        if (!hasWeakness) {
            System.out.println("• Balanced across all topics. Good job!");
        }
        
        // Company-specific advice
        String company = profile.getTargetCompany();
        if (company != null && !company.isEmpty()) {
            System.out.println("• Research " + company + "'s interview process and practice company-specific questions.");
        }
    }
}