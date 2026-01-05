package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.*;
import com.airtribe.meditrack.constants.Constants;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DoctorService - Service layer for Doctor operations
 * Implements Searchable interface
 * Demonstrates CRUD operations, polymorphism, and streams
 */
public class DoctorService implements Searchable<Doctor> {
    
    private final DataStore<Doctor> doctorStore;
    private final IdGenerator idGenerator;
    
    /**
     * Constructor
     */
    public DoctorService() {
        this.doctorStore = new DataStore<>("Doctor");
        this.idGenerator = IdGenerator.getInstance();
    }
    
    /**
     * Create a new doctor (CREATE)
     * @param name Doctor name
     * @param age Age
     * @param phone Phone number
     * @param email Email
     * @param specialization Specialization
     * @param consultationFee Consultation fee
     * @param yearsOfExperience Years of experience
     * @return Created Doctor object
     * @throws InvalidDataException if validation fails
     */
    public Doctor createDoctor(String name, int age, String phone, String email,
                               Specialization specialization, double consultationFee,
                               int yearsOfExperience) throws InvalidDataException {
        // Validate inputs
        Validator.validateName(name);
        Validator.validateAge(age);
        Validator.validatePhone(phone);
        Validator.validateEmail(email);
        Validator.validateFee(consultationFee);
        
        // Generate ID
        String id = idGenerator.generateDoctorId();
        
        // Create doctor
        Doctor doctor = new Doctor(id, name, age, phone, email, specialization,
                                   consultationFee, yearsOfExperience);
        
        // Store
        doctorStore.put(id, doctor);
        
        System.out.println("✓ Doctor created successfully: " + id);
        return doctor;
    }
    
    /**
     * Get doctor by ID (READ)
     * @param id Doctor ID
     * @return Doctor object or null
     */
    public Doctor getDoctor(String id) {
        return doctorStore.get(id);
    }
    
    /**
     * Update doctor (UPDATE)
     * @param doctor Doctor to update
     * @throws InvalidDataException if validation fails
     */
    public void updateDoctor(Doctor doctor) throws InvalidDataException {
        if (doctor == null || doctor.getId() == null) {
            throw new InvalidDataException("Invalid doctor object");
        }
        
        if (!doctorStore.contains(doctor.getId())) {
            throw new InvalidDataException("Doctor not found: " + doctor.getId());
        }
        
        doctorStore.put(doctor.getId(), doctor);
        System.out.println("✓ Doctor updated: " + doctor.getId());
    }
    
    /**
     * Delete doctor (DELETE)
     * @param id Doctor ID
     * @return true if deleted
     */
    public boolean deleteDoctor(String id) {
        Doctor removed = doctorStore.remove(id);
        if (removed != null) {
            System.out.println("✓ Doctor deleted: " + id);
            return true;
        }
        return false;
    }
    
    /**
     * Search by ID - implements Searchable interface
     */
    @Override
    public Doctor searchById(String id) {
        return doctorStore.get(id);
    }
    
    /**
     * Search by name - implements Searchable interface
     * Demonstrates polymorphism and overloading
     */
    @Override
    public List<Doctor> searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String searchName = name.toLowerCase();
        return doctorStore.getAll().stream()
                .filter(d -> d.getName().toLowerCase().contains(searchName))
                .collect(Collectors.toList());
    }
    
    /**
     * Search by specialization - method overloading
     * Demonstrates polymorphism
     */
    public List<Doctor> searchBySpecialization(Specialization specialization) {
        return doctorStore.getAll().stream()
                .filter(d -> d.getSpecialization() == specialization)
                .collect(Collectors.toList());
    }
    
    /**
     * Search available doctors
     */
    public List<Doctor> searchAvailableDoctors() {
        return doctorStore.getAll().stream()
                .filter(Doctor::isAvailable)
                .collect(Collectors.toList());
    }
    
    /**
     * Get all doctors - implements Searchable interface
     */
    @Override
    public List<Doctor> getAll() {
        return doctorStore.getAll();
    }
    
    /**
     * Get doctor count
     */
    public int getCount() {
        return doctorStore.size();
    }
    
    /**
     * Display all doctors
     */
    public void displayAllDoctors() {
        List<Doctor> doctors = doctorStore.getAll();
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }
        
        System.out.println("\n=== All Doctors ===");
        for (Doctor doctor : doctors) {
            System.out.println(doctor);
        }
    }
    
    // ===== Bonus: Java Streams and Lambdas =====
    
    /**
     * Calculate average consultation fee using streams
     */
    public double calculateAverageFee() {
        return doctorStore.getAll().stream()
                .mapToDouble(Doctor::getConsultationFee)
                .average()
                .orElse(0.0);
    }
    
    /**
     * Get doctors sorted by experience
     */
    public List<Doctor> getDoctorsSortedByExperience() {
        return doctorStore.getAll().stream()
                .sorted((d1, d2) -> Integer.compare(d2.getYearsOfExperience(), 
                                                   d1.getYearsOfExperience()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get doctors with fee less than specified amount
     */
    public List<Doctor> getDoctorsWithFeeLessThan(double maxFee) {
        return doctorStore.getAll().stream()
                .filter(d -> d.getConsultationFee() < maxFee)
                .collect(Collectors.toList());
    }
    
    // ===== File I/O Operations =====
    
    /**
     * Save doctors to CSV file
     */
    public void saveToCsv() throws IOException {
        List<String> lines = doctorStore.getAll().stream()
                .map(Doctor::toCSV)
                .collect(Collectors.toList());
        
        CSVUtil.writeCSV(Constants.DOCTORS_FILE_PATH, lines, false);
        System.out.println("✓ Doctors saved to CSV: " + Constants.DOCTORS_FILE_PATH);
    }
    
    /**
     * Load doctors from CSV file
     */
    public void loadFromCsv() throws IOException {
        if (!CSVUtil.fileExists(Constants.DOCTORS_FILE_PATH)) {
            System.out.println("No existing doctor data file found.");
            return;
        }
        
        List<String> lines = CSVUtil.readCSV(Constants.DOCTORS_FILE_PATH);
        int count = 0;
        
        for (String line : lines) {
            try {
                Doctor doctor = Doctor.fromCSV(line);
                if (doctor != null) {
                    doctorStore.put(doctor.getId(), doctor);
                    count++;
                }
            } catch (Exception e) {
                System.err.println("Error loading doctor: " + e.getMessage());
            }
        }
        
        System.out.println("✓ Loaded " + count + " doctors from CSV");
    }
}
