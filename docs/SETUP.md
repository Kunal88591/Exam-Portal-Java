# Setup Guide - Exam Portal Java

Complete step-by-step guide to set up the Exam Portal Java project for development and production.

## Table of Contents

1. [System Requirements](#system-requirements)
2. [Java Installation](#java-installation)
3. [MySQL Installation](#mysql-installation)
4. [Project Setup](#project-setup)
5. [Database Configuration](#database-configuration)
6. [Building the Project](#building-the-project)
7. [Running the Application](#running-the-application)
8. [Troubleshooting](#troubleshooting)

---

## System Requirements

### Minimum Requirements
- **OS**: Windows, macOS, or Linux
- **Java**: JDK 8 or higher
- **MySQL**: 5.7 or 8.0
- **RAM**: 2GB minimum
- **Disk Space**: 500MB minimum

### Recommended Setup
- **Java**: JDK 11 or JDK 17
- **MySQL**: 8.0 LTS
- **RAM**: 4GB or more
- **IDE**: NetBeans IDE

### Software Versions Matrix

| Component | Minimum | Recommended | Latest |
|-----------|---------|-------------|--------|
| JDK | 8 | 11 | 21 |
| MySQL | 5.7 | 8.0 | 8.4 |
| NetBeans | 11 | 17 | 22 |
| Ant | 1.9 | 1.10 | 1.10.14 |

---

## Java Installation

### Windows

1. **Download JDK**
   - Visit: https://www.oracle.com/java/technologies/downloads/
   - Select "Java SE 11" or "Java SE 17"
   - Choose Windows installer (.msi)

2. **Install JDK**
   - Run the installer
   - Follow installation wizard
   - Default installation path: `C:\Program Files\Java\jdk-11` (or higher)

3. **Set JAVA_HOME Environment Variable**
   - Right-click "This PC" → Properties
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Click "New" under System variables
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-11` (adjust version)
   - Click OK

4. **Add to PATH**
   - In Environment Variables, find `Path`
   - Click Edit
   - Add: `%JAVA_HOME%\bin`
   - Click OK

5. **Verify Installation**
   ```bash
   java -version
   javac -version
   ```

### macOS

1. **Using Homebrew** (Recommended)
   ```bash
   brew install openjdk@11
   ```

2. **Set JAVA_HOME**
   ```bash
   # Add to ~/.zshrc or ~/.bash_profile
   export JAVA_HOME=$(/usr/libexec/java_home -v 11)
   ```

3. **Reload shell**
   ```bash
   source ~/.zshrc
   ```

4. **Verify**
   ```bash
   java -version
   ```

### Linux (Ubuntu/Debian)

1. **Install OpenJDK**
   ```bash
   sudo apt update
   sudo apt install openjdk-11-jdk
   ```

2. **Verify**
   ```bash
   java -version
   javac -version
   ```

3. **Set JAVA_HOME** (if needed)
   ```bash
   export JAVA_HOME=/usr/lib/jvm/java-11-openjdk-amd64
   ```

---

## MySQL Installation

### Windows

1. **Download MySQL**
   - Visit: https://dev.mysql.com/downloads/mysql/
   - Select version 8.0 LTS
   - Download MSI Installer

2. **Run Installer**
   - Execute the MSI file
   - Choose "Developer Default" setup type
   - Click Next through configuration

3. **Configure MySQL Server**
   - Port: 3306 (default)
   - MySQL Server Type: Development Machine
   - Config Type: Standalone MySQL Server

4. **Set Root Password**
   - Choose a strong password
   - Write it down (you'll need it)

5. **Complete Installation**
   - Install as Windows Service
   - Finish setup

6. **Verify Installation**
   ```bash
   mysql --version
   ```

### macOS

1. **Using Homebrew** (Recommended)
   ```bash
   brew install mysql
   ```

2. **Start MySQL Service**
   ```bash
   brew services start mysql
   ```

3. **Secure Installation**
   ```bash
   mysql_secure_installation
   ```

4. **Connect to MySQL**
   ```bash
   mysql -u root -p
   ```

### Linux (Ubuntu/Debian)

1. **Install MySQL Server**
   ```bash
   sudo apt update
   sudo apt install mysql-server
   ```

2. **Run Security Script**
   ```bash
   sudo mysql_secure_installation
   ```

3. **Start MySQL Service**
   ```bash
   sudo systemctl start mysql
   sudo systemctl enable mysql
   ```

4. **Verify Installation**
   ```bash
   sudo systemctl status mysql
   ```

---

## Project Setup

### 1. Clone Repository

```bash
# Using HTTPS
git clone https://github.com/Kunal88591/Exam-Portal-Java.git
cd Exam-Portal-Java

# OR using SSH
git clone git@github.com:Kunal88591/Exam-Portal-Java.git
cd Exam-Portal-Java
```

### 2. Install Apache Ant (Optional but Recommended)

#### Windows
```bash
# Using Chocolatey
choco install ant

# Or download from: https://ant.apache.org/bindownload.cgi
# Add ANT_HOME to PATH
```

#### macOS
```bash
brew install ant
```

#### Linux
```bash
sudo apt install ant
```

### 3. Open in IDE (NetBeans - Recommended)

1. **Download NetBeans IDE**
   - Visit: https://netbeans.apache.org/download/
   - Download Java SE bundle

2. **Install NetBeans**
   - Run installer
   - Accept defaults

3. **Open Project**
   - File → Open Project
   - Navigate to `Exam-Portal-Java` folder
   - Select `OnlineExamination` folder
   - Click Open

4. **Wait for Indexing**
   - Let NetBeans scan and index files

---

## Database Configuration

### Step 1: Create Database

1. **Connect to MySQL**
   ```bash
   mysql -u root -p
   # Enter your MySQL password
   ```

2. **Create Database**
   ```sql
   CREATE DATABASE exam_portal;
   USE exam_portal;
   ```

### Step 2: Create Tables

Copy and paste the following SQL commands:

```sql
-- Create students table
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    full_name VARCHAR(100),
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create teachers table
CREATE TABLE teachers (
    teacher_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    full_name VARCHAR(100),
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create exams table
CREATE TABLE exams (
    exam_id INT PRIMARY KEY AUTO_INCREMENT,
    exam_name VARCHAR(100) NOT NULL,
    teacher_id INT NOT NULL,
    total_questions INT,
    duration_minutes INT,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (teacher_id) REFERENCES teachers(teacher_id)
);

-- Create questions table
CREATE TABLE questions (
    question_id INT PRIMARY KEY AUTO_INCREMENT,
    exam_id INT NOT NULL,
    question_text TEXT NOT NULL,
    answer TEXT NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (exam_id) REFERENCES exams(exam_id)
);

-- Create student_exam_attempts table
CREATE TABLE student_exam_attempts (
    attempt_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    exam_id INT NOT NULL,
    submitted_answer TEXT,
    score INT,
    attempt_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (exam_id) REFERENCES exams(exam_id)
);

-- Create indexes for better performance
CREATE INDEX idx_username ON students(username);
CREATE INDEX idx_teacher_username ON teachers(username);
CREATE INDEX idx_exam_teacher ON exams(teacher_id);
CREATE INDEX idx_question_exam ON questions(exam_id);
CREATE INDEX idx_attempt_student ON student_exam_attempts(student_id);
CREATE INDEX idx_attempt_exam ON student_exam_attempts(exam_id);
```

### Step 3: Insert Sample Data (Optional)

```sql
-- Insert sample teachers
INSERT INTO teachers (username, password, email, full_name) VALUES
('teacher1', 'pass123', 'teacher1@example.com', 'Dr. Kunal');

-- Insert sample students
INSERT INTO students (username, password, email, full_name) VALUES
('student1', 'pass123', 'student1@example.com', 'John Doe'),
('student2', 'pass123', 'student2@example.com', 'Jane Smith');

-- Insert sample exams
INSERT INTO exams (exam_name, teacher_id, total_questions, duration_minutes) VALUES
('Java Basics', 1, 10, 30),
('Advanced Java', 1, 15, 45);

-- Insert sample questions
INSERT INTO questions (exam_id, question_text, answer) VALUES
(1, 'What is Java?', 'A programming language'),
(1, 'What is JDK?', 'Java Development Kit'),
(2, 'What is JVM?', 'Java Virtual Machine');
```

### Step 4: Update Connection Configuration

1. **Navigate to connection file**
   ```
   OnlineExamination/src/DBconnection/java.java
   ```

2. **Update credentials**
   ```java
   String url = "jdbc:mysql://localhost:3306/exam_portal";
   String username = "root";
   String password = "your_mysql_password"; // Your MySQL password
   String driver = "com.mysql.cj.jdbc.Driver";
   ```

3. **Save the file**

### Step 5: Download MySQL JDBC Driver

1. **If not already in `lib/` folder**:
   - Download from: https://dev.mysql.com/downloads/connector/j/
   - Version: 8.0+

2. **Add to project**:
   - Copy `mysql-connector-java-8.x.x.jar` to `OnlineExamination/lib/`

---

## Building the Project

### Using Ant

#### Clean Previous Build
```bash
cd OnlineExamination
ant clean
```

#### Build Project
```bash
ant build
```

#### Create JAR File
```bash
ant jar
```

### Using NetBeans IDE

1. Right-click on project → Clean and Build
2. Wait for build to complete
3. Check build output in console

### Build Output
```
OnlineExamination/
├── build/
│   ├── classes/              # Compiled classes
│   ├── dist/                 # JAR file
│   └── ...
```

---

## Running the Application

### Method 1: From NetBeans IDE

1. Right-click project → Run
2. Or press `F6`

### Method 2: Command Line

```bash
# Navigate to build directory
cd OnlineExamination/build/classes

# Run main class
java -cp .:../lib/* onlineexamination.OnlineExamination
```

### Method 3: Run JAR File

```bash
# Navigate to dist directory
cd OnlineExamination/dist

# Run JAR
java -jar OnlineExamination.jar
```

---

## Testing the Setup

### 1. Verify Database Connection

```bash
mysql -u root -p
SHOW DATABASES;
USE exam_portal;
SHOW TABLES;
```

### 2. Test Login

After running the application:

**Teacher Login**
- Username: `teacher1`
- Password: `pass123`

**Student Login**
- Username: `student1`
- Password: `pass123`

### 3. Test Functionality

1. Create an exam (as teacher)
2. Add questions (as teacher)
3. Login as student
4. Take exam
5. Submit answers
6. View results

---

## Troubleshooting

### Java Issues

**Error: `java: command not found`**
- Solution: Check JAVA_HOME environment variable
- Run: `echo $JAVA_HOME`
- Add Java bin to PATH

**Error: `javac: command not found`**
- Solution: Install JDK (not just JRE)
- Download from Oracle website

**Error: `Unsupported class version`**
- Solution: Update Java version
- Current project requires Java 8+

### MySQL Issues

**Error: `Can't connect to MySQL server`**
- Check if MySQL service is running
- Windows: `services.msc` → MySQL
- macOS: `brew services list`
- Linux: `sudo systemctl status mysql`

**Error: `Access denied for user 'root'`**
- Verify password in connection code
- Reset MySQL root password if needed

**Error: `Database 'exam_portal' doesn't exist`**
- Create database first with SQL script
- Check database name spelling

### Build Issues

**Error: `Cannot find symbol`**
- Clean and rebuild: `ant clean build`
- Check classpath configuration
- Verify all dependencies are included

**Error: `Unable to locate tools.jar`**
- Ensure JAVA_HOME points to JDK (not JRE)
- Update JAVA_HOME environment variable

**Error: `BUILD FAILED`**
- Check NetBeans console for full error
- Look for missing dependencies
- Verify MySQL driver in lib/ folder

### Runtime Issues

**Error: `No suitable driver found`**
- Add MySQL JDBC driver to lib/ folder
- Rebuild project
- Check classpath in build.xml

**Error: `java.io.FileNotFoundException`**
- Check working directory
- Verify config file paths
- Check file permissions

---

## Development Environment Tips

### NetBeans Configuration

1. **Set JDK Version**
   - Tools → Options → Java → Java Platform
   - Select appropriate JDK version

2. **Configure Code Style**
   - Tools → Options → Editor → Formatting
   - Adjust indentation and rules

3. **Enable Hints**
   - Tools → Options → Editor → Hints
   - Enable helpful code suggestions

### Database Tools

1. **MySQL Workbench**
   - Download: https://dev.mysql.com/downloads/workbench/
   - Visual database management

2. **Command Line**
   ```bash
   mysql -u root -p exam_portal
   ```

### Git Configuration

```bash
# Set user info
git config --global user.name "Your Name"
git config --global user.email "your@email.com"

# Check status
git status

# Create feature branch
git checkout -b feature/feature-name
```

---

## Next Steps

After setup:

1. ✅ Verify database connection
2. ✅ Test login functionality
3. ✅ Create sample exams
4. ✅ Review code structure
5. ✅ Start development

---

## Additional Resources

- [Java Documentation](https://docs.oracle.com/javase/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [NetBeans IDE](https://netbeans.apache.org/)
- [Apache Ant](https://ant.apache.org/)
- [Git Documentation](https://git-scm.com/doc)

---

## Support

For setup issues:
- Check [README.md](../README.md)
- Review [PROJECT_STRUCTURE.md](./PROJECT_STRUCTURE.md)
- Open an issue on GitHub

---

**Last Updated**: December 2024  
**Version**: 1.0
