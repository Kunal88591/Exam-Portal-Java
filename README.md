# 📚 Exam Portal - Java

A comprehensive **Online Examination System** built with Java Swing for managing exams, teachers, and students. This is a full-featured educational platform that allows teachers to create and manage exams while students can register and take online tests.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-Java-orange?style=for-the-badge)

## 🌟 Features

### 📝 Teacher Features
- **Create & Manage Questions**: Add and organize exam questions with answers
- **Exam Management**: Design and manage multiple exams
- **Student Monitoring**: Track student performance and exam submissions
- **Question Bank**: Maintain a comprehensive repository of questions
- **Data Management**: Full CRUD operations for exam-related data

### 👨‍🎓 Student Features
- **User Registration**: Easy sign-up process with form validation
- **Login System**: Secure authentication with credentials
- **Take Exams**: Interactive exam-taking interface
- **Submit Answers**: Real-time answer submission
- **View Results**: Check exam results and performance analytics

### 🛠️ System Features
- **GUI-Based Interface**: User-friendly Java Swing interface
- **Database Integration**: MySQL backend for data persistence
- **Multi-Module Architecture**: Organized project structure
- **Form Validation**: Input validation for data integrity
- **Role-Based Access**: Separate interfaces for teachers and students

## 📁 Project Structure

```
Exam-Portal-Java/
│
├── OnlineExamination/          # Main online exam module
│   ├── src/
│   │   ├── onlineexamination/
│   │   │   ├── OnlineExamination.java      # Main entry point
│   │   │   ├── TeacherMaster.java          # Teacher interface
│   │   │   ├── LoginForm.java              # Login interface
│   │   │   ├── StudentReg.java             # Student registration
│   │   │   └── examFrame.java              # Exam taking interface
│   │   ├── com/
│   │   │   ├── DAO/                        # Data Access Objects
│   │   │   ├── DTO/                        # Data Transfer Objects
│   │   │   └── DB/                         # Database classes
│   │   └── DBconnection/                   # Database connection config
│   └── build.xml
│
├── examOnline/                 # Alternative exam online module
│   ├── src/
│   │   ├── examonline/
│   │   │   ├── ExamOnline.java
│   │   │   ├── LoginForm.java
│   │   │   ├── StudentReg.java
│   │   │   ├── TeacherMasters.java
│   │   │   └── examFrame.java
│   │   └── com/
│   │       ├── DAO/
│   │       ├── DTO/
│   │       └── DB/
│   └── build.xml
│
├── test/                       # Testing module with UI examples
│   ├── src/
│   │   └── menu.java, radio.java, Test.java
│   └── build.xml
│
├── Exam'/                      # Legacy exam module
│   ├── src/exam/
│   │   └── TeacherMaster.java
│   └── build.xml
│
├── LoginForm/                  # Standalone login form
├── KUNAL APPLICATION/          # Application template
├── ONLINE EXAMINATION1/        # Alternative exam system
└── .git/                       # Git repository
```

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK)** 8 or higher
- **MySQL Server** 5.7 or higher
- **Apache Ant** (for building the project)
- **NetBeans IDE** (optional, recommended)

### Installation

#### 1. Clone the Repository
```bash
git clone https://github.com/Kunal88591/Exam-Portal-Java.git
cd Exam-Portal-Java
```

#### 2. Setup Database

Create MySQL database and tables:

```sql
-- Create database
CREATE DATABASE exam_portal;
USE exam_portal;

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
```

#### 3. Configure Database Connection

Update the database configuration in `OnlineExamination/src/DBconnection/java.java`:

```java
String url = "jdbc:mysql://localhost:3306/exam_portal";
String username = "root";
String password = "your_password"; // Change to your MySQL password
```

#### 4. Build the Project

Using Apache Ant:
```bash
cd OnlineExamination
ant clean build
```

Or using NetBeans IDE:
1. Open the project in NetBeans
2. Right-click → Clean and Build

#### 5. Run the Application

```bash
# Navigate to the built directory
cd build/classes

# Run the main class
java -cp .:../lib/* onlineexamination.OnlineExamination
```

Or simply run from NetBeans: `Run → Run Project (F6)`

## 💡 Usage Guide

### For Teachers
1. **Launch Application** → Click "Teacher Login"
2. **Login** with teacher credentials
3. **Create Exam** → Add exam name, duration, and questions
4. **Add Questions** → Input question text and correct answers
5. **Manage Exams** → Edit, update, or delete exams as needed
6. **View Results** → Check student performance reports

### For Students
1. **Launch Application** → Click "Student Registration/Login"
2. **Register** → Create new account with email and password
3. **Login** → Use credentials to access the portal
4. **Take Exam** → Select available exam and begin test
5. **Submit** → Review answers and submit exam
6. **View Results** → Check score and performance

## 🏗️ Architecture

### Model-View-Controller (MVC)
- **Model**: DAO and DTO classes handle data layer
- **View**: Swing components for GUI
- **Controller**: Event handlers for user interactions

### Database Layer
- **DBconnection/**: Manages MySQL connections
- **DAO/**: Data Access Objects for CRUD operations
- **DTO/**: Data Transfer Objects for data exchange

### UI Layer
- **Swing Components**: JFrame, JPanel, JButton, JTextField, etc.
- **Form-based GUI**: NetBeans Designer for rapid UI development

## 🔐 Security Features

- User authentication with username and password
- Role-based access control (Teacher/Student)
- Input validation to prevent SQL injection
- Secure database connection handling
- Password encryption (can be enhanced with bcrypt)

## 🛠️ Technologies Used

| Technology | Purpose |
|-----------|---------|
| **Java** | Core programming language |
| **Swing** | Desktop GUI framework |
| **MySQL** | Relational database |
| **JDBC** | Database connectivity |
| **Ant** | Build automation |
| **NetBeans** | IDE for development |

## 📚 Modules Overview

| Module | Purpose |
|--------|---------|
| OnlineExamination | Main production system |
| examOnline | Alternative implementation |
| test | Testing and examples |
| Exam' | Legacy components |
| LoginForm | Standalone login module |

## 🚀 Future Enhancements

- [ ] Add Spring Framework for better architecture
- [ ] Implement REST API with Spring Boot
- [ ] Add web-based interface (React/Angular)
- [ ] Enhanced security with JWT tokens
- [ ] Real-time notifications
- [ ] Analytics dashboard
- [ ] Mobile application
- [ ] Question difficulty levels
- [ ] Negative marking system
- [ ] Exam scheduling features

## 🐛 Troubleshooting

### MySQL Connection Issues
```
Error: No suitable driver found
```
**Solution**: Ensure MySQL JDBC driver is in classpath

### UI Not Displaying
```
Error: No Look and Feel
```
**Solution**: Ensure Java Swing libraries are properly installed

### Build Failures
```
Error: cannot find symbol
```
**Solution**: Clean and rebuild the project, check classpath configuration

## 📝 Configuration Files

### build.xml (Ant Build File)
- Defines build targets
- Manages dependencies
- Specifies compilation options

### nbproject/project.properties
- NetBeans project configuration
- Compiler settings
- Library references

### manifest.mf
- JAR manifest information
- Main class declaration
- Version information

## 👥 Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for detailed contribution guidelines.

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Inspired by modern e-learning platforms
- Built as an educational project
- Special thanks to the Java community
- NetBeans IDE for rapid GUI development

## 📧 Contact & Support

- **Author**: Kunal
- **GitHub**: [@Kunal88591](https://github.com/Kunal88591)
- **Issues**: Report bugs at [Issues](https://github.com/Kunal88591/Exam-Portal-Java/issues)

## 📊 Project Statistics

- **Lines of Code**: 5000+
- **Number of Classes**: 30+
- **Database Tables**: 5+
- **UI Forms**: 10+

## 🎯 Roadmap

### Version 1.1 (Next Release)
- Better error handling
- Enhanced UI/UX
- Performance optimization

### Version 2.0 (Future)
- Web-based version
- Mobile support
- Advanced analytics

---

**Made with ❤️ by Kunal**

⭐ If you find this project useful, please consider giving it a star on GitHub!

[View on GitHub](https://github.com/Kunal88591/Exam-Portal-Java)
