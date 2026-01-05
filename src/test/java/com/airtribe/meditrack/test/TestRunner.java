package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.*;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.util.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * TestRunner - Manual test suite for MediTrack
 * Demonstrates testing without JUnit framework
 */
public class TestRunner {
    
    private static int testsPassed = 0;
    private static int testsFailed = 0;
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║      MediTrack Test Suite                 ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        // Run all tests
        testOOPConcepts();
        testEntityClasses();
        testServiceClasses();
        testUtilityClasses();
        testDesignPatterns();
        testFileIO();
        testStreamsAndLambdas();
        
        // Display results
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║           TEST RESULTS                    ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("  Tests Passed: " + testsPassed);
        System.out.println("  Tests Failed: " + testsFailed);
        System.out.println("  Total Tests:  " + (testsPassed + testsFailed));
        System.out.println("  Success Rate: " + 
                         String.format("%.1f%%", (testsPassed * 100.0 / (testsPassed + testsFailed))));
        System.out.println("╚════════════════════════════════════════════╝");
    }
    
    // ===== OOP Concepts Tests =====
    
    private static void testOOPConcepts() {
        System.out.println("\n=== Testing OOP Concepts ===");
        
        // Tests Encapsulation
        testCase("Encapsulation - Private fields with getters/setters", () -> {
            Doctor doctor = new Doctor("D001", "Pranav", Specialization.CARDIOLOGY, 1000.0);
            doctor.setConsultationFee(1500.0);
            return doctor.getConsultationFee() == 1500.0;
        });
        
        // Tests Inheritance
        testCase("Inheritance - Person -> Doctor", () -> {
            Doctor doctor = new Doctor("D002", "Kumar", Specialization.GENERAL_MEDICINE, 500.0);
            return doctor instanceof Person && doctor instanceof MedicalEntity;
        });
        
        // Tests Polymorphism - Method Overloading
        testCase("Polymorphism - Method Overloading (Patient constructor)", () -> {
            Patient p1 = new Patient("P001", "Kumar", 30);
            Patient p2 = new Patient("P002", "Kumaresh", 25, "123456", "kumar@test.com", "A+", "Address");
            return p1 != null && p2 != null;
        });
        
        // Tests Polymorphism - Method Overriding
        testCase("Polymorphism - Method Overriding (displayInfo)", () -> {
            Doctor doctor = new Doctor("D003", "Pranav", Specialization.CARDIOLOGY, 1000.0);
            doctor.displayInfo(); //Doctor's version will be displayed
            return true;
        });
        
        // Tests Abstract Class
        testCase("Abstraction - Abstract class MedicalEntity", () -> {
            Doctor doctor = new Doctor("D004", "Pranav", Specialization.CARDIOLOGY, 1000.0);
            return doctor.getEntityType().equals("Doctor");
        });
        
        // Tests Interface
        testCase("Interface - Payable implementation", () -> {
            Patient patient = new Patient("P003", "Kumar", 30);
            Doctor doctor = new Doctor("D005", "Pranav", Specialization.CARDIOLOGY, 1000.0);
            Appointment apt = new Appointment("A001", patient, doctor, LocalDateTime.now().plusDays(1));
            Bill bill = new Bill("B001", apt, 1000.0);
            return bill instanceof com.airtribe.meditrack.interfaces.Payable;
        });
    }
    
    // ===== Entity Classes Tests =====
    
    private static void testEntityClasses() {
        System.out.println("\n=== Testing Entity Classes ===");
        
        // Test Enum
        testCase("Enum - Specialization", () -> {
            Specialization spec = Specialization.CARDIOLOGY;
            return spec.getDisplayName().equals("Cardiology");
        });
        
        testCase("Enum - AppointmentStatus", () -> {
            AppointmentStatus status = AppointmentStatus.CONFIRMED;
            return status.getDisplayName().equals("Confirmed");
        });
        
        // Tests Doctor
        testCase("Doctor - Creation and properties", () -> {
            Doctor doctor = new Doctor("D006", "Dr. Pranav", 45, "1234567890", "pranav@test.com",
                                      Specialization.CARDIOLOGY, 1500.0, 20);
            return doctor.getName().equals("Dr. Pranav") && 
                   doctor.getSpecialization() == Specialization.CARDIOLOGY;
        });
        
        // Tests Patient
        testCase("Patient - Creation and medical history", () -> {
            Patient patient = new Patient("P004", "John Doe", 30, "123456", "john@test.com",
                                         "O+", "123 Street");
            patient.addMedicalHistory("Diabetes");
            patient.addMedicalHistory("Hypertension");
            return patient.getMedicalHistory().size() == 2;
        });
        
        // Tests Cloneable - Deep Copy
        testCase("Cloneable - Patient deep copy", () -> {
            Patient original = new Patient("P005", "Krishna", 25);
            original.addMedicalHistory("Asthma");
            
            Patient cloned = original.clone();
            cloned.addMedicalHistory("Allergy");
            
            // Original should have 1 history, cloned should have 2
            return original.getMedicalHistory().size() == 1 && 
                   cloned.getMedicalHistory().size() == 2;
        });
        
        // Test Immutable Class
        testCase("Immutable - BillSummary", () -> {
            BillSummary summary = new BillSummary("B001", "Balaram", "Doctor", 
                                                  1000.0, 180.0, 1180.0, true);
            // Try to verify it's immutable (no setters should exist)
            return summary.getTotalAmount() == 1180.0 && summary.isPaid();
        });
        
        // Test Appointment
        testCase("Appointment - Creation with status", () -> {
            Patient patient = new Patient("P006", "Krishna", 30);
            Doctor doctor = new Doctor("D007", "Pranav", Specialization.CARDIOLOGY, 1000.0);
            Appointment apt = new Appointment("A002", patient, doctor, LocalDateTime.now().plusDays(1));
            return apt.getStatus() == AppointmentStatus.PENDING;
        });
        
        // Test Bill
        testCase("Bill - Tax calculation", () -> {
            Patient patient = new Patient("P007", "Krishna", 30);
            Doctor doctor = new Doctor("D008", "Pranav", Specialization.CARDIOLOGY, 1000.0);
            Appointment apt = new Appointment("A003", patient, doctor, LocalDateTime.now().plusDays(1));
            Bill bill = new Bill("B002", apt, 1000.0);
            // Tax should be 18% of 1000 = 180
            return bill.getTaxAmount() == 180.0 && bill.getTotalAmount() == 1180.0;
        });
    }
    
    // ===== Service Classes Tests =====
    
    private static void testServiceClasses() {
        System.out.println("\n=== Testing Service Classes ===");
        
        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        
        // Test CRUD Operations
        testCase("DoctorService - Create", () -> {
            try {
                Doctor doctor = doctorService.createDoctor("Dr. Pranav", 40, "1234567890", 
                                                           "pranav@test.com", Specialization.CARDIOLOGY, 
                                                           1000.0, 15);
                return doctor != null && doctor.getId() != null;
            } catch (InvalidDataException e) {
                return false;
            }
        });
        
        testCase("PatientService - Create", () -> {
            try {
                Patient patient = patientService.createPatient("Krishna", 30, "1234567890",
                                                               "krishna@test.com", "O+", "Address");
                return patient != null && patient.getId() != null;
            } catch (InvalidDataException e) {
                return false;
            }
        });
        
        testCase("PatientService - Search by name", () -> {
            List<Patient> patients = patientService.searchByName("Test");
            return patients.size() > 0;
        });
        
        testCase("DoctorService - Search by specialization", () -> {
            List<Doctor> doctors = doctorService.searchBySpecialization(Specialization.CARDIOLOGY);
            return doctors.size() > 0;
        });
    }
    
    // ===== Utility Classes Tests =====
    
    private static void testUtilityClasses() {
        System.out.println("\n=== Testing Utility Classes ===");
        
        // Test Validator
        testCase("Validator - Valid name", () -> {
            try {
                return Validator.validateName("Krishna");
            } catch (InvalidDataException e) {
                return false;
            }
        });
        
        testCase("Validator - Invalid name (empty)", () -> {
            try {
                Validator.validateName("");
                return false; 
            } catch (InvalidDataException e) {
                return true; 
            }
        });
        
        testCase("Validator - Valid age", () -> {
            try {
                return Validator.validateAge(30);
            } catch (InvalidDataException e) {
                return false;
            }
        });
        
        testCase("Validator - Invalid age", () -> {
            try {
                Validator.validateAge(200);
                return false;
            } catch (InvalidDataException e) {
                return true;
            }
        });
        
        // Test IdGenerator (Singleton)
        testCase("IdGenerator - Singleton pattern", () -> {
            IdGenerator gen1 = IdGenerator.getInstance();
            IdGenerator gen2 = IdGenerator.getInstance();
            return gen1 == gen2; // Same instance
        });
        
        testCase("IdGenerator - Generate unique IDs", () -> {
            IdGenerator gen = IdGenerator.getInstance();
            String id1 = gen.generateDoctorId();
            String id2 = gen.generateDoctorId();
            return !id1.equals(id2);
        });
        
        // Test DateUtil
        testCase("DateUtil - Format date time", () -> {
            LocalDateTime now = LocalDateTime.now();
            String formatted = DateUtil.formatDateTime(now);
            return formatted != null && !formatted.isEmpty();
        });
        
        testCase("DateUtil - Future date check", () -> {
            LocalDateTime future = LocalDateTime.now().plusDays(1);
            return DateUtil.isFuture(future);
        });
        
        // Test DataStore (Generic)
        testCase("DataStore - Generic storage", () -> {
            DataStore<Doctor> store = new DataStore<>("Doctor");
            Doctor doc = new Doctor("D100", "Test", Specialization.CARDIOLOGY, 1000.0);
            store.put("D100", doc);
            return store.get("D100") == doc;
        });
    }
    
    // ===== Design Patterns Tests =====
    
    private static void testDesignPatterns() {
        System.out.println("\n=== Testing Design Patterns ===");
        
        // Singleton
        testCase("Design Pattern - Singleton (IdGenerator)", () -> {
            IdGenerator lazy = IdGenerator.getLazyInstance();
            IdGenerator eager = IdGenerator.getEagerInstance();
            // Both should work
            return lazy != null && eager != null;
        });
        
        // Factory
        testCase("Design Pattern - Factory (BillingService)", () -> {
            try {
                Patient patient = new Patient("P100", "Test", 30);
                Doctor doctor = new Doctor("D101", "Test", Specialization.CARDIOLOGY, 1000.0);
                Appointment apt = new Appointment("A100", patient, doctor, LocalDateTime.now().plusDays(1));
                apt.setStatus(AppointmentStatus.COMPLETED);
                
                BillingService billingService = new BillingService();
                Bill bill = billingService.createBill(apt);
                return bill != null;
            } catch (Exception e) {
                return false;
            }
        });
        
        // Observer
        testCase("Design Pattern - Observer (AppointmentService)", () -> {
            AppointmentService service = new AppointmentService();
            final boolean[] notified = {false};
            
            service.addObserver((appointment, eventType) -> {
                notified[0] = true;
            });
            
            try {
                Patient patient = new Patient("P101", "Test", 30);
                Doctor doctor = new Doctor("D102", "Test", Specialization.CARDIOLOGY, 1000.0);
                service.createAppointment(patient, doctor, LocalDateTime.now().plusDays(1));
                return notified[0];
            } catch (Exception e) {
                return false;
            }
        });
    }
    
    // ===== File I/O Tests =====
    
    private static void testFileIO() {
        System.out.println("\n=== Testing File I/O ===");
        
        testCase("CSVUtil - Write and read", () -> {
            try {
                List<String> lines = List.of("kumar,data,123", "another,line,456");
                CSVUtil.writeCSV("test_output.csv", lines, false);
                List<String> read = CSVUtil.readCSV("test_output.csv");
                CSVUtil.deleteFile("test_output.csv");
                return read.size() == 2;
            } catch (Exception e) {
                return false;
            }
        });
        
        testCase("Doctor - CSV serialization", () -> {
            Doctor doctor = new Doctor("D200", "Pranav", 40, "123", "pranav@test.com",
                                      Specialization.CARDIOLOGY, 1000.0, 15);
            String csv = doctor.toCSV();
            Doctor parsed = Doctor.fromCSV(csv);
            return parsed != null && parsed.getName().equals("Pranav");
        });
    }
    
    // ===== Streams and Lambdas Tests =====
    
    private static void testStreamsAndLambdas() {
        System.out.println("\n=== Testing Streams & Lambdas ===");
        
        testCase("Streams - Filter doctors by specialization", () -> {
            DoctorService service = new DoctorService();
            try {
                service.createDoctor("Doc1", 40, "123", "raj@test.com", 
                                   Specialization.CARDIOLOGY, 1000.0, 10);
                service.createDoctor("Doc2", 35, "124", "kumar@test.com", 
                                   Specialization.PEDIATRICS, 800.0, 8);
                
                List<Doctor> cardio = service.searchBySpecialization(Specialization.CARDIOLOGY);
                return cardio.size() >= 1;
            } catch (Exception e) {
                return false;
            }
        });
        
        testCase("Streams - Calculate average fee", () -> {
            DoctorService service = new DoctorService();
            try {
                service.createDoctor("Doc3", 40, "125", "krishna@test.com",
                                   Specialization.CARDIOLOGY, 1000.0, 10);
                service.createDoctor("Doc4", 35, "126", "Balaram@test.com",
                                   Specialization.PEDIATRICS, 2000.0, 8);
                
                double avg = service.calculateAverageFee();
                return avg > 0;
            } catch (Exception e) {
                return false;
            }
        });
        
        testCase("Lambdas - Sort doctors by experience", () -> {
            DoctorService service = new DoctorService();
            List<Doctor> sorted = service.getDoctorsSortedByExperience();
            return sorted != null;
        });
    }
    
    // ===== Test Helper Functions =====
    
    private static void testCase(String testName, TestFunction test) {
        try {
            System.out.print("  " + testName + "... ");
            boolean result = test.run();
            if (result) {
                System.out.println("✓ PASSED");
                testsPassed++;
            } else {
                System.out.println("✗ FAILED");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("✗ FAILED (Exception: " + e.getMessage() + ")");
            testsFailed++;
        }
    }
    
    @FunctionalInterface
    interface TestFunction {
        boolean run() throws Exception;
    }
}
