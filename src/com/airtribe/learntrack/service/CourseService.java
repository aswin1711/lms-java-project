package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;

public class CourseService {
    private ArrayList<Course> courses;
    
    public CourseService() {
        this.courses = new ArrayList<>();
    }
    
    public void addCourse(Course course) {
        courses.add(course);
    }
    
    public void addCourse(String courseName, String description, int durationInWeeks) {
        Course course = new Course(courseName, description, durationInWeeks);
        courses.add(course);
    }
    
    public void removeCourse(int courseId) throws EntityNotFoundException {
        Course course = findCourseById(courseId);
        if (course != null) {
            course.setActive(false);
        } else {
            throw new EntityNotFoundException("Course with ID " + courseId + " not found");
        }
    }
    
    public void updateCourse(int courseId, String courseName, String description, int durationInWeeks) throws EntityNotFoundException {
        Course course = findCourseById(courseId);
        if (course != null) {
            course.setCourseName(courseName);
            course.setDescription(description);
            course.setDurationInWeeks(durationInWeeks);
        } else {
            throw new EntityNotFoundException("Course with ID " + courseId + " not found");
        }
    }
    
    public ArrayList<Course> listCourses() {
        ArrayList<Course> activeCourses = new ArrayList<>();
        for (Course course : courses) {
            if (course.isActive()) {
                activeCourses.add(course);
            }
        }
        return activeCourses;
    }
    
    public Course findCourseById(int courseId) {
        for (Course course : courses) {
            if (course.getId() == courseId && course.isActive()) {
                return course;
            }
        }
        return null;
    }
}