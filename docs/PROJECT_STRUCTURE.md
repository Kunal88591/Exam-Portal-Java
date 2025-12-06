# Project Structure Documentation

## Overview

This document provides a comprehensive guide to the Exam Portal Java project structure and each module's purpose.

## Directory Structure

```
Exam-Portal-Java/
├── OnlineExamination/              # ⭐ Main Production Module
├── examOnline/                     # Alternative implementation
├── test/                           # Testing and example modules
├── Exam'/                          # Legacy module (deprecated)
├── LoginForm/                      # Standalone login component
├── KUNAL APPLICATION/              # Template/starter module
├── ONLINE EXAMINATION1/            # Alternative exam system
├── docs/                           # Documentation
├── README.md                       # Project overview
├── CONTRIBUTING.md                 # Contribution guidelines
├── LICENSE                         # MIT License
├── .gitignore                      # Git ignore rules
└── .git/                           # Git repository
```

## Core Modules

### 1. OnlineExamination/ (RECOMMENDED)

**Status**: ⭐ Production-Ready  
**Purpose**: Main online examination system with full functionality

#### Structure:
```
OnlineExamination/
├── src/
│   ├── onlineexamination/
│   │   ├── OnlineExamination.java      # Main entry point
│   │   ├── TeacherMaster.java          # Teacher management UI
│   │   ├── TeacherMaster.form          # TeacherMaster GUI form
│   │   ├── LoginForm.java              # Login interface
│   │   ├── LoginForm.form              # Login GUI form
│   │   ├── StudentReg.java             # Student registration form
│   │   ├── StudentReg.form             # Registration GUI
│   │   ├── examFrame.java              # Exam-taking interface
│   │   ├── examFrame.form              # Exam GUI form
│   │   ├── TeacherMasters.java         # Alternative teacher interface
│   │   ├── TeacherMasters.form         # Alternative teacher GUI
│   │   └── uname.java                  # Username utility class
│   │
│   ├── com/
│   │   ├── DAO/                        # Data Access Objects
│   │   │   ├── StudentDAO.java
│   │   │   ├── TeacherDAO.java
│   │   │   ├── ExamDAO.java
│   │   │   └── QuestionDAO.java
│   │   │
│   │   ├── DTO/                        # Data Transfer Objects
│   │   │   ├── StudentDTO.java
│   │   │   ├── TeacherDTO.java
│   │   │   ├── ExamDTO.java
│   │   │   └── QuestionDTO.java
│   │   │
│   │   └── DB/                         # Database utilities
│   │       └── DatabaseConnection.java
│   │
│   └── DBconnection/
│       └── java.java                   # Main DB connection config
│
├── build/                          # Compiled classes (auto-generated)
├── lib/                            # External libraries
├── nbproject/                      # NetBeans project config
├── manifest.mf                     # JAR manifest
└── build.xml                       # Ant build script
```

#### Key Classes:

- **OnlineExamination.java**: Entry point of the application
- **LoginForm.java**: Handles user authentication for both students and teachers
- **StudentReg.java**: Manages student registration and validation
- **TeacherMaster.java**: Interface for teachers to create and manage exams
- **examFrame.java**: Student interface to take exams
- **DAO Classes**: Handle all database operations
- **DTO Classes**: Transfer data between layers

#### Database Connection:
- File: `DBconnection/java.java`
- Configuration:
  ```java
  url = "jdbc:mysql://localhost:3306/exam_portal"
  username = "root"
  password = "your_password"
  ```

---

### 2. examOnline/

**Status**: Alternative Implementation  
**Purpose**: Secondary exam system with similar functionality

#### Structure:
```
examOnline/
├── src/
│   ├── examonline/
│   │   ├── ExamOnline.java         # Main entry point
│   │   ├── LoginForm.java          # Login form
│   │   ├── StudentReg.java         # Student registration
│   │   ├── TeacherMasters.java     # Teacher interface
│   │   ├── examFrame.java          # Exam taking UI
│   │   └── uname.java              # Utilities
│   │
│   └── com/
│       ├── DAO/                    # Data Access Objects
│       ├── DTO/                    # Data Transfer Objects
│       └── DB/                     # Database classes
│
├── build/                          # Compiled output
├── lib/                            # Libraries
├── nbproject/
├── manifest.mf
└── build.xml
```

#### Purpose:
- Alternative implementation for different use cases
- Can be used for testing or advanced features
- Same database structure as OnlineExamination

---

### 3. test/

**Status**: Testing & Examples  
**Purpose**: Test modules and UI component examples

#### Structure:
```
test/
├── src/
│   ├── menu.java                   # Menu UI example with file operations
│   ├── menu.form                   # Menu GUI form
│   ├── radio.java                  # Radio button example
│   ├── radio.form                  # Radio button GUI
│   └── test/
│       └── Test.java               # Basic test example
│
├── build/                          # Compiled files
├── lib/                            # Libraries
├── nbproject/
├── manifest.mf
└── build.xml
```

#### Components:

**menu.java**:
- File → Open, Save operations
- Text editor example
- Menu bar implementation

**radio.java**:
- Radio button selection example
- Form handling patterns

**Test.java**:
- Basic Swing button example
- Event handling demonstration

---

### 4. Exam'/

**Status**: ⚠️ Deprecated/Legacy  
**Purpose**: Original exam module (consider using OnlineExamination instead)

#### Structure:
```
Exam'/
├── src/
│   └── exam/
│       ├── Exam.java              # Entry point (empty)
│       ├── TeacherMaster.java      # Teacher interface (legacy)
│       └── TeacherMaster.form      # GUI form
│
├── lib/
├── nbproject/
└── build.xml
```

#### Note:
- This module is not actively maintained
- Use `OnlineExamination` module for new features
- Can be removed in future versions

---

### 5. LoginForm/

**Status**: Standalone Component  
**Purpose**: Reusable login form component

#### Use Cases:
- Integrate into other projects
- Standalone authentication module
- Reference implementation for login UI

---

### 6. KUNAL APPLICATION/

**Status**: Template  
**Purpose**: Application template/starter project

#### Contains:
- Sample database connection code
- Basic structure for new modules
- Reference implementation

---

### 7. ONLINE EXAMINATION1/

**Status**: Alternative System  
**Purpose**: Another implementation variant

#### Use Cases:
- Extended features
- Different UI approach
- Performance testing

---

## Technology Stack

### Backend
- **Language**: Java (JDK 8+)
- **Database**: MySQL 5.7+
- **JDBC**: For database connectivity
- **Swing**: For GUI

### Build & Development
- **Build Tool**: Apache Ant
- **IDE**: NetBeans (recommended)
- **Version Control**: Git

### Database

#### Tables Structure:

1. **students**
   - student_id (PK)
   - username (UNIQUE)
   - password
   - email
   - full_name
   - registration_date

2. **teachers**
   - teacher_id (PK)
   - username (UNIQUE)
   - password
   - email
   - full_name
   - registration_date

3. **exams**
   - exam_id (PK)
   - exam_name
   - teacher_id (FK)
   - total_questions
   - duration_minutes
   - created_date

4. **questions**
   - question_id (PK)
   - exam_id (FK)
   - question_text
   - answer
   - created_date

5. **student_exam_attempts**
   - attempt_id (PK)
   - student_id (FK)
   - exam_id (FK)
   - submitted_answer
   - score
   - attempt_date

---

## Architecture Patterns

### MVC (Model-View-Controller)

```
Model Layer
├── DTO/          (Data Transfer Objects)
└── Entity classes

Controller Layer
├── DAO/          (Data Access Objects)
└── Business logic

View Layer
├── Swing JFrames
└── Form components
```

### Design Patterns Used

1. **DAO Pattern**: For database operations
2. **DTO Pattern**: For data transfer between layers
3. **Singleton Pattern**: Database connection management
4. **Observer Pattern**: Event handling in Swing

---

## Data Flow

### Student Login & Exam Flow

```
1. LoginForm.java
   ↓ (User enters credentials)
2. StudentDAO.validateCredentials()
   ↓ (Check in database)
3. ExamFrame.java
   ↓ (Display available exams)
4. Student selects exam
   ↓
5. examFrame.java
   ↓ (Shows questions)
6. Student answers questions
   ↓
7. Submit answers
   ↓
8. StudentExamAttemptDAO.saveAttempt()
   ↓ (Save to database)
9. Display results
```

### Teacher Management Flow

```
1. LoginForm.java
   ↓ (Teacher logs in)
2. TeacherMaster.java
   ↓ (Teacher dashboard)
3. Create Exam
   ↓
4. ExamDAO.createExam()
5. Add Questions
   ↓
6. QuestionDAO.addQuestion()
7. View Results
   ↓
8. StudentExamAttemptDAO.getAttempts()
```

---

## File Types Reference

### .java Files
- Source code files
- Contains class implementations
- One public class per file (convention)

### .form Files
- NetBeans GUI Designer files
- Auto-generated GUI layouts
- Visual form builder output
- Don't edit manually

### build.xml
- Ant build automation script
- Defines compilation targets
- Manages dependencies
- Specifies build options

### manifest.mf
- JAR manifest information
- Entry point class specification
- Version and build info

---

## Development Workflow

### Creating a New Feature

1. **Branch**: Create feature branch from main
2. **Code**: Implement in appropriate module
3. **Test**: Test manually in GUI
4. **Database**: Update schema if needed
5. **Document**: Add comments and update docs
6. **Review**: Create PR with description
7. **Merge**: Review and merge to main

### Adding a New Module

1. Copy structure from `OnlineExamination/`
2. Modify `package` names
3. Update build.xml
4. Configure database connection
5. Implement features
6. Add to documentation

---

## Building & Running

### Clean Build
```bash
cd OnlineExamination
ant clean
ant build
```

### Run Application
```bash
ant run
# or
java -cp build/classes:lib/* onlineexamination.OnlineExamination
```

### Create JAR
```bash
ant jar
```

---

## Troubleshooting

### Module-Specific Issues

**OnlineExamination**: 
- Check DBconnection/java.java for DB config
- Verify MySQL connection parameters

**examOnline**: 
- Same as OnlineExamination
- Check alternative DAO implementations

**test**: 
- Components are for learning only
- Don't use in production

---

## Future Improvements

- [ ] Refactor to Spring Boot framework
- [ ] Implement MVC web framework
- [ ] Add REST API
- [ ] Create mobile app
- [ ] Improve database design
- [ ] Add unit tests
- [ ] Implement logging framework
- [ ] Add authentication tokens

---

## Related Documentation

- [README.md](../README.md) - Project overview
- [CONTRIBUTING.md](../CONTRIBUTING.md) - Contribution guidelines
- [SETUP.md](./SETUP.md) - Detailed setup guide

---

**Last Updated**: December 2024  
**Maintainer**: Kunal
