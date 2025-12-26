package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;

public class EnrollmentService {
    private ArrayList<Enrollment> enrollments;
    
    public EnrollmentService() {
        this.enrollments = new ArrayList<>();
    }
    
    public void enrollStudent(int studentId, int courseId) {
        Enrollment enrollment = new Enrollment(studentId, courseId);
        enrollments.add(enrollment);
    }
    
    public void cancelEnrollment(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (enrollment != null) {
            enrollment.setStatus("CANCELLED");
        } else {
            throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found");
        }
    }
    
    public void completeEnrollment(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (enrollment != null) {
            enrollment.setStatus("COMPLETED");
        } else {
            throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found");
        }
    }
    
    public ArrayList<Enrollment> listEnrollments() {
        return new ArrayList<>(enrollments);
    }
    
    public ArrayList<Enrollment> getEnrollmentsByStudent(int studentId) {
        ArrayList<Enrollment> studentEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                studentEnrollments.add(enrollment);
            }
        }
        return studentEnrollments;
    }
    
    public Enrollment findEnrollmentById(int enrollmentId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == enrollmentId) {
                return enrollment;
            }
        }
        return null;
    }
}