package com.studentmanagement.dao;

import com.studentmanagement.model.Student;
import java.util.*;

/**
 * Student Data Access Object (DAO) - Demo/In-Memory Version
 * Uses in-memory storage for demonstration without MySQL
 * Implements same interface as JDBC version for easy switching
 */
public class StudentDAO {
    
    private static List<Student> students = new ArrayList<>();
    private static int nextId = 1;
    
    /**
     * Constructor - Initialize with sample data
     */
    public StudentDAO() {
        // Initialize with sample data if empty
        if (students.isEmpty()) {
            initializeSampleData();
        }
    }
    
    /**
     * Initialize with sample student data
     */
    private void initializeSampleData() {
        students.add(new Student(nextId++, "Rajesh Kumar", "rajesh@email.com", "9876543210", "Computer Science", 8.50));
        students.add(new Student(nextId++, "Priya Sharma", "priya@email.com", "9123456789", "Electronics", 9.20));
        students.add(new Student(nextId++, "Amit Patel", "amit@email.com", "8765432109", "Mechanical", 7.80));
        students.add(new Student(nextId++, "Neha Singh", "neha@email.com", "7654321098", "Computer Science", 9.00));
        students.add(new Student(nextId++, "Vikram Desai", "vikram@email.com", "6543210987", "Information Technology", 8.30));
    }
    
    /**
     * Create/Add a new student
     */
    public boolean addStudent(Student student) {
        try {
            student.setStudentId(nextId++);
            students.add(student);
            return true;
        } catch (Exception e) {
            System.err.println("✗ Error adding student: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Retrieve a student by ID
     */
    public Student getStudentById(int studentId) {
        for (Student s : students) {
            if (s.getStudentId() == studentId) {
                return s;
            }
        }
        return null;
    }
    
    /**
     * Retrieve all students
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
    
    /**
     * Update an existing student
     */
    public boolean updateStudent(Student student) {
        try {
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getStudentId() == student.getStudentId()) {
                    students.set(i, student);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            System.err.println("✗ Error updating student: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a student by ID
     */
    public boolean deleteStudent(int studentId) {
        try {
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getStudentId() == studentId) {
                    students.remove(i);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            System.err.println("✗ Error deleting student: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Search students by name
     */
    public List<Student> searchStudentsByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }
    
    /**
     * Get total count of students
     */
    public int getTotalStudents() {
        return students.size();
    }
    
    /**
     * Check if a student exists
     */
    public boolean studentExists(int studentId) {
        for (Student s : students) {
            if (s.getStudentId() == studentId) {
                return true;
            }
        }
        return false;
    }
}
