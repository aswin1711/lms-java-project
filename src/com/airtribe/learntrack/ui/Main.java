package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Welcome to LearnTrack ===");
        
        while (true) {
            try {
                showMainMenu();
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        studentMenu();
                        break;
                    case 2:
                        courseMenu();
                        break;
                    case 3:
                        enrollmentMenu();
                        break;
                    case 4:
                        System.out.println("Thank you for using LearnTrack!");
                        return;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }
    
    private static void studentMenu() {
        while (true) {
            try {
                System.out.println("\n=== Student Management ===");
                System.out.println("1. Add Student");
                System.out.println("2. List Students");
                System.out.println("3. Update Student");
                System.out.println("4. Remove Student");
                System.out.println("5. Back to Main Menu");
                System.out.print("Choose an option: ");
                
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        listStudents();
                        break;
                    case 3:
                        updateStudent();
                        break;
                    case 4:
                        removeStudent();
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    
    private static void addStudent() {
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Email (optional): ");
        String email = scanner.nextLine();
        System.out.print("Batch: ");
        String batch = scanner.nextLine();
        
        if (email.trim().isEmpty()) {
            studentService.addStudent(firstName, lastName, batch);
        } else {
            studentService.addStudent(firstName, lastName, email, batch);
        }
        
        System.out.println("Student added successfully!");
    }
    
    private static void listStudents() {
        ArrayList<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        
        System.out.println("\n=== Students List ===");
        for (Student student : students) {
            System.out.println("ID: " + student.getId() + " | " + student.getDisplayName() + 
                             " | Email: " + (student.getEmail() != null ? student.getEmail() : "N/A"));
        }
    }
    
    private static void updateStudent() {
        try {
            System.out.print("Student ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("First Name: ");
            String firstName = scanner.nextLine();
            System.out.print("Last Name: ");
            String lastName = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Batch: ");
            String batch = scanner.nextLine();
            
            studentService.updateStudent(id, firstName, lastName, email, batch);
            System.out.println("Student updated successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    
    private static void removeStudent() {
        try {
            System.out.print("Student ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            studentService.removeStudent(id);
            System.out.println("Student removed successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    
    private static void courseMenu() {
        while (true) {
            try {
                System.out.println("\n=== Course Management ===");
                System.out.println("1. Add Course");
                System.out.println("2. List Courses");
                System.out.println("3. Update Course");
                System.out.println("4. Remove Course");
                System.out.println("5. Back to Main Menu");
                System.out.print("Choose an option: ");
                
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        addCourse();
                        break;
                    case 2:
                        listCourses();
                        break;
                    case 3:
                        updateCourse();
                        break;
                    case 4:
                        removeCourse();
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    
    private static void addCourse() {
        System.out.print("Course Name: ");
        String courseName = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Duration (weeks): ");
        int duration = Integer.parseInt(scanner.nextLine());
        
        courseService.addCourse(courseName, description, duration);
        System.out.println("Course added successfully!");
    }
    
    private static void listCourses() {
        ArrayList<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        
        System.out.println("\n=== Courses List ===");
        for (Course course : courses) {
            System.out.println("ID: " + course.getId() + " | " + course.getCourseName() + 
                             " | Duration: " + course.getDurationInWeeks() + " weeks");
        }
    }
    
    private static void updateCourse() {
        try {
            System.out.print("Course ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Course Name: ");
            String courseName = scanner.nextLine();
            System.out.print("Description: ");
            String description = scanner.nextLine();
            System.out.print("Duration (weeks): ");
            int duration = Integer.parseInt(scanner.nextLine());
            
            courseService.updateCourse(id, courseName, description, duration);
            System.out.println("Course updated successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    
    private static void removeCourse() {
        try {
            System.out.print("Course ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            courseService.removeCourse(id);
            System.out.println("Course removed successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    
    private static void enrollmentMenu() {
        while (true) {
            try {
                System.out.println("\n=== Enrollment Management ===");
                System.out.println("1. Enroll Student");
                System.out.println("2. List Enrollments");
                System.out.println("3. Cancel Enrollment");
                System.out.println("4. Complete Enrollment");
                System.out.println("5. Back to Main Menu");
                System.out.print("Choose an option: ");
                
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        enrollStudent();
                        break;
                    case 2:
                        listEnrollments();
                        break;
                    case 3:
                        cancelEnrollment();
                        break;
                    case 4:
                        completeEnrollment();
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    
    private static void enrollStudent() {
        System.out.print("Student ID: ");
        int studentId = Integer.parseInt(scanner.nextLine());
        System.out.print("Course ID: ");
        int courseId = Integer.parseInt(scanner.nextLine());
        
        enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Student enrolled successfully!");
    }
    
    private static void listEnrollments() {
        ArrayList<Enrollment> enrollments = enrollmentService.listEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }
        
        System.out.println("\n=== Enrollments List ===");
        for (Enrollment enrollment : enrollments) {
            System.out.println("ID: " + enrollment.getId() + 
                             " | Student ID: " + enrollment.getStudentId() + 
                             " | Course ID: " + enrollment.getCourseId() + 
                             " | Status: " + enrollment.getStatus() + 
                             " | Date: " + enrollment.getEnrollmentDate());
        }
    }
    
    private static void cancelEnrollment() {
        try {
            System.out.print("Enrollment ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            enrollmentService.cancelEnrollment(id);
            System.out.println("Enrollment cancelled successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    
    private static void completeEnrollment() {
        try {
            System.out.print("Enrollment ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            enrollmentService.completeEnrollment(id);
            System.out.println("Enrollment completed successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}