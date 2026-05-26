-- Student Management System - Sample Data
-- Insert sample student records for testing

USE student_management_db;

-- Insert sample students
INSERT INTO students (name, email, phone, department, cgpa) VALUES
('Rajesh Kumar', 'rajesh.kumar@email.com', '9876543210', 'Computer Science', 8.50),
('Priya Sharma', 'priya.sharma@email.com', '9123456789', 'Electronics', 9.20),
('Amit Patel', 'amit.patel@email.com', '8765432109', 'Mechanical', 7.80),
('Neha Singh', 'neha.singh@email.com', '7654321098', 'Computer Science', 9.00),
('Vikram Desai', 'vikram.desai@email.com', '6543210987', 'Information Technology', 8.30),
('Sneha Gupta', 'sneha.gupta@email.com', '5432109876', 'Electronics', 8.75),
('Rohan Verma', 'rohan.verma@email.com', '4321098765', 'Mechanical', 7.95),
('Anjali Sharma', 'anjali.sharma@email.com', '3210987654', 'Computer Science', 8.85),
('Karan Singh', 'karan.singh@email.com', '2109876543', 'Civil', 7.50),
('Divya Nair', 'divya.nair@email.com', '1098765432', 'Information Technology', 9.10);

-- Verify inserted data
SELECT 'Sample data inserted successfully!' AS Status;
SELECT COUNT(*) as Total_Students FROM students;
SELECT * FROM students ORDER BY student_id;

-- Display statistics
SELECT 
    COUNT(*) as Total_Students,
    AVG(cgpa) as Average_CGPA,
    MAX(cgpa) as Highest_CGPA,
    MIN(cgpa) as Lowest_CGPA
FROM students;

-- Display students by department
SELECT department, COUNT(*) as Student_Count, AVG(cgpa) as Avg_CGPA
FROM students
GROUP BY department
ORDER BY Avg_CGPA DESC;
