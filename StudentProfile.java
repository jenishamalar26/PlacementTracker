package com.placement;

/**
 * Represents a student's profile with personal and academic information
 * Encapsulates student data with getters and setters
 */
public class StudentProfile {
    private String name;
    private String registerNumber;
    private String department;
    private String targetCompany;
    
    // Default constructor
    public StudentProfile() {
        this.name = "";
        this.registerNumber = "";
        this.department = "";
        this.targetCompany = "";
    }
    
    // Parameterized constructor
    public StudentProfile(String name, String registerNumber, String department, String targetCompany) {
        this.name = name;
        this.registerNumber = registerNumber;
        this.department = department;
        this.targetCompany = targetCompany;
    }
    
    // Getter methods
    public String getName() { return name; }
    public String getRegisterNumber() { return registerNumber; }
    public String getDepartment() { return department; }
    public String getTargetCompany() { return targetCompany; }
    
    // Setter methods
    public void setName(String name) { this.name = name; }
    public void setRegisterNumber(String registerNumber) { this.registerNumber = registerNumber; }
    public void setDepartment(String department) { this.department = department; }
    public void setTargetCompany(String targetCompany) { this.targetCompany = targetCompany; }
    
    /**
     * Displays the student profile details
     */
    public void displayProfile() {
        if (name.isEmpty()) {
            System.out.println("No profile created yet. Please create a profile first.");
            return;
        }
        
        System.out.println("Name: " + name);
        System.out.println("Register Number: " + registerNumber);
        System.out.println("Department: " + department);
        System.out.println("Target Company: " + targetCompany);
    }
    
    @Override
    public String toString() {
        return name + "," + registerNumber + "," + department + "," + targetCompany;
    }
    
    /**
     * Loads profile from a formatted string
     */
    public static StudentProfile fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 4) {
            return new StudentProfile(parts[0], parts[1], parts[2], parts[3]);
        }
        return new StudentProfile();
    }
}
