package com.studentmanagement.model;

/**
 * Student Model Class
 * Represents a student entity with basic attributes
 */
public class Student {
    private int studentId;
    private String name;
    private String email;
    private String phone;
    private String department;
    private double cgpa;

    // Default Constructor
    public Student() {
    }

    // Parameterized Constructor
    public Student(int studentId, String name, String email, String phone, String department, double cgpa) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.cgpa = cgpa;
    }

    // Constructor without ID (for creating new students)
    public Student(String name, String email, String phone, String department, double cgpa) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.cgpa = cgpa;
    }

    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    // toString method for displaying student information
    @Override
    public String toString() {
        return String.format(
                "Student ID: %d | Name: %s | Email: %s | Phone: %s | Department: %s | CGPA: %.2f",
                studentId, name, email, phone, department, cgpa
        );
    }

    // Method to display in formatted table
    public String toTableFormat() {
        return String.format("%-5d %-20s %-25s %-15s %-15s %-8.2f",
                studentId, name, email, phone, department, cgpa);
    }
}
