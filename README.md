# LearnTrack - Student & Course Management System

A console-based Student & Course Management System built using Core Java to demonstrate fundamental OOP concepts and Java programming skills.

## Features

- **Student Management**: Add, update, remove, and list students
- **Course Management**: Add, update, remove, and list courses  
- **Enrollment Management**: Enroll students in courses, track enrollment status
- **Exception Handling**: Custom exceptions for better error management
- **Clean Architecture**: Separation of concerns with entity, service, and UI layers

## Project Structure

```
src/com/airtribe/learntrack/
├── entity/          # Data models (Student, Course, Enrollment, Person, Trainer)
├── service/         # Business logic (StudentService, CourseService, EnrollmentService)
├── ui/              # User interface (Main.java)
├── exception/       # Custom exceptions
└── util/            # Utility classes (IdGenerator)
```

## Key Learning Objectives Demonstrated

### OOP Concepts
- **Encapsulation**: Private fields with public getters/setters
- **Inheritance**: Student and Trainer extend Person base class
- **Polymorphism**: Method overriding in getDisplayName()
- **Constructor Overloading**: Multiple constructors in Student class

### Java Fundamentals
- Package structure and access modifiers
- Static vs instance members (IdGenerator utility)
- Collections (ArrayList for data storage)
- Exception handling with try-catch blocks
- Control flow with loops and conditionals

## How to Run

1. Compile the project:
   ```bash
   javac -d . src/com/airtribe/learntrack/ui/Main.java
   ```

2. Run the application:
   ```bash
   java com.airtribe.learntrack.ui.Main
   ```

## Usage

The application provides a menu-driven interface with the following options:

1. **Student Management**
   - Add new students (with or without email)
   - List all active students
   - Update student information
   - Remove students (soft delete)

2. **Course Management**
   - Add new courses
   - List all active courses
   - Update course information
   - Remove courses (soft delete)

3. **Enrollment Management**
   - Enroll students in courses
   - List all enrollments
   - Cancel enrollments
   - Mark enrollments as completed

## Technical Highlights

- **Method Overloading**: StudentService has multiple addStudent methods
- **Static Utility**: IdGenerator provides unique IDs across the application
- **Exception Handling**: Custom exceptions for entity not found and invalid input
- **Data Persistence**: In-memory storage using ArrayList collections
- **Clean Code**: Modular design with clear separation of responsibilities

## Contributing

To contribute to this project:

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Make your changes and commit: `git commit -m "Add your feature"`
4. Push to the branch: `git push origin feature/your-feature`
5. Create a Pull Request at: **https://github.com/aswin1711/lms-java-project/compare**