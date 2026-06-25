Placement Preparation Tracker

A console-based Java application for college students to track DSA progress, study hours, and placement preparation goals.

Features
Student Profile - Create and view profile
DSA Progress - Track 8 topics (Arrays, Strings, Linked List, Stack, Queue, Trees, Graphs, DP)
Study Hours - Log daily study time with history
Goals - Set targets and track progress
Reports - Generate progress reports with recommendations
File Storage - Auto-save/load data from files

Tech Stack
Core Java | OOP | Collections | File I/O | Exception Handling

Project Structure
src/com/placement/
├── Main.java # Entry point
├── StudentProfile.java # Profile model
├── DSAProgress.java # DSA tracking
├── DailyStudy.java # Study hours
├── GoalTracker.java # Goals
├── FileHandler.java # File operations
├── ProgressReport.java # Reports
└── InputValidator.java # Input validation
cmd
Compile
javac -d . src\com\placement\*.java
Run
java com.placement.Main

