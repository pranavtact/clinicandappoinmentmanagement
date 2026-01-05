package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.*;
import com.airtribe.meditrack.constants.Constants;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * PatientService - Service layer for Patient operations
 * Implements Searchable interface
 * Demonstrates CRUD operations and method overloading
 */
public class PatientService implements Searchable<Patient> {
    
    private final DataStore<Patient> patientStore;
    private final IdGenerator idGenerator;
    
    /**
     * Constructor
     */
    public PatientService() {
        this.patientStore = new DataStore<>("Patient");
        this.idGenerator = IdGenerator.getInstance();
    }
    
    /**
     * Create a new patient (CREATE)
     */
    public Patient createPatient(String name, int age, String phone, String email,
                                String bloodGroup, String address) throws InvalidDataException {
        // Validate
        Validator.validateName(name);
        Validator.validateAge(age);
        Validator.validatePhone(phone);
        Validator.validateEmail(email);
        Validator.validateBloodGroup(bloodGroup);
        
        // Generate ID
        String id = idGenerator.generatePatientId();
        
        // Create patient
        Patient patient = new Patient(id, name, age, phone, email, bloodGroup, address);
        
        // Store
        patientStore.put(id, patient);
        
        System.out.println("✓ Patient created successfully: " + id);
        return patient;
    }
    
    /**
     * Simplified create patient - demonstrates method overloading
     */
    public Patient createPatient(String name, int age) throws InvalidDataException {
        return createPatient(name, age, "", "", "", "");
    }
    
    /**
     * Get patient by ID (READ)
     */
    public Patient getPatient(String id) {
        return patientStore.get(id);
    }
    
    /**
     * Update patient (UPDATE)
     */
    public void updatePatient(Patient patient) throws InvalidDataException {
        if (patient == null || patient.getId() == null) {
            throw new InvalidDataException("Invalid patient object");
        }
        
        if (!patientStore.contains(patient.getId())) {
            throw new InvalidDataException("Patient not found: " + patient.getId());
        }
        
        patientStore.put(patient.getId(), patient);
        System.out.println("✓ Patient updated: " + patient.getId());
    }
    
    /**
     * Delete patient (DELETE)
     */
    public boolean deletePatient(String id) {
        Patient removed = patientStore.remove(id);
        if (removed != null) {
            System.out.println("✓ Patient deleted: " + id);
            return true;
        }
        return false;
    }
    
    /**
     * Search by ID - implements Searchable
     * Demonstrates polymorphism and method overloading
     */
    @Override
    public Patient searchById(String id) {
        return patientStore.get(id);
    }
    
    /**
     * Search by name - implements Searchable
     * Method overloading demonstration
     */
    @Override
    public List<Patient> searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String searchName = name.toLowerCase();
        return patientStore.getAll().stream()
                .filter(p -> p.getName().toLowerCase().contains(searchName))
                .collect(Collectors.toList());
    }
    
    /**
     * Search by age - method overloading
     * Demonstrates polymorphism
     */
    public List<Patient> searchByAge(int age) {
        return patientStore.getAll().stream()
                .filter(p -> p.getAge() == age)
                .collect(Collectors.toList());
    }
    
    /**
     * Search by age range - method overloading
     */
    public List<Patient> searchByAge(int minAge, int maxAge) {
        return patientStore.getAll().stream()
                .filter(p -> p.getAge() >= minAge && p.getAge() <= maxAge)
                .collect(Collectors.toList());
    }
    
    /**
     * Search by blood group
     */
    public List<Patient> searchByBloodGroup(String bloodGroup) {
        return patientStore.getAll().stream()
                .filter(p -> p.getBloodGroup() != null && 
                           p.getBloodGroup().equalsIgnoreCase(bloodGroup))
                .collect(Collectors.toList());
    }
    
    /**
     * Get all patients - implements Searchable
     */
    @Override
    public List<Patient> getAll() {
        return patientStore.getAll();
    }
    
    /**
     * Get patient count
     */
    public int getCount() {
        return patientStore.size();
    }
    
    /**
     * Display all patients
     */
    public void displayAllPatients() {
        List<Patient> patients = patientStore.getAll();
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }
        
        System.out.println("\n=== All Patients ===");
        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }
    
    // ===== Bonus: Deep Copy Demonstration =====
    
    /**
     * Clone patient - demonstrates deep copy
     */
    public Patient clonePatient(String patientId) throws InvalidDataException {
        Patient original = patientStore.get(patientId);
        if (original == null) {
            throw new InvalidDataException("Patient not found: " + patientId);
        }
        
        // Deep copy using clone()
        Patient cloned = original.clone();
        
        // Assign new ID
        cloned.setId(idGenerator.generatePatientId());
        
        // Store cloned patient
        patientStore.put(cloned.getId(), cloned);
        
        System.out.println("✓ Patient cloned: " + original.getId() + " -> " + cloned.getId());
        return cloned;
    }
    
    // ===== Bonus: Java Streams =====
    
    /**
     * Get average age using streams
     */
    public double calculateAverageAge() {
        return patientStore.getAll().stream()
                .mapToInt(Patient::getAge)
                .average()
                .orElse(0.0);
    }
    
    /**
     * Get patients sorted by age
     */
    public List<Patient> getPatientsSortedByAge() {
        return patientStore.getAll().stream()
                .sorted((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()))
                .collect(Collectors.toList());
    }
    
    // ===== File I/O Operations =====
    
    /**
     * Save patients to CSV
     */
    public void saveToCsv() throws IOException {
        List<String> lines = patientStore.getAll().stream()
                .map(Patient::toCSV)
                .collect(Collectors.toList());
        
        CSVUtil.writeCSV(Constants.PATIENTS_FILE_PATH, lines, false);
        System.out.println("✓ Patients saved to CSV: " + Constants.PATIENTS_FILE_PATH);
    }
    
    /**
     * Load patients from CSV
     */
    public void loadFromCsv() throws IOException {
        if (!CSVUtil.fileExists(Constants.PATIENTS_FILE_PATH)) {
            System.out.println("No existing patient data file found.");
            return;
        }
        
        List<String> lines = CSVUtil.readCSV(Constants.PATIENTS_FILE_PATH);
        int count = 0;
        
        for (String line : lines) {
            try {
                Patient patient = Patient.fromCSV(line);
                if (patient != null) {
                    patientStore.put(patient.getId(), patient);
                    count++;
                }
            } catch (Exception e) {
                System.err.println("Error loading patient: " + e.getMessage());
            }
        }
        
        System.out.println("✓ Loaded " + count + " patients from CSV");
    }
}
