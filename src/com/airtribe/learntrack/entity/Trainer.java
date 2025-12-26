package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

public class Trainer extends Person {
    private String specialization;
    
    public Trainer() {
        super();
    }
    
    public Trainer(String firstName, String lastName, String email, String specialization) {
        super(IdGenerator.getNextStudentId(), firstName, lastName, email);
        this.specialization = specialization;
    }
    
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Trainer - " + specialization + ")";
    }
    
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
}