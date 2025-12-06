# API Documentation - Exam Portal

Reference documentation for the DAO and DTO classes used in the Exam Portal application.

## Table of Contents

1. [DAO Classes](#dao-classes)
2. [DTO Classes](#dto-classes)
3. [Database Connection](#database-connection)
4. [Usage Examples](#usage-examples)

---

## DAO Classes

Data Access Objects handle all database operations using JDBC.

### StudentDAO

Manages student-related database operations.

#### Methods

**`boolean register(StudentDTO student)`**
- Registers a new student
- Parameters: StudentDTO with username, password, email, full_name
- Returns: true if successful
- Throws: SQLException

Example:
```java
StudentDTO student = new StudentDTO();
student.setUsername("john_doe");
student.setPassword("password123");
student.setEmail("john@example.com");
student.setFullName("John Doe");

StudentDAO dao = new StudentDAO();
boolean success = dao.register(student);
```

**`StudentDTO login(String username, String password)`**
- Validates student credentials
- Parameters: username, password
- Returns: StudentDTO if valid, null if invalid
- Usage: Login validation

**`boolean updateStudent(StudentDTO student)`**
- Updates student information
- Parameters: StudentDTO with updated values
- Returns: true if successful

**`StudentDTO getStudentById(int id)`**
- Retrieves student by ID
- Parameters: student_id
- Returns: StudentDTO object

**`List<StudentDTO> getAllStudents()`**
- Retrieves all students
- Returns: List of StudentDTO objects

**`boolean deleteStudent(int id)`**
- Deletes student record
- Parameters: student_id
- Returns: true if successful

---

### TeacherDAO

Manages teacher-related database operations.

#### Methods

**`boolean register(TeacherDTO teacher)`**
- Registers a new teacher
- Parameters: TeacherDTO with credentials
- Returns: true if successful

**`TeacherDTO login(String username, String password)`**
- Validates teacher credentials
- Parameters: username, password
- Returns: TeacherDTO if valid

**`TeacherDTO getTeacherById(int id)`**
- Retrieves teacher by ID
- Parameters: teacher_id
- Returns: TeacherDTO object

**`List<TeacherDTO> getAllTeachers()`**
- Retrieves all teachers
- Returns: List of TeacherDTO objects

---

### ExamDAO

Manages exam-related database operations.

#### Methods

**`int createExam(ExamDTO exam)`**
- Creates new exam
- Parameters: ExamDTO with exam details
- Returns: exam_id of created exam
- Throws: SQLException

**`ExamDTO getExamById(int id)`**
- Retrieves exam by ID
- Parameters: exam_id
- Returns: ExamDTO object

**`List<ExamDTO> getExamsByTeacher(int teacherId)`**
- Gets all exams created by teacher
- Parameters: teacher_id
- Returns: List of ExamDTO objects

**`List<ExamDTO> getAllExams()`**
- Retrieves all exams
- Returns: List of all ExamDTO objects

**`boolean updateExam(ExamDTO exam)`**
- Updates exam details
- Parameters: ExamDTO with updated values
- Returns: true if successful

**`boolean deleteExam(int id)`**
- Deletes exam
- Parameters: exam_id
- Returns: true if successful

---

### QuestionDAO

Manages question-related database operations.

#### Methods

**`int addQuestion(QuestionDTO question)`**
- Adds new question to exam
- Parameters: QuestionDTO with question details
- Returns: question_id of added question

**`QuestionDTO getQuestionById(int id)`**
- Retrieves question by ID
- Parameters: question_id
- Returns: QuestionDTO object

**`List<QuestionDTO> getQuestionsByExam(int examId)`**
- Gets all questions in exam
- Parameters: exam_id
- Returns: List of QuestionDTO objects

**`boolean updateQuestion(QuestionDTO question)`**
- Updates question details
- Parameters: QuestionDTO with updates
- Returns: true if successful

**`boolean deleteQuestion(int id)`**
- Deletes question
- Parameters: question_id
- Returns: true if successful

**`int getTotalQuestions(int examId)`**
- Gets question count for exam
- Parameters: exam_id
- Returns: Total number of questions

---

### StudentExamAttemptDAO

Manages student exam attempts and scoring.

#### Methods

**`int submitAttempt(StudentExamAttemptDTO attempt)`**
- Submits student exam attempt
- Parameters: StudentExamAttemptDTO with answers
- Returns: attempt_id

**`StudentExamAttemptDTO getAttempt(int attemptId)`**
- Retrieves attempt details
- Parameters: attempt_id
- Returns: StudentExamAttemptDTO object

**`List<StudentExamAttemptDTO> getStudentAttempts(int studentId)`**
- Gets all attempts by student
- Parameters: student_id
- Returns: List of StudentExamAttemptDTO objects

**`List<StudentExamAttemptDTO> getExamAttempts(int examId)`**
- Gets all attempts for exam
- Parameters: exam_id
- Returns: List of StudentExamAttemptDTO objects

**`int calculateScore(int attemptId, int correctCount)`**
- Calculates and saves score
- Parameters: attemptId, correctCount
- Returns: final score

**`double getAverageScore(int examId)`**
- Gets average score for exam
- Parameters: exam_id
- Returns: Average score

---

## DTO Classes

Data Transfer Objects carry data between layers.

### StudentDTO

Represents student data.

#### Properties

```java
private int studentId;
private String username;
private String password;
private String email;
private String fullName;
private java.util.Date registrationDate;
```

#### Getters/Setters

```java
// ID
public int getStudentId()
public void setStudentId(int studentId)

// Username
public String getUsername()
public void setUsername(String username)

// Password
public String getPassword()
public void setPassword(String password)

// Email
public String getEmail()
public void setEmail(String email)

// Full Name
public String getFullName()
public void setFullName(String fullName)

// Registration Date
public Date getRegistrationDate()
public void setRegistrationDate(Date date)
```

---

### TeacherDTO

Represents teacher data.

#### Properties

```java
private int teacherId;
private String username;
private String password;
private String email;
private String fullName;
private java.util.Date registrationDate;
```

#### Getters/Setters

Similar to StudentDTO with `teacherId` instead of `studentId`.

---

### ExamDTO

Represents exam data.

#### Properties

```java
private int examId;
private String examName;
private int teacherId;
private int totalQuestions;
private int durationMinutes;
private java.util.Date createdDate;
```

#### Getters/Setters

```java
public int getExamId()
public void setExamId(int examId)

public String getExamName()
public void setExamName(String examName)

public int getTeacherId()
public void setTeacherId(int teacherId)

public int getTotalQuestions()
public void setTotalQuestions(int count)

public int getDurationMinutes()
public void setDurationMinutes(int duration)

public Date getCreatedDate()
public void setCreatedDate(Date date)
```

---

### QuestionDTO

Represents question data.

#### Properties

```java
private int questionId;
private int examId;
private String questionText;
private String answer;
private java.util.Date createdDate;
```

#### Getters/Setters

```java
public int getQuestionId()
public void setQuestionId(int id)

public int getExamId()
public void setExamId(int examId)

public String getQuestionText()
public void setQuestionText(String text)

public String getAnswer()
public void setAnswer(String answer)

public Date getCreatedDate()
public void setCreatedDate(Date date)
```

---

### StudentExamAttemptDTO

Represents student exam attempt data.

#### Properties

```java
private int attemptId;
private int studentId;
private int examId;
private String submittedAnswer;
private int score;
private java.util.Date attemptDate;
```

#### Getters/Setters

```java
public int getAttemptId()
public void setAttemptId(int id)

public int getStudentId()
public void setStudentId(int studentId)

public int getExamId()
public void setExamId(int examId)

public String getSubmittedAnswer()
public void setSubmittedAnswer(String answer)

public int getScore()
public void setScore(int score)

public Date getAttemptDate()
public void setAttemptDate(Date date)
```

---

## Database Connection

### DatabaseConnection Class

Manages MySQL JDBC connections.

#### Configuration

```java
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/exam_portal";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
}
```

#### Methods

**`static Connection getConnection()`**
- Establishes database connection
- Returns: Connection object
- Throws: ClassNotFoundException, SQLException

**`static void closeConnection(Connection conn)`**
- Closes database connection
- Parameters: Connection object
- Handles cleanup and resource release

#### Usage

```java
Connection conn = null;
try {
    conn = DatabaseConnection.getConnection();
    // Use connection for database operations
} catch (SQLException e) {
    e.printStackTrace();
} finally {
    if (conn != null) {
        DatabaseConnection.closeConnection(conn);
    }
}
```

---

## Usage Examples

### Example 1: Student Registration

```java
// Create student object
StudentDTO student = new StudentDTO();
student.setUsername("alice");
student.setPassword("secure123");
student.setEmail("alice@example.com");
student.setFullName("Alice Johnson");

// Register student
StudentDAO studentDAO = new StudentDAO();
boolean registered = studentDAO.register(student);

if (registered) {
    System.out.println("Registration successful!");
} else {
    System.out.println("Registration failed!");
}
```

### Example 2: Teacher Login

```java
// Login attempt
TeacherDAO teacherDAO = new TeacherDAO();
TeacherDTO teacher = teacherDAO.login("teacher1", "pass123");

if (teacher != null) {
    System.out.println("Login successful!");
    System.out.println("Teacher: " + teacher.getFullName());
} else {
    System.out.println("Invalid credentials!");
}
```

### Example 3: Create Exam

```java
// Create exam
ExamDTO exam = new ExamDTO();
exam.setExamName("Advanced Java Programming");
exam.setTeacherId(1);
exam.setTotalQuestions(20);
exam.setDurationMinutes(60);

// Save to database
ExamDAO examDAO = new ExamDAO();
int examId = examDAO.createExam(exam);

System.out.println("Exam created with ID: " + examId);
```

### Example 4: Add Question

```java
// Create question
QuestionDTO question = new QuestionDTO();
question.setExamId(1);
question.setQuestionText("What is Java?");
question.setAnswer("A programming language");

// Save to database
QuestionDAO questionDAO = new QuestionDAO();
int questionId = questionDAO.addQuestion(question);

System.out.println("Question added with ID: " + questionId);
```

### Example 5: Submit Exam Attempt

```java
// Create attempt
StudentExamAttemptDTO attempt = new StudentExamAttemptDTO();
attempt.setStudentId(1);
attempt.setExamId(1);
attempt.setSubmittedAnswer("A programming language");
attempt.setScore(1);

// Save attempt
StudentExamAttemptDAO attemptDAO = new StudentExamAttemptDAO();
int attemptId = attemptDAO.submitAttempt(attempt);

System.out.println("Attempt submitted with ID: " + attemptId);
```

### Example 6: Get All Exams for Teacher

```java
// Get exams
ExamDAO examDAO = new ExamDAO();
List<ExamDTO> exams = examDAO.getExamsByTeacher(1);

// Display results
for (ExamDTO exam : exams) {
    System.out.println("Exam: " + exam.getExamName());
    System.out.println("Questions: " + exam.getTotalQuestions());
    System.out.println("Duration: " + exam.getDurationMinutes() + " minutes");
}
```

### Example 7: Get Questions for Exam

```java
// Get questions
QuestionDAO questionDAO = new QuestionDAO();
List<QuestionDTO> questions = questionDAO.getQuestionsByExam(1);

// Display results
for (QuestionDTO question : questions) {
    System.out.println(question.getQuestionText());
}
```

### Example 8: Calculate Exam Score

```java
// Get student attempts
StudentExamAttemptDAO attemptDAO = new StudentExamAttemptDAO();
List<StudentExamAttemptDTO> attempts = attemptDAO.getStudentAttempts(1);

// Calculate average
double avgScore = attemptDAO.getAverageScore(1);
System.out.println("Average score: " + avgScore);
```

---

## Error Handling

### Common Exceptions

**SQLException**
- Database operation failed
- Handle connection errors
- Check SQL syntax

```java
try {
    // Database operation
} catch (SQLException e) {
    System.err.println("Database error: " + e.getMessage());
}
```

**ClassNotFoundException**
- MySQL driver not found
- Add JDBC driver to classpath

```java
try {
    Class.forName("com.mysql.cj.jdbc.Driver");
} catch (ClassNotFoundException e) {
    System.err.println("Driver not found: " + e.getMessage());
}
```

---

## Best Practices

1. **Always close connections**
   ```java
   try {
       // Database operation
   } finally {
       if (conn != null) {
           conn.close();
       }
   }
   ```

2. **Use parameterized queries** (prepared statements)
   - Prevent SQL injection
   - Improve performance

3. **Handle exceptions properly**
   - Log errors
   - Provide meaningful messages

4. **Validate input data**
   - Before saving to database
   - Use DTO objects

5. **Use connection pooling**
   - For better performance
   - Manage resources efficiently

---

**Last Updated**: December 2024  
**Version**: 1.0
