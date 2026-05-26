package com.studentmanagement;

import com.studentmanagement.model.Student;
import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.util.DatabaseConnection;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Student Management System - Main Application
 * Menu-driven console application for managing student records
 * 
 * Features:
 * - Add new students
 * - View all students
 * - View student by ID
 * - Update student information
 * - Delete student records
 * - Search students by name
 * - View total student count
 */
public class StudentManagementApp {
    
    private static StudentDAO studentDAO;
    private static Scanner scanner;
    
    /**
     * Main method - Entry point of application
     */
    public static void main(String[] args) {
        try {
            // Initialize database connection
            System.out.println("================================");
            System.out.println("  Student Management System");
            System.out.println("================================\n");
            
            // Test database connection
            if (!DatabaseConnection.testConnection()) {
                System.err.println("\n✗ Failed to connect to database!");
                System.err.println("Please ensure:");
                System.err.println("1. MySQL server is running");
                System.err.println("2. Database 'student_management_db' exists");
                System.err.println("3. Database credentials are correct in DatabaseConnection.java");
                return;
            }
            
            // Initialize DAO and Scanner
            studentDAO = new StudentDAO();
            scanner = new Scanner(System.in);
            
            // Display main menu
            displayMainMenu();
            
        } catch (SQLException e) {
            System.err.println("✗ Application Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close resources
            if (scanner != null) {
                scanner.close();
            }
            DatabaseConnection.closeConnection();
        }
    }
    
    /**
     * Display main menu and handle user input
     */
    private static void displayMainMenu() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("                  MAIN MENU");
            System.out.println("=".repeat(50));
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Update Student Information");
            System.out.println("6. Delete Student");
            System.out.println("7. View Total Students Count");
            System.out.println("8. Exit");
            System.out.println("=".repeat(50));
            System.out.print("Enter your choice (1-8): ");
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Clear buffer
                
                switch (choice) {
                    case 1:
                        addNewStudent();
                        break;
                    case 2:
                        viewAllStudents();
                        break;
                    case 3:
                        viewStudentById();
                        break;
                    case 4:
                        searchStudentByName();
                        break;
                    case 5:
                        updateStudent();
                        break;
                    case 6:
                        deleteStudent();
                        break;
                    case 7:
                        viewTotalStudents();
                        break;
                    case 8:
                        running = false;
                        System.out.println("\n✓ Thank you for using Student Management System!");
                        System.out.println("Exiting...\n");
                        break;
                    default:
                        System.out.println("\n✗ Invalid choice! Please enter a number between 1 and 8.");
                }
            } catch (Exception e) {
                System.out.println("\n✗ Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear buffer
            }
        }
    }
    
    /**
     * Add a new student to database
     */
    private static void addNewStudent() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("          ADD NEW STUDENT");
        System.out.println("-".repeat(50));
        
        try {
            System.out.print("Enter name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("✗ Name cannot be empty!");
                return;
            }
            
            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();
            if (email.isEmpty()) {
                System.out.println("✗ Email cannot be empty!");
                return;
            }
            
            System.out.print("Enter phone number: ");
            String phone = scanner.nextLine().trim();
            if (phone.isEmpty()) {
                System.out.println("✗ Phone cannot be empty!");
                return;
            }
            
            System.out.print("Enter department (e.g., CSE, ECE, ME): ");
            String department = scanner.nextLine().trim();
            if (department.isEmpty()) {
                System.out.println("✗ Department cannot be empty!");
                return;
            }
            
            System.out.print("Enter CGPA (0.0 - 10.0): ");
            double cgpa = scanner.nextDouble();
            scanner.nextLine(); // Clear buffer
            
            if (cgpa < 0 || cgpa > 10) {
                System.out.println("✗ CGPA must be between 0.0 and 10.0!");
                return;
            }
            
            // Create student object and add to database
            Student student = new Student(name, email, phone, department, cgpa);
            if (studentDAO.addStudent(student)) {
                System.out.println("\n✓ Student added successfully!");
            } else {
                System.out.println("\n✗ Failed to add student!");
            }
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
            scanner.nextLine(); // Clear buffer
        }
    }
    
    /**
     * View all students from database
     */
    private static void viewAllStudents() {
        System.out.println("\n" + "-".repeat(100));
        System.out.println("          ALL STUDENTS");
        System.out.println("-".repeat(100));
        
        try {
            List<Student> students = studentDAO.getAllStudents();
            
            if (students.isEmpty()) {
                System.out.println("No students found in database!");
                return;
            }
            
            // Print table header
            System.out.printf("%-5s %-20s %-25s %-15s %-15s %-8s\n",
                    "ID", "Name", "Email", "Phone", "Department", "CGPA");
            System.out.println("-".repeat(100));
            
            // Print student records
            for (Student student : students) {
                System.out.println(student.toTableFormat());
            }
            
            System.out.println("-".repeat(100));
            System.out.println("Total Records: " + students.size());
            
        } catch (Exception e) {
            System.out.println("✗ Error retrieving students: " + e.getMessage());
        }
    }
    
    /**
     * View a specific student by ID
     */
    private static void viewStudentById() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("          VIEW STUDENT BY ID");
        System.out.println("-".repeat(50));
        
        try {
            System.out.print("Enter student ID: ");
            int studentId = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            
            Student student = studentDAO.getStudentById(studentId);
            
            if (student != null) {
                System.out.println("\n" + "=".repeat(60));
                System.out.println("Student Details:");
                System.out.println("=".repeat(60));
                System.out.println(student.toString());
                System.out.println("=".repeat(60));
            } else {
                System.out.println("\n✗ Student with ID " + studentId + " not found!");
            }
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
            scanner.nextLine(); // Clear buffer
        }
    }
    
    /**
     * Search students by name
     */
    private static void searchStudentByName() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("          SEARCH STUDENT BY NAME");
        System.out.println("-".repeat(50));
        
        try {
            System.out.print("Enter name to search: ");
            String name = scanner.nextLine().trim();
            
            List<Student> students = studentDAO.searchStudentsByName(name);
            
            if (students.isEmpty()) {
                System.out.println("✗ No students found with name containing '" + name + "'");
                return;
            }
            
            System.out.println("\nSearch Results: (" + students.size() + " found)");
            System.out.println("-".repeat(100));
            System.out.printf("%-5s %-20s %-25s %-15s %-15s %-8s\n",
                    "ID", "Name", "Email", "Phone", "Department", "CGPA");
            System.out.println("-".repeat(100));
            
            for (Student student : students) {
                System.out.println(student.toTableFormat());
            }
            System.out.println("-".repeat(100));
            
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }
    
    /**
     * Update a student's information
     */
    private static void updateStudent() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("          UPDATE STUDENT");
        System.out.println("-".repeat(50));
        
        try {
            System.out.print("Enter student ID to update: ");
            int studentId = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            
            // Check if student exists
            if (!studentDAO.studentExists(studentId)) {
                System.out.println("\n✗ Student with ID " + studentId + " not found!");
                return;
            }
            
            // Get existing student data
            Student student = studentDAO.getStudentById(studentId);
            System.out.println("\nCurrent Information:");
            System.out.println(student.toString());
            
            System.out.println("\nEnter new information (press Enter to keep existing value):");
            
            System.out.print("Enter name [" + student.getName() + "]: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                student.setName(name);
            }
            
            System.out.print("Enter email [" + student.getEmail() + "]: ");
            String email = scanner.nextLine().trim();
            if (!email.isEmpty()) {
                student.setEmail(email);
            }
            
            System.out.print("Enter phone [" + student.getPhone() + "]: ");
            String phone = scanner.nextLine().trim();
            if (!phone.isEmpty()) {
                student.setPhone(phone);
            }
            
            System.out.print("Enter department [" + student.getDepartment() + "]: ");
            String department = scanner.nextLine().trim();
            if (!department.isEmpty()) {
                student.setDepartment(department);
            }
            
            System.out.print("Enter CGPA [" + student.getCgpa() + "]: ");
            String cgpaInput = scanner.nextLine().trim();
            if (!cgpaInput.isEmpty()) {
                double cgpa = Double.parseDouble(cgpaInput);
                if (cgpa < 0 || cgpa > 10) {
                    System.out.println("✗ CGPA must be between 0.0 and 10.0!");
                    return;
                }
                student.setCgpa(cgpa);
            }
            
            if (studentDAO.updateStudent(student)) {
                System.out.println("\n✓ Student updated successfully!");
            } else {
                System.out.println("\n✗ Failed to update student!");
            }
        } catch (NumberFormatException e) {
            System.out.println("\n✗ Invalid input format!");
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
            scanner.nextLine(); // Clear buffer
        }
    }
    
    /**
     * Delete a student record
     */
    private static void deleteStudent() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("          DELETE STUDENT");
        System.out.println("-".repeat(50));
        
        try {
            System.out.print("Enter student ID to delete: ");
            int studentId = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            
            // Check if student exists
            if (!studentDAO.studentExists(studentId)) {
                System.out.println("\n✗ Student with ID " + studentId + " not found!");
                return;
            }
            
            // Display student details
            Student student = studentDAO.getStudentById(studentId);
            System.out.println("\nStudent to be deleted:");
            System.out.println(student.toString());
            
            System.out.print("\nAre you sure you want to delete this student? (yes/no): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();
            
            if (confirmation.equals("yes") || confirmation.equals("y")) {
                if (studentDAO.deleteStudent(studentId)) {
                    System.out.println("\n✓ Student deleted successfully!");
                } else {
                    System.out.println("\n✗ Failed to delete student!");
                }
            } else {
                System.out.println("Delete operation cancelled.");
            }
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
            scanner.nextLine(); // Clear buffer
        }
    }
    
    /**
     * View total number of students in database
     */
    private static void viewTotalStudents() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("          TOTAL STUDENTS COUNT");
        System.out.println("-".repeat(50));
        
        try {
            int totalStudents = studentDAO.getTotalStudents();
            System.out.println("\nTotal number of students in database: " + totalStudents);
        } catch (Exception e) {
            System.out.println("✗ Error retrieving total count: " + e.getMessage());
        }
    }
}
