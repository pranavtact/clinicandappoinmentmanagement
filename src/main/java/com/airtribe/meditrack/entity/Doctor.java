package com.airtribe.meditrack.entity;

/**
 * Doctor class - extends Person
 * Demonstrates inheritance, polymorphism
 */
public class Doctor extends Person {
    
    // Private fields specific to Doctor
    private Specialization specialization;
    private double consultationFee;
    private int yearsOfExperience;
    private boolean isAvailable;
    
    // Static counter for doctors
    private static int totalDoctors = 0;
    
    // Static block
    static {
        System.out.println("Doctor class loaded");
    }
    
    /**
     * Full constructor
     * Demonstrates super() and this keyword
     */
    public Doctor(String id, String name, int age, String phone, String email,
                  Specialization specialization, double consultationFee, int yearsOfExperience) {
        super(id, name, age, phone, email); // Call parent constructor
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.yearsOfExperience = yearsOfExperience;
        this.isAvailable = true;
        totalDoctors++;
    }
    
    /**
     * Simplified constructor
     * Demonstrates constructor overloading
     */
    public Doctor(String id, String name, Specialization specialization, double consultationFee) {
        this(id, name, 0, "", "", specialization, consultationFee, 0);
    }
    
    // Getters and Setters
    public Specialization getSpecialization() {
        return specialization;
    }
    
    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }
    
    public double getConsultationFee() {
        return consultationFee;
    }
    
    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }
    
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }
    
    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    public static int getTotalDoctors() {
        return totalDoctors;
    }
    
    /**
     * Override abstract method from MedicalEntity
     */
    @Override
    public String getEntityType() {
        return "Doctor";
    }
    
    /**
     * Override method from Person - demonstrates polymorphism
     */
    @Override
    public void displayInfo() {
        System.out.println("=== Doctor Information ===");
        System.out.println("ID: " + getId());
        super.displayInfo(); // Call parent's displayInfo
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: ₹" + consultationFee);
        System.out.println("Years of Experience: " + yearsOfExperience);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
    }
    
    /**
     * Business method - demonstrates type casting
     */
    public double calculateDiscountedFee(double discountPercent) {
        // Primitive type operations and casting
        int discount = (int) discountPercent; // Narrowing cast
        double discountAmount = consultationFee * (discount / 100.0);
        return consultationFee - discountAmount;
    }
    
    @Override
    public String toString() {
        return "Dr. " + getName() + " (" + specialization + ")";
    }
    
    /**
     * Method to convert to CSV format
     */
    public String toCSV() {
        return getId() + "," + getName() + "," + getAge() + "," + getPhone() + "," +
               getEmail() + "," + specialization.name() + "," + consultationFee + "," +
               yearsOfExperience + "," + isAvailable;
    }
    
    /**
     * Static factory method to create Doctor from CSV
     */
    public static Doctor fromCSV(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length >= 9) {
            Doctor doctor = new Doctor(
                parts[0].trim(),
                parts[1].trim(),
                Integer.parseInt(parts[2].trim()),
                parts[3].trim(),
                parts[4].trim(),
                Specialization.valueOf(parts[5].trim()),
                Double.parseDouble(parts[6].trim()),
                Integer.parseInt(parts[7].trim())
            );
            doctor.setAvailable(Boolean.parseBoolean(parts[8].trim()));
            return doctor;
        }
        return null;
    }
}
