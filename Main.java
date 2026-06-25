package com.placement;

//import com.placement.model.*;
//import com.placement.service.*;
//import com.placement.util.InputValidator;
import java.util.*;

/**
 * Main application class for Placement Preparation Tracker
 * This class handles the menu-driven console interface
 */
public class Main {
    private static StudentProfile studentProfile;
    private static DSAProgress dsaProgress;
    private static DailyStudy dailyStudy;
    private static GoalTracker goalTracker;
    private static Scanner scanner;
    private static FileHandler fileHandler;
    
    public static void main(String[] args) {
        initializeApplication();
        showMainMenu();
    }
    
    /**
     * Initializes all components and loads existing data
     */
    private static void initializeApplication() {
        scanner = new Scanner(System.in);
        fileHandler = new FileHandler();
        studentProfile = new StudentProfile();
        dsaProgress = new DSAProgress();
        dailyStudy = new DailyStudy();
        goalTracker = new GoalTracker();
        
        // Load existing data from files
        fileHandler.loadAllData(studentProfile, dsaProgress, dailyStudy, goalTracker);
        System.out.println("===== Welcome to Placement Preparation Tracker =====\n");
    }
    
    /**
     * Displays the main menu and handles user choices
     */
    private static void showMainMenu() {
        int choice;
        do {
            System.out.println("\n===== Placement Preparation Tracker =====");
            System.out.println("1. Create Student Profile");
            System.out.println("2. View Profile");
            System.out.println("3. Add DSA Progress");
            System.out.println("4. View DSA Progress");
            System.out.println("5. Add Daily Study Hours");
            System.out.println("6. View Study History");
            System.out.println("7. Set Goals");
            System.out.println("8. View Goal Status");
            System.out.println("9. Generate Progress Report");
            System.out.println("10. Save Data");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");
            
            choice = InputValidator.getValidInt(scanner, "Enter your choice: ");
            
            switch (choice) {
                case 1:
                    createStudentProfile();
                    break;
                case 2:
                    viewProfile();
                    break;
                case 3:
                    addDSAProgress();
                    break;
                case 4:
                    viewDSAProgress();
                    break;
                case 5:
                    addDailyStudyHours();
                    break;
                case 6:
                    viewStudyHistory();
                    break;
                case 7:
                    setGoals();
                    break;
                case 8:
                    viewGoalStatus();
                    break;
                case 9:
                    generateProgressReport();
                    break;
                case 10:
                    saveData();
                    break;
                case 11:
                    System.out.println("Exiting application. Good luck with your preparation!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 11);
        
        scanner.close();
    }
    
    /**
     * Creates or updates student profile
     */
    private static void createStudentProfile() {
        System.out.println("\n===== Create/Update Student Profile =====");
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Register Number: ");
        String regNo = scanner.nextLine();
        
        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();
        
        System.out.print("Enter Target Company: ");
        String targetCompany = scanner.nextLine();
        
        studentProfile.setName(name);
        studentProfile.setRegisterNumber(regNo);
        studentProfile.setDepartment(dept);
        studentProfile.setTargetCompany(targetCompany);
        
        System.out.println("Student profile created/updated successfully!");
    }
    
    /**
     * Displays the student profile
     */
    private static void viewProfile() {
        System.out.println("\n===== Student Profile =====");
        studentProfile.displayProfile();
    }
    
    /**
     * Adds DSA progress for a topic
     */
    private static void addDSAProgress() {
        System.out.println("\n===== Add DSA Progress =====");
        System.out.println("Available topics:");
        String[] topics = {"Arrays", "Strings", "Linked List", "Stack", 
                          "Queue", "Trees", "Graphs", "Dynamic Programming"};
        
        for (int i = 0; i < topics.length; i++) {
            System.out.println((i + 1) + ". " + topics[i]);
        }
        
        System.out.print("Select topic (1-8): ");
        int topicChoice = InputValidator.getValidInt(scanner, "Select topic (1-8): ");
        
        if (topicChoice < 1 || topicChoice > 8) {
            System.out.println("Invalid topic selection!");
            return;
        }
        
        String topic = topics[topicChoice - 1];
        System.out.print("Enter number of problems solved for " + topic + ": ");
        int count = InputValidator.getValidInt(scanner, "Enter count: ");
        
        dsaProgress.addProblems(topic, count);
        System.out.println("Progress updated for " + topic + "!");
    }
    
    /**
     * Displays DSA progress
     */
    private static void viewDSAProgress() {
        System.out.println("\n===== DSA Progress =====");
        dsaProgress.displayProgress();
    }
    
    /**
     * Records daily study hours
     */
    private static void addDailyStudyHours() {
        System.out.println("\n===== Add Daily Study Hours =====");
        System.out.print("Enter hours studied today: ");
        double hours = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        dailyStudy.addStudyEntry(hours);
        System.out.println("Study entry recorded successfully!");
    }
    
    /**
     * Displays study history
     */
    private static void viewStudyHistory() {
        System.out.println("\n===== Study History =====");
        dailyStudy.displayHistory();
    }
    
    /**
     * Sets goals for DSA problems and study hours
     */
    private static void setGoals() {
        System.out.println("\n===== Set Goals =====");
        System.out.print("Enter target number of DSA problems to solve: ");
        int targetProblems = InputValidator.getValidInt(scanner, "Enter target problems: ");
        
        System.out.print("Enter target study hours: ");
        double targetHours = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        goalTracker.setTargetProblems(targetProblems);
        goalTracker.setTargetHours(targetHours);
        System.out.println("Goals set successfully!");
    }
    
    /**
     * Displays goal status with progress comparison
     */
    private static void viewGoalStatus() {
        System.out.println("\n===== Goal Status =====");
        goalTracker.displayGoalStatus(dsaProgress.getTotalProblems(), 
                                    dailyStudy.getTotalHours());
    }
    
    /**
     * Generates and displays progress report
     */
    private static void generateProgressReport() {
        System.out.println("\n===== Progress Report =====");
        ProgressReport report = new ProgressReport();
        report.generateReport(studentProfile, dsaProgress, dailyStudy, goalTracker);
    }
    
    /**
     * Saves all data to files
     */
    private static void saveData() {
        System.out.println("\n===== Saving Data =====");
        fileHandler.saveAllData(studentProfile, dsaProgress, dailyStudy, goalTracker);
    }
}