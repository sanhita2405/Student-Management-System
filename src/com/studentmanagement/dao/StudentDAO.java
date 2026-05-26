package com.studentmanagement.dao;

import com.studentmanagement.model.Student;
import com.studentmanagement.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Student Data Access Object (DAO)
 * Handles all database operations for Student entity
 * Implements CRUD operations using JDBC and PreparedStatements
 */
public class StudentDAO {
    
    private Connection connection;
    
    /**
     * Constructor - Initializes database connection
     * 
     * @throws SQLException if connection fails
     */
    public StudentDAO() throws SQLException {
        this.connection = DatabaseConnection.getConnection();
    }
    
    /**
     * Create/Add a new student to database
     * 
     * @param student Student object to add
     * @return true if student added successfully, false otherwise
     */
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (name, email, phone, department, cgpa) VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getPhone());
            pstmt.setString(4, student.getDepartment());
            pstmt.setDouble(5, student.getCgpa());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("✗ Error adding student: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Retrieve a student by ID
     * 
     * @param studentId ID of student to retrieve
     * @return Student object if found, null otherwise
     */
    public Student getStudentById(int studentId) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToStudent(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("✗ Error retrieving student: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Retrieve all students from database
     * 
     * @return List of all Student objects
     */
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY student_id ASC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            System.err.println("✗ Error retrieving all students: " + e.getMessage());
        }
        
        return students;
    }
    
    /**
     * Update an existing student's information
     * 
     * @param student Student object with updated information
     * @return true if student updated successfully, false otherwise
     */
    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET name = ?, email = ?, phone = ?, department = ?, cgpa = ? WHERE student_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getPhone());
            pstmt.setString(4, student.getDepartment());
            pstmt.setDouble(5, student.getCgpa());
            pstmt.setInt(6, student.getStudentId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("✗ Error updating student: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a student from database by ID
     * 
     * @param studentId ID of student to delete
     * @return true if student deleted successfully, false otherwise
     */
    public boolean deleteStudent(int studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("✗ Error deleting student: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Search students by name
     * 
     * @param name Name or partial name to search
     * @return List of matching Student objects
     */
    public List<Student> searchStudentsByName(String name) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE name LIKE ? ORDER BY student_id ASC";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, "%" + name + "%");
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    students.add(mapResultSetToStudent(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("✗ Error searching students: " + e.getMessage());
        }
        
        return students;
    }
    
    /**
     * Get total count of students in database
     * 
     * @return Total number of students
     */
    public int getTotalStudents() {
        String sql = "SELECT COUNT(*) FROM students";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("✗ Error getting total students: " + e.getMessage());
        }
        
        return 0;
    }
    
    /**
     * Check if a student exists by ID
     * 
     * @param studentId ID to check
     * @return true if student exists, false otherwise
     */
    public boolean studentExists(int studentId) {
        String sql = "SELECT 1 FROM students WHERE student_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("✗ Error checking student existence: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Helper method to map ResultSet row to Student object
     * 
     * @param rs ResultSet containing student data
     * @return Student object
     * @throws SQLException if result set access fails
     */
    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("student_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("department"),
                rs.getDouble("cgpa")
        );
    }
}
