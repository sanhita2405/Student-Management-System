# Quick Start Guide - Student Management System

**Get up and running in 5 minutes!**

---

## ⚡ 5-Minute Setup

### 1. Download MySQL JDBC Driver (1 min)
```
1. Visit: https://dev.mysql.com/downloads/connector/j/
2. Download: mysql-connector-java-8.0.33.jar
3. Place in: lib/ folder of this project
```

### 2. Create Database (1 min)
```bash
mysql -u root -p < database/schema.sql
```
When prompted, enter your MySQL root password.

### 3. Compile Project (1 min)
```bash
# Windows
build.bat

# Linux/Mac
chmod +x build.sh && ./build.sh
```

### 4. Run Application (1 min)
```bash
# Windows
run.bat

# Linux/Mac
chmod +x run.sh && ./run.sh
```

### 5. Start Using! (1 min)
You should see the main menu. Select option to add/view students.

---

## 📖 Full Guides

- **Detailed Setup:** See `SETUP_GUIDE.md`
- **Project Architecture:** See `PROJECT_STRUCTURE.md`
- **Git Setup:** See `GIT_SETUP.md`
- **Complete Docs:** See `README.md`

---

## 🎯 First Time Using?

1. **Add a Student:**
   - Select option 1 from menu
   - Enter name, email, phone, department, CGPA
   - Confirm with "yes"

2. **View All Students:**
   - Select option 2
   - See formatted table of all students

3. **Search by ID:**
   - Select option 3
   - Enter student ID
   - View details

4. **Update Info:**
   - Select option 5
   - Enter student ID
   - Update fields (press Enter to keep existing)

5. **Delete Student:**
   - Select option 6
   - Enter student ID
   - Confirm deletion

---

## 🔧 Manual Compilation (if scripts don't work)

```bash
# Windows
javac -cp "lib\*" -d bin src\com\studentmanagement\**\*.java
java -cp "lib\*;bin" com.studentmanagement.StudentManagementApp

# Linux/Mac
javac -cp "lib/*" -d bin src/com/studentmanagement/**/*.java
java -cp "lib/*:bin" com.studentmanagement.StudentManagementApp
```

---

## ❌ Common Issues

**"Cannot connect to database"**
- Make sure MySQL is running
- Check credentials in `src/com/studentmanagement/util/DatabaseConnection.java`
- Verify database exists: `mysql -u root -p` then `SHOW DATABASES;`

**"JDBC Driver not found"**
- MySQL JDBC jar not in lib/ folder
- Download and place in lib/

**"Class not found" error**
- Project not compiled
- Run `build.bat` (Windows) or `./build.sh` (Linux/Mac)

**"Port 3306 is already in use"**
- MySQL is already running (this is good!)
- Just use the application

---

## 📞 Need Help?

1. Check **SETUP_GUIDE.md** - Troubleshooting section
2. Check **README.md** - Full documentation
3. Check code comments - Well documented

---

**Happy coding! 🚀**
