package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;

public class StudentService {
    private ArrayList<Student> students;
    
    public StudentService() {
        this.students = new ArrayList<>();
    }
    
    public void addStudent(Student student) {
        students.add(student);
    }
    
    // Method overloading - add student with basic info
    public void addStudent(String firstName, String lastName, String batch) {
        Student student = new Student(firstName, lastName, batch);
        students.add(student);
    }
    
    // Method overloading - add student with email
    public void addStudent(String firstName, String lastName, String email, String batch) {
        Student student = new Student(firstName, lastName, email, batch);
        students.add(student);
    }
    
    public void removeStudent(int studentId) throws EntityNotFoundException {
        Student student = findStudentById(studentId);
        if (student != null) {
            student.setActive(false);
        } else {
            throw new EntityNotFoundException("Student with ID " + studentId + " not found");
        }
    }
    
    public void updateStudent(int studentId, String firstName, String lastName, String email, String batch) throws EntityNotFoundException {
        Student student = findStudentById(studentId);
        if (student != null) {
            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setEmail(email);
            student.setBatch(batch);
        } else {
            throw new EntityNotFoundException("Student with ID " + studentId + " not found");
        }
    }
    
    public ArrayList<Student> listStudents() {
        ArrayList<Student> activeStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.isActive()) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }
    
    public Student findStudentById(int studentId) {
        for (Student student : students) {
            if (student.getId() == studentId && student.isActive()) {
                return student;
            }
        }
        return null;
    }
}