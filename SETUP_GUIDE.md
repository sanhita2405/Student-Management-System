# Student Management System - Setup Guide

Complete step-by-step guide to set up and run the Student Management System project.

## Prerequisites

Before you start, ensure you have these installed:

### 1. Java Development Kit (JDK)

**Windows:**
- Download from: https://www.oracle.com/java/technologies/downloads/
- Choose JDK 11 or higher (LTS recommended)
- Install with default settings
- Verify installation: Open Command Prompt and run `java -version`

**Linux (Ubuntu/Debian):**
```bash
sudo apt-get update
sudo apt-get install default-jdk
java -version
```

**macOS:**
```bash
# Using Homebrew
brew install openjdk@11
java -version

# Or download directly from Oracle
```

### 2. MySQL Server

**Windows:**
- Download MySQL from: https://dev.mysql.com/downloads/mysql/
- Run installer and follow wizard
- Choose port 3306 (default)
- Set root password (remember this!)
- Verify: Open Command Prompt and run `mysql --version`

**Linux (Ubuntu/Debian):**
```bash
sudo apt-get install mysql-server
sudo mysql_secure_installation
mysql --version
```

**macOS:**
```bash
# Using Homebrew
brew install mysql
brew services start mysql
mysql --version

# Or download directly from MySQL
```

### 3. MySQL JDBC Driver

**Option A: Download Manually**
1. Go to: https://dev.mysql.com/downloads/connector/j/
2. Download mysql-connector-java-8.0.33 (or latest)
3. Extract the JAR file: `mysql-connector-java-8.0.33.jar`
4. Place in project `lib/` directory

**Option B: Using Maven (if available)**
- Maven will automatically download dependencies

### 4. Git (Optional, but recommended)

- Download from: https://git-scm.com/
- Install with default settings
- Verify: `git --version`

---

## Step-by-Step Setup

### Step 1: Download/Clone Project

**Option A: Download ZIP**
1. Download the project ZIP file
2. Extract to desired location

**Option B: Clone from GitHub (if using Git)**
```bash
git clone https://github.com/yourusername/student-management-system.git
cd student-management
```

### Step 2: Set Up MySQL Database

**Using Command Line:**

1. Open Command Prompt/Terminal
2. Connect to MySQL:
```bash
mysql -u root -p
# Enter your root password
```

3. Run the database setup script:
```bash
# While in MySQL prompt:
SOURCE database/schema.sql;
# Or on command line:
mysql -u root -p < database/schema.sql
```

4. Verify database creation:
```sql
SHOW DATABASES;
USE student_management_db;
SHOW TABLES;
DESCRIBE students;
```

**Using MySQL Workbench (GUI):**

1. Open MySQL Workbench
2. Create new connection (if needed)
3. Open a new SQL tab
4. Copy contents of `database/schema.sql`
5. Execute the script
6. Right-click on Schemas and refresh to see new database

### Step 3: Add MySQL JDBC Driver to Classpath

**Create `lib` directory:**
```bash
# Windows
mkdir lib

# Linux/Mac
mkdir -p lib
```

**Add JDBC JAR:**
1. Download mysql-connector-java-8.0.33.jar
2. Place in the `lib/` directory

### Step 4: Update Database Credentials (if needed)

If your MySQL credentials are different, edit:
`src/com/studentmanagement/util/DatabaseConnection.java`

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/student_management_db";
private static final String DB_USER = "root";           // Change if needed
private static final String DB_PASSWORD = "root";       // Change if needed
```

### Step 5: Compile the Project

**Windows:**
```bash
# Run the build batch file
build.bat

# Or manually:
javac -cp "lib/*" -d bin src/com/studentmanagement/**/*.java
```

**Linux/Mac:**
```bash
# Make script executable
chmod +x build.sh

# Run the build script
./build.sh

# Or manually:
javac -cp "lib/*" -d bin src/com/studentmanagement/**/*.java
```

### Step 6: Run the Application

**Windows:**
```bash
java -cp "lib\*;bin" com.studentmanagement.StudentManagementApp
```

**Linux/Mac:**
```bash
java -cp "lib/*:bin" com.studentmanagement.StudentManagementApp
```

You should see:
```
================================
  Student Management System
================================

✓ Database connection established successfully!

==================================================
                  MAIN MENU
==================================================
...
```

---

## Troubleshooting

### Issue: "Class not found" error

**Solution:**
- Ensure mysql-connector-java JAR is in `lib/` directory
- Check CLASSPATH includes `lib/*`
- Recompile the project

### Issue: "Cannot connect to database"

**Solution:**
1. Check MySQL is running:
   - Windows: Check Services (services.msc)
   - Linux: `sudo systemctl status mysql`
   - Mac: `brew services list | grep mysql`

2. Verify database exists:
```bash
mysql -u root -p
mysql> SHOW DATABASES;
mysql> USE student_management_db;
```

3. Check credentials in DatabaseConnection.java

4. Verify connection URL matches your setup

### Issue: "Access denied for user 'root'"

**Solution:**
- Update password in DatabaseConnection.java
- Or reset MySQL root password:
```bash
# Windows/Mac/Linux
mysql -u root
mysql> ALTER USER 'root'@'localhost' IDENTIFIED BY 'newpassword';
mysql> FLUSH PRIVILEGES;
```

### Issue: "Cannot compile - compilation error"

**Solution:**
1. Ensure JDK is installed (not just JRE)
2. Check Java version: `java -version` (should be 8+)
3. Verify source files are not corrupted
4. Try deleting `bin` directory and recompiling

### Issue: "Tables don't exist"

**Solution:**
```bash
# Re-run database setup
mysql -u root -p < database/schema.sql

# Or in MySQL:
mysql> SOURCE database/schema.sql;
```

### Issue: "Module not found" errors

**Solution:**
- Ensure folder structure matches exactly:
```
src/
├── com/
│   └── studentmanagement/
│       ├── model/
│       ├── dao/
│       ├── util/
│       └── StudentManagementApp.java
```

---

## Insert Sample Data

To test the application with pre-loaded data:

**Command Line:**
```bash
mysql -u root -p student_management_db < database/sample_data.sql
```

**MySQL Workbench:**
1. Open new SQL tab
2. Copy contents of `database/sample_data.sql`
3. Execute

**In Application:**
1. Select option 1 (Add New Student)
2. Enter student details manually

---

## Using the Application

Once running, the main menu appears. You can:

1. **Add Student** - Enter student details
2. **View All** - Display all students in table format
3. **View by ID** - Search for specific student
4. **Search by Name** - Find students by name pattern
5. **Update** - Modify existing student info
6. **Delete** - Remove a student record
7. **Total Count** - See number of students
8. **Exit** - Close the application

---

## Development Setup (Optional)

### Using IntelliJ IDEA

1. File → Open → Select project folder
2. Configure JDBC driver: File → Settings → Database
3. Build → Build Project
4. Run → Run 'StudentManagementApp'

### Using Eclipse

1. File → Import → Existing Projects into Workspace
2. Configure Build Path → Libraries → Add JDBC JAR
3. Project → Build All
4. Run → Run As → Java Application

### Using VS Code

1. Install Extension Pack for Java
2. Open workspace folder
3. Install packages when prompted
4. Open StudentManagementApp.java and click Run

---

## Next Steps

After successful setup:

1. **Explore Code** - Read through the Java files
2. **Add Features** - Try implementing new features
3. **Deploy to GitHub** - Push to your repository
4. **Enhance UI** - Add GUI using JavaFX/Swing
5. **Learn Spring** - Convert to Spring Boot

---

## Additional Resources

- [Java Tutorials](https://docs.oracle.com/javase/tutorial/)
- [JDBC Guide](https://docs.oracle.com/javase/tutorial/jdbc/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Stack Overflow](https://stackoverflow.com/questions/tagged/java)

---

## Quick Command Reference

```bash
# Compile
javac -cp "lib/*" -d bin src/com/studentmanagement/**/*.java

# Run
java -cp "lib/*;bin" com.studentmanagement.StudentManagementApp  # Windows
java -cp "lib/*:bin" com.studentmanagement.StudentManagementApp  # Linux/Mac

# Database
mysql -u root -p < database/schema.sql
mysql -u root -p student_management_db < database/sample_data.sql

# Git
git init
git add .
git commit -m "Initial commit"
git remote add origin <your-repo-url>
git push -u origin main
```

---

**Happy Coding! Good luck with your internship portfolio! 🚀**
