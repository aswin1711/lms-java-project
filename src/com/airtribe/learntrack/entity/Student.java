package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

public class Student extends Person {
    private String batch;
    private boolean active;
    
    // Default constructor
    public Student() {
        super();
        this.active = true;
    }
    
    // Constructor without email (constructor overloading)
    public Student(String firstName, String lastName, String batch) {
        super(IdGenerator.getNextStudentId(), firstName, lastName, null);
        this.batch = batch;
        this.active = true;
    }
    
    // Constructor with email (constructor overloading)
    public Student(String firstName, String lastName, String email, String batch) {
        super(IdGenerator.getNextStudentId(), firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }
    
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Student - " + batch + ")";
    }
    
    // Getters and Setters
    public String getBatch() { return batch; }
    public void setBatch(String batch) { this.batch = batch; }
    
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}