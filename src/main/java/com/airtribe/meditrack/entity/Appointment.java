package com.airtribe.meditrack.entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Appointment class - implements Cloneable for deep copying
 * Demonstrates composition and cloning
 */
public class Appointment extends MedicalEntity implements Cloneable {
    
    // Private fields - demonstrates encapsulation
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime appointmentDateTime;
    private AppointmentStatus status;
    private String notes;
    
    // Static counter
    private static int totalAppointments = 0;
    
    // Static block
    static {
        System.out.println("Appointment class loaded");
    }
    
    /**
     * Constructor
     */
    public Appointment(String id, Patient patient, Doctor doctor, LocalDateTime appointmentDateTime) {
        super(id);
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDateTime = appointmentDateTime;
        this.status = AppointmentStatus.PENDING;
        this.notes = "";
        totalAppointments++;
    }
    
    // Getters and Setters
    public Patient getPatient() {
        return patient;
    }
    
    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    
    public Doctor getDoctor() {
        return doctor;
    }
    
    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }
    
    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }
    
    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }
    
    public AppointmentStatus getStatus() {
        return status;
    }
    
    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public static int getTotalAppointments() {
        return totalAppointments;
    }
    
    @Override
    public String getEntityType() {
        return "Appointment";
    }
    
    @Override
    public void displayInfo() {
        System.out.println("=== Appointment Information ===");
        System.out.println("ID: " + getId());
        System.out.println("Patient: " + patient.getName() + " (ID: " + patient.getId() + ")");
        System.out.println("Doctor: Dr. " + doctor.getName() + " (" + doctor.getSpecialization() + ")");
        System.out.println("Date & Time: " + appointmentDateTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
        System.out.println("Status: " + status);
        if (!notes.isEmpty()) {
            System.out.println("Notes: " + notes);
        }
    }
    
    /**
     * Deep copy implementation - demonstrates Cloneable
     */
    @Override
    public Appointment clone() {
        try {
            Appointment cloned = (Appointment) super.clone();
            // Deep copy the nested objects
            cloned.patient = this.patient.clone();
            // Doctor is not cloned as it's typically shared
            // LocalDateTime is immutable, so no need to clone
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }
    
    /**
     * Convert to CSV format
     */
    public String toCSV() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return getId() + "," + patient.getId() + "," + doctor.getId() + "," +
               appointmentDateTime.format(formatter) + "," + status.name() + "," +
               notes.replace(",", ";"); // Replace commas in notes
    }
    
    @Override
    public String toString() {
        return "Appointment [ID=" + getId() + ", Patient=" + patient.getName() +
               ", Doctor=" + doctor.getName() + ", DateTime=" + appointmentDateTime +
               ", Status=" + status + "]";
    }
}
