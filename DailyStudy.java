package com.placement;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Tracks daily study hours with date stamps
 * Uses ArrayList to maintain chronological order
 */
public class DailyStudy {
    private List<StudyEntry> studyEntries;
    
    public DailyStudy() {
        studyEntries = new ArrayList<>();
    }
    
    /**
     * Adds a study entry for today
     */
    public void addStudyEntry(double hours) {
        StudyEntry entry = new StudyEntry(LocalDate.now(), hours);
        studyEntries.add(entry);
    }
    
    /**
     * Adds a study entry for a specific date
     */
    public void addStudyEntry(LocalDate date, double hours) {
        StudyEntry entry = new StudyEntry(date, hours);
        studyEntries.add(entry);
    }
    
    /**
     * Gets total study hours
     */
    public double getTotalHours() {
        double total = 0;
        for (StudyEntry entry : studyEntries) {
            total += entry.getHours();
        }
        return total;
    }
    
    /**
     * Gets study entries for the last n days
     */
    public List<StudyEntry> getRecentEntries(int days) {
        List<StudyEntry> recent = new ArrayList<>();
        LocalDate cutoff = LocalDate.now().minusDays(days);
        for (StudyEntry entry : studyEntries) {
            if (entry.getDate().isAfter(cutoff) || entry.getDate().equals(cutoff)) {
                recent.add(entry);
            }
        }
        return recent;
    }
    
    /**
     * Displays study history
     */
    public void displayHistory() {
        if (studyEntries.isEmpty()) {
            System.out.println("No study entries recorded yet.");
            return;
        }
        
        System.out.println("\nStudy History:");
        System.out.println("--------------");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (StudyEntry entry : studyEntries) {
            System.out.printf("%s  -  %.1f hours%n", 
                            entry.getDate().format(formatter), entry.getHours());
        }
        System.out.println("--------------");
        System.out.printf("Total Study Hours: %.1f hours%n", getTotalHours());
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (StudyEntry entry : studyEntries) {
            sb.append(entry.getDate().format(formatter))
              .append(",").append(entry.getHours()).append(";");
        }
        return sb.toString();
    }
    
    public static DailyStudy fromString(String data) {
        DailyStudy study = new DailyStudy();
        if (data != null && !data.isEmpty()) {
            String[] entries = data.split(";");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            for (String entry : entries) {
                String[] parts = entry.split(",");
                if (parts.length == 2) {
                    LocalDate date = LocalDate.parse(parts[0], formatter);
                    double hours = Double.parseDouble(parts[1]);
                    study.addStudyEntry(date, hours);
                }
            }
        }
        return study;
    }
    
    public List<StudyEntry> getStudyEntries() {
        return studyEntries;
    }
    
    /**
     * Inner class representing a single study entry
     */
    public static class StudyEntry {
        private LocalDate date;
        private double hours;
        
        public StudyEntry(LocalDate date, double hours) {
            this.date = date;
            this.hours = hours;
        }
        
        public LocalDate getDate() { return date; }
        public double getHours() { return hours; }
        public void setHours(double hours) { this.hours = hours; }
    }
}