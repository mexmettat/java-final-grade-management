# Student Grade Management System (CE445)

A robust Java-based Command Line Interface (CLI) application developed as a term project for the **CE445 Java Programming** course. This system provides an end-to-end solution for managing academic departments, student records, and automated GPA calculations based on ECTS weights.

## 🚀 Key Features

* **Robust Input Validation:** Utilizes Regular Expressions (Regex) and `try-catch` blocks to handle invalid entries (e.g., preventing numbers in name fields or letters in ID fields).
* **ECTS-Weighted Calculation:** Implements a precise mathematical engine to calculate GPA by weighting grades against European Credit Transfer System (ECTS) values.
* **Strict Date Handling:** Uses `SimpleDateFormat` with `setLenient(false)` to enforce valid calendar dates (e.g., rejecting 32/01/2026).
* **Dynamic Collections:** Leverages `ArrayList` for flexible data storage and `HashMap` to link Course objects with numerical grades.
* **File Persistence:** Automatically generates a `results.txt` file to store the final ranking and department information permanently.

## 🛠️ Technologies & Concepts

* **Language:** Java (JDK 8+)
* **Principles:** Object-Oriented Programming (Encapsulation, Composition)
* **Data Structures:** Lists, Maps, and Custom Objects
* **I/O Operations:** Console Scanner and File Writing (PrintWriter)

## 📁 Project Structure

* `GradeManagementApp.java`: The central controller containing the main workflow and validation logic.
* `Student.java`: Data model for student profiles and their grade records.
* `Course.java`: Data model for lessons, including ECTS and course codes.
* `Department.java`: Represents the academic department information.

## 📋 How to Use

1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/mexmettat/java-final-grade-management.git](https://github.com/mexmettat/java-final-grade-management.git)
    ```
2.  **Compile the Project:**
    ```bash
    javac *.java
    ```
3.  **Run the Application:**
    ```bash
    java GradeManagementApp
    ```
4.  **Workflow:**
    * Enter Department details.
    * Enter Students (type `end` to stop).
    * Enter Courses (type `end` to stop).
    * Enter Letter Grades (AA, BA, etc.) for each student.
    * View the final ranking on the console and check `results.txt`.

## 📊 Sample Output (results.txt)
```text
DEPARTMENT: Computer Engineering
WEB: www.duzce.edu.tr
-------------------------------------------
FINAL STUDENT RANKING:
1. Erdenay Cubukcu - GPA: 3,30
2. Mehmet TAT - GPA: 3,23
3. Zeynep Nevra Kurt - GPA: 2,91
