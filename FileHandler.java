package com.placement;

//import com.placement.*;
import java.io.*;
import java.nio.file.*;

/**
 * Handles file operations for data persistence
 * Uses FileWriter and BufferedWriter for writing
 * Uses FileReader and BufferedReader for reading
 */
public class FileHandler {
    private static final String DATA_DIR = "data/";
    private static final String PROFILE_FILE = "profile.txt";
    private static final String DSA_FILE = "dsa_progress.txt";
    private static final String STUDY_FILE = "study_history.txt";
    private static final String GOALS_FILE = "goals.txt";
    
    public FileHandler() {
        // Create data directory if it doesn't exist
        try {
            Path dataPath = Paths.get(DATA_DIR);
            if (!Files.exists(dataPath)) {
                Files.createDirectories(dataPath);
            }
        } catch (IOException e) {
            System.out.println("Error creating data directory: " + e.getMessage());
        }
    }
    
    /**
     * Loads all data from files
     */
    public void loadAllData(StudentProfile profile, DSAProgress progress, 
                           DailyStudy study, GoalTracker goals) {
        loadProfile(profile);
        loadDSAProgress(progress);
        loadStudyHistory(study);
        loadGoals(goals);
        System.out.println("Data loaded successfully!");
    }
    
    /**
     * Saves all data to files
     */
    public void saveAllData(StudentProfile profile, DSAProgress progress, 
                           DailyStudy study, GoalTracker goals) {
        saveProfile(profile);
        saveDSAProgress(progress);
        saveStudyHistory(study);
        saveGoals(goals);
        System.out.println("Data saved successfully!");
    }
    
    /**
     * Loads student profile from file
     */
    private void loadProfile(StudentProfile profile) {
        try (BufferedReader reader = new BufferedReader(
                new FileReader(DATA_DIR + PROFILE_FILE))) {
            String line = reader.readLine();
            if (line != null) {
                StudentProfile loaded = StudentProfile.fromString(line);
                profile.setName(loaded.getName());
                profile.setRegisterNumber(loaded.getRegisterNumber());
                profile.setDepartment(loaded.getDepartment());
                profile.setTargetCompany(loaded.getTargetCompany());
            }
        } catch (FileNotFoundException e) {
            // File doesn't exist yet - that's okay
            System.out.println("No existing profile found.");
        } catch (IOException e) {
            System.out.println("Error loading profile: " + e.getMessage());
        }
    }
    
    /**
     * Saves student profile to file
     */
    private void saveProfile(StudentProfile profile) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(DATA_DIR + PROFILE_FILE))) {
            writer.write(profile.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving profile: " + e.getMessage());
        }
    }
    
    /**
     * Loads DSA progress from file
     */
    private void loadDSAProgress(DSAProgress progress) {
        try (BufferedReader reader = new BufferedReader(
                new FileReader(DATA_DIR + DSA_FILE))) {
            String line = reader.readLine();
            if (line != null) {
                DSAProgress loaded = DSAProgress.fromString(line);
                // Update each topic count
                for (String topic : loaded.getTopicProgress().keySet()) {
                    progress.updateProblems(topic, loaded.getProblemsForTopic(topic));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No existing DSA progress found.");
        } catch (IOException e) {
            System.out.println("Error loading DSA progress: " + e.getMessage());
        }
    }
    
    /**
     * Saves DSA progress to file
     */
    private void saveDSAProgress(DSAProgress progress) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(DATA_DIR + DSA_FILE))) {
            writer.write(progress.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving DSA progress: " + e.getMessage());
        }
    }
    
    /**
     * Loads study history from file
     */
    private void loadStudyHistory(DailyStudy study) {
        try (BufferedReader reader = new BufferedReader(
                new FileReader(DATA_DIR + STUDY_FILE))) {
            String line = reader.readLine();
            if (line != null) {
                DailyStudy loaded = DailyStudy.fromString(line);
                for (DailyStudy.StudyEntry entry : loaded.getStudyEntries()) {
                    study.addStudyEntry(entry.getDate(), entry.getHours());
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No existing study history found.");
        } catch (IOException e) {
            System.out.println("Error loading study history: " + e.getMessage());
        }
    }
    
    /**
     * Saves study history to file
     */
    private void saveStudyHistory(DailyStudy study) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(DATA_DIR + STUDY_FILE))) {
            writer.write(study.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving study history: " + e.getMessage());
        }
    }
    
    /**
     * Loads goals from file
     */
    private void loadGoals(GoalTracker goals) {
        try (BufferedReader reader = new BufferedReader(
                new FileReader(DATA_DIR + GOALS_FILE))) {
            String line = reader.readLine();
            if (line != null) {
                GoalTracker loaded = GoalTracker.fromString(line);
                goals.setTargetProblems(loaded.getTargetProblems());
                goals.setTargetHours(loaded.getTargetHours());
            }
        } catch (FileNotFoundException e) {
            System.out.println("No existing goals found.");
        } catch (IOException e) {
            System.out.println("Error loading goals: " + e.getMessage());
        }
    }
    
    /**
     * Saves goals to file
     */
    private void saveGoals(GoalTracker goals) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(DATA_DIR + GOALS_FILE))) {
            writer.write(goals.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving goals: " + e.getMessage());
        }
    }
}