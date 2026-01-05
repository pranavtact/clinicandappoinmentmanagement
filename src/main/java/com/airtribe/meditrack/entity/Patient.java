package com.airtribe.meditrack.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * Patient class - extends Person, implements Cloneable
 * Demonstrates inheritance, polymorphism, and deep copying
 */
public class Patient extends Person implements Cloneable {
    
    // Private fields
    private String bloodGroup;
    private List<String> medicalHistory;
    private String address;
    
    // Static counter
    private static int totalPatients = 0;
    
    // Static block
    static {
        System.out.println("Patient class loaded");
    }
    
    /**
     * Full constructor
     */
    public Patient(String id, String name, int age, String phone, String email,
                   String bloodGroup, String address) {
        super(id, name, age, phone, email);
        this.bloodGroup = bloodGroup;
        this.address = address;
        this.medicalHistory = new ArrayList<>();
        totalPatients++;
    }
    
    /**
     * Simplified constructor - demonstrates constructor overloading
     */
    public Patient(String id, String name, int age) {
        this(id, name, age, "", "", "", "");
    }
    
    // Getters and Setters
    public String getBloodGroup() {
        return bloodGroup;
    }
    
    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }
    
    public List<String> getMedicalHistory() {
        return medicalHistory;
    }
    
    public void setMedicalHistory(List<String> medicalHistory) {
        this.medicalHistory = medicalHistory;
    }
    
    public void addMedicalHistory(String history) {
        this.medicalHistory.add(history);
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public static int getTotalPatients() {
        return totalPatients;
    }
    
    @Override
    public String getEntityType() {
        return "Patient";
    }
    
    /**
     * Override displayInfo - demonstrates polymorphism
     */
    @Override
    public void displayInfo() {
        System.out.println("=== Patient Information ===");
        System.out.println("ID: " + getId());
        super.displayInfo();
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Address: " + address);
        if (!medicalHistory.isEmpty()) {
            System.out.println("Medical History: " + String.join(", ", medicalHistory));
        }
    }
    
    /**
     * Deep copy implementation - demonstrates Cloneable interface
     */
    @Override
    public Patient clone() {
        try {
            Patient cloned = (Patient) super.clone();
            // Deep copy the mutable list
            cloned.medicalHistory = new ArrayList<>(this.medicalHistory);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }
    
    /**
     * Convert to CSV format
     */
    public String toCSV() {
        String historyStr = String.join(";", medicalHistory);
        return getId() + "," + getName() + "," + getAge() + "," + getPhone() + "," +
               getEmail() + "," + bloodGroup + "," + address + "," + historyStr;
    }
    
    /**
     * Create Patient from CSV
     */
    public static Patient fromCSV(String csvLine) {
        String[] parts = csvLine.split(",", 8); // Limit to 8 parts
        if (parts.length >= 7) {
            Patient patient = new Patient(
                parts[0].trim(),
                parts[1].trim(),
                Integer.parseInt(parts[2].trim()),
                parts[3].trim(),
                parts[4].trim(),
                parts[5].trim(),
                parts[6].trim()
            );
            // Add medical history if present
            if (parts.length == 8 && !parts[7].trim().isEmpty()) {
                String[] history = parts[7].split(";");
                for (String h : history) {
                    patient.addMedicalHistory(h.trim());
                }
            }
            return patient;
        }
        return null;
    }
    
    @Override
    public String toString() {
        return getName() + " (ID: " + getId() + ")";
    }
}
