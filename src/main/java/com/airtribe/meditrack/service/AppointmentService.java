package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.*;
import com.airtribe.meditrack.constants.Constants;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * AppointmentService - Service layer for Appointment operations
 * Demonstrates business logic, Observer pattern, and Factory pattern
 */
public class AppointmentService {
    
    private final DataStore<Appointment> appointmentStore;
    private final IdGenerator idGenerator;
    private final List<AppointmentObserver> observers;
    
    /**
     * Constructor
     */
    public AppointmentService() {
        this.appointmentStore = new DataStore<>("Appointment");
        this.idGenerator = IdGenerator.getInstance();
        this.observers = new ArrayList<>();
    }
    
    /**
     * Create appointment (CREATE)
     */
    public Appointment createAppointment(Patient patient, Doctor doctor, 
                                        LocalDateTime dateTime) throws InvalidDataException {
        // Validate
        if (patient == null) {
            throw new InvalidDataException("Patient cannot be null");
        }
        if (doctor == null) {
            throw new InvalidDataException("Doctor cannot be null");
        }
        if (dateTime == null) {
            throw new InvalidDataException("DateTime cannot be null");
        }
        if (!DateUtil.isFuture(dateTime)) {
            throw new InvalidDataException("Appointment must be in the future");
        }
        if (!doctor.isAvailable()) {
            throw new InvalidDataException("Doctor is not available");
        }
        
        // Generate ID
        String id = idGenerator.generateAppointmentId();
        
        // Create appointment
        Appointment appointment = new Appointment(id, patient, doctor, dateTime);
        
        // Store
        appointmentStore.put(id, appointment);
        
        System.out.println("✓ Appointment created: " + id);
        
        // Notify observers (Observer pattern)
        notifyObservers(appointment, "created");
        
        return appointment;
    }
    
    /**
     * Get appointment by ID (READ)
     */
    public Appointment getAppointment(String id) throws AppointmentNotFoundException {
        Appointment appointment = appointmentStore.get(id);
        if (appointment == null) {
            throw new AppointmentNotFoundException("Appointment not found: " + id);
        }
        return appointment;
    }
    
    /**
     * Update appointment status
     */
    public void updateAppointmentStatus(String id, AppointmentStatus status) 
            throws AppointmentNotFoundException {
        Appointment appointment = getAppointment(id);
        AppointmentStatus oldStatus = appointment.getStatus();
        appointment.setStatus(status);
        
        System.out.println("✓ Appointment " + id + " status updated: " + 
                         oldStatus + " -> " + status);
        
        // Notify observers
        notifyObservers(appointment, "status_updated");
    }
    
    /**
     * Confirm appointment
     */
    public void confirmAppointment(String id) throws AppointmentNotFoundException {
        updateAppointmentStatus(id, AppointmentStatus.CONFIRMED);
    }
    
    /**
     * Cancel appointment
     */
    public void cancelAppointment(String id) throws AppointmentNotFoundException {
        updateAppointmentStatus(id, AppointmentStatus.CANCELLED);
        notifyObservers(getAppointment(id), "cancelled");
    }
    
    /**
     * Complete appointment
     */
    public void completeAppointment(String id) throws AppointmentNotFoundException {
        updateAppointmentStatus(id, AppointmentStatus.COMPLETED);
    }
    
    /**
     * Delete appointment
     */
    public boolean deleteAppointment(String id) {
        Appointment removed = appointmentStore.remove(id);
        if (removed != null) {
            System.out.println("✓ Appointment deleted: " + id);
            notifyObservers(removed, "deleted");
            return true;
        }
        return false;
    }
    
    /**
     * Get all appointments
     */
    public List<Appointment> getAllAppointments() {
        return appointmentStore.getAll();
    }
    
    /**
     * Get appointments for a patient
     */
    public List<Appointment> getAppointmentsByPatient(String patientId) {
        return appointmentStore.getAll().stream()
                .filter(a -> a.getPatient().getId().equals(patientId))
                .collect(Collectors.toList());
    }
    
    /**
     * Get appointments for a doctor
     */
    public List<Appointment> getAppointmentsByDoctor(String doctorId) {
        return appointmentStore.getAll().stream()
                .filter(a -> a.getDoctor().getId().equals(doctorId))
                .collect(Collectors.toList());
    }
    
    /**
     * Get appointments by status
     */
    public List<Appointment> getAppointmentsByStatus(AppointmentStatus status) {
        return appointmentStore.getAll().stream()
                .filter(a -> a.getStatus() == status)
                .collect(Collectors.toList());
    }
    
    /**
     * Get upcoming appointments
     */
    public List<Appointment> getUpcomingAppointments() {
        return appointmentStore.getAll().stream()
                .filter(a -> DateUtil.isFuture(a.getAppointmentDateTime()))
                .filter(a -> a.getStatus() == AppointmentStatus.CONFIRMED || 
                           a.getStatus() == AppointmentStatus.PENDING)
                .sorted((a1, a2) -> a1.getAppointmentDateTime()
                                     .compareTo(a2.getAppointmentDateTime()))
                .collect(Collectors.toList());
    }
    
    /**
     * Display all appointments
     */
    public void displayAllAppointments() {
        List<Appointment> appointments = appointmentStore.getAll();
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        
        System.out.println("\n=== All Appointments ===");
        for (Appointment appointment : appointments) {
            System.out.println(appointment);
        }
    }
    
    /**
     * Clone appointment - demonstrates deep copy
     */
    public Appointment cloneAppointment(String appointmentId) 
            throws AppointmentNotFoundException, InvalidDataException {
        Appointment original = getAppointment(appointmentId);
        
        // Deep copy
        Appointment cloned = original.clone();
        
        // Assign new ID
        cloned.setId(idGenerator.generateAppointmentId());
        
        // Store
        appointmentStore.put(cloned.getId(), cloned);
        
        System.out.println("✓ Appointment cloned: " + original.getId() + 
                         " -> " + cloned.getId());
        return cloned;
    }
    
    // ===== Observer Pattern Implementation =====
    
    /**
     * Observer interface
     */
    public interface AppointmentObserver {
        void onAppointmentEvent(Appointment appointment, String eventType);
    }
    
    /**
     * Add observer
     */
    public void addObserver(AppointmentObserver observer) {
        observers.add(observer);
    }
    
    /**
     * Remove observer
     */
    public void removeObserver(AppointmentObserver observer) {
        observers.remove(observer);
    }
    
    /**
     * Notify all observers
     */
    private void notifyObservers(Appointment appointment, String eventType) {
        for (AppointmentObserver observer : observers) {
            observer.onAppointmentEvent(appointment, eventType);
        }
    }
    
    // ===== Bonus: Analytics with Streams =====
    
    /**
     * Get appointments count per doctor
     */
    public Map<String, Long> getAppointmentsPerDoctor() {
        return appointmentStore.getAll().stream()
                .collect(Collectors.groupingBy(
                    a -> a.getDoctor().getName(),
                    Collectors.counting()
                ));
    }
    
    /**
     * Get total appointments
     */
    public int getTotalAppointments() {
        return appointmentStore.size();
    }
    
    /**
     * Get appointments count by status
     */
    public Map<AppointmentStatus, Long> getAppointmentCountByStatus() {
        return appointmentStore.getAll().stream()
                .collect(Collectors.groupingBy(
                    Appointment::getStatus,
                    Collectors.counting()
                ));
    }
    
    // ===== File I/O Operations =====
    
    /**
     * Save appointments to CSV
     */
    public void saveToCsv() throws IOException {
        List<String> lines = appointmentStore.getAll().stream()
                .map(Appointment::toCSV)
                .collect(Collectors.toList());
        
        CSVUtil.writeCSV(Constants.APPOINTMENTS_FILE_PATH, lines, false);
        System.out.println("✓ Appointments saved to CSV: " + Constants.APPOINTMENTS_FILE_PATH);
    }
}
