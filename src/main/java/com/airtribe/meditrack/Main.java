package com.airtribe.meditrack;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.*;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.util.*;
import com.airtribe.meditrack.constants.Constants;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main class - Entry point for MediTrack application
 * Demonstrates USING menu-driven console UI and application workflow
 */
public class Main {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final DoctorService doctorService = new DoctorService();
    private static final PatientService patientService = new PatientService();
    private static final AppointmentService appointmentService = new AppointmentService();
    private static final BillingService billingService = new BillingService();
    
    // Observer for appointment notifications
    private static final AppointmentService.AppointmentObserver notificationObserver = 
        (appointment, eventType) -> {
            System.out.println("\n[NOTIFICATION] Appointment " + eventType + ": " + 
                             appointment.getId() + " - " + 
                             appointment.getPatient().getName() + " with Dr. " + 
                             appointment.getDoctor().getName());
        };
    
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════╗");
        System.out.println("║   Welcome to " + Constants.APP_NAME + " v" + Constants.APP_VERSION + "     ║");
        System.out.println("║   Medical Tracking System                ║");
        System.out.println("╚═══════════════════════════════════════════╝\n");
        
        // Register observer for appointment notifications
        appointmentService.addObserver(notificationObserver);
        
        // Check for --loadData command line argument
        if (args.length > 0 && args[0].equals("--loadData")) {
            loadDataFromFiles();
        } else {
            initializeTestData();
        }
        
        // Main menu loop
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            try {
                switch (choice) {
                    case 1: doctorMenu(); break;
                    case 2: patientMenu(); break;
                    case 3: appointmentMenu(); break;
                    case 4: billingMenu(); break;
                    case 5: reportsMenu(); break;
                    case 6: aiMenu(); break;
                    case 7: saveData(); break;
                    case 0: 
                        System.out.println("\nThank you for using MediTrack!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please provide a valid choice again.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║            MAIN MENU                     ║");
        System.out.println("╠═══════════════════════════════════════════╣");
        System.out.println("║  1. Doctor Management                    ║");
        System.out.println("║  2. Patient Management                   ║");
        System.out.println("║  3. Appointment Management               ║");
        System.out.println("║  4. Billing Management                   ║");
        System.out.println("║  5. Reports & Analytics                  ║");
        System.out.println("║  6. AI Recommendations                   ║");
        System.out.println("║  7. Save Data to Files                   ║");
        System.out.println("║  0. Exit                                 ║");
        System.out.println("╚═══════════════════════════════════════════╝");
    }
    
    // ===== Doctor Management =====
    
    private static void doctorMenu() throws InvalidDataException {
        System.out.println("\n=== Doctor Management ===");
        System.out.println("1. Add Doctor");
        System.out.println("2. View All Doctors");
        System.out.println("3. Search Doctor");
        System.out.println("4. Update Doctor Availability");
        System.out.println("5. Delete Doctor");
        System.out.println("0. Back");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: addDoctor(); break;
            case 2: viewAllDoctors(); break;
            case 3: searchDoctor(); break;
            case 4: updateDoctorAvailability(); break;
            case 5: deleteDoctor(); break;
        }
    }
    
    //Add Doctor
    private static void addDoctor() throws InvalidDataException {
        System.out.println("\n=== Add New Doctor ===");
        
        String name = getStringInput("Enter name: ");
        int age = getIntInput("Enter age: ");
        String phone = getStringInput("Enter phone: ");
        String email = getStringInput("Enter email: ");
        
        // Display specializations
        System.out.println("\nSpecializations:");
        Specialization[] specs = Specialization.values();
        for (int i = 0; i < specs.length; i++) {
            System.out.println((i + 1) + ". " + specs[i].getDisplayName());
        }
        
        int specChoice = getIntInput("Select specialization (1-" + specs.length + "): ");
        Specialization specialization = specs[specChoice - 1];
        
        double fee = getDoubleInput("Enter consultation fee: ");
        int experience = getIntInput("Enter years of experience: ");
        
        Doctor doctor = doctorService.createDoctor(name, age, phone, email, 
                                                   specialization, fee, experience);
        doctor.displayInfo();
    }
    
    //View All Doctors
    private static void viewAllDoctors() {
        System.out.println("\n=== All Doctors ===");
        List<Doctor> doctors = doctorService.getAll();
        
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }
        
        for (Doctor doctor : doctors) {
            System.out.println("\n" + doctor);
            System.out.println("  Specialization: " + doctor.getSpecialization());
            System.out.println("  Fee: ₹" + doctor.getConsultationFee());
            System.out.println("  Experience: " + doctor.getYearsOfExperience() + " years");
            System.out.println("  Available: " + (doctor.isAvailable() ? "Yes" : "No"));
        }
    }
    //Search doctory by ID, Name and Specialization
    private static void searchDoctor() {
        System.out.println("\n=== Search Doctor ===");
        System.out.println("1. By ID");
        System.out.println("2. By Name");
        System.out.println("3. By Specialization");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1:
                String id = getStringInput("Enter Doctor ID: ");
                Doctor doctor = doctorService.searchById(id);
                if (doctor != null) {
                    doctor.displayInfo();
                } else {
                    System.out.println("Doctor not found.");
                }
                break;
            case 2:
                String name = getStringInput("Enter name: ");
                List<Doctor> doctors = doctorService.searchByName(name);
                if (doctors.isEmpty()) {
                    System.out.println("No doctors found.");
                } else {
                    doctors.forEach(Doctor::displayInfo);
                }
                break;
            case 3:
                Specialization[] specs = Specialization.values();
                for (int i = 0; i < specs.length; i++) {
                    System.out.println((i + 1) + ". " + specs[i].getDisplayName());
                }
                int specChoice = getIntInput("Select specialization: ");
                List<Doctor> specDoctors = doctorService.searchBySpecialization(specs[specChoice - 1]);
                if (specDoctors.isEmpty()) {
                    System.out.println("No doctors found.");
                } else {
                    specDoctors.forEach(Doctor::displayInfo);
                }
                break;
        }
    }
    //Doctor availability updater
    private static void updateDoctorAvailability() throws InvalidDataException {
        String id = getStringInput("Enter Doctor ID: ");
        Doctor doctor = doctorService.searchById(id);
        
        if (doctor == null) {
            System.out.println("Doctor not found.");
            return;
        }
        
        boolean available = getBooleanInput("Set available (true/false): ");
        doctor.setAvailable(available);
        doctorService.updateDoctor(doctor);
    }
    
    private static void deleteDoctor() {
        String id = getStringInput("Enter Doctor ID: ");
        boolean deleted = doctorService.deleteDoctor(id);
        if (!deleted) {
            System.out.println("Doctor not found.");
        }
    }
    
    // ===== Patient Management =====
    
    private static void patientMenu() throws InvalidDataException {
        System.out.println("\n=== Patient Management ===");
        System.out.println("1. Add Patient");
        System.out.println("2. View All Patients");
        System.out.println("3. Search Patient");
        System.out.println("4. Update Patient");
        System.out.println("5. Delete Patient");
        System.out.println("0. Back");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: addPatient(); break;
            case 2: viewAllPatients(); break;
            case 3: searchPatient(); break;
            case 4: updatePatient(); break;
            case 5: deletePatient(); break;
        }
    }
    //Add Patient
    private static void addPatient() throws InvalidDataException {
        System.out.println("\n=== Add New Patient ===");
        
        String name = getStringInput("Enter name: ");
        int age = getIntInput("Enter age: ");
        String phone = getStringInput("Enter phone: ");
        String email = getStringInput("Enter email: ");
        String bloodGroup = getStringInput("Enter blood group (e.g., A+, B-, O+): ");
        String address = getStringInput("Enter address: ");
        
        Patient patient = patientService.createPatient(name, age, phone, email, 
                                                       bloodGroup, address);
        patient.displayInfo();
    }
    //View All Patients
    private static void viewAllPatients() {
        System.out.println("\n=== All Patients ===");
        List<Patient> patients = patientService.getAll();
        
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }
        
        for (Patient patient : patients) {
            System.out.println("\n" + patient);
            System.out.println("  Age: " + patient.getAge());
            System.out.println("  Blood Group: " + patient.getBloodGroup());
            System.out.println("  Phone: " + patient.getPhone());
        }
    }
    //Search Patient by ID, Name and Age
    private static void searchPatient() {
        System.out.println("\n=== Search Patient ===");
        System.out.println("1. By ID");
        System.out.println("2. By Name");
        System.out.println("3. By Age");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1:
                String id = getStringInput("Enter Patient ID: ");
                Patient patient = patientService.searchById(id);
                if (patient != null) {
                    patient.displayInfo();
                } else {
                    System.out.println("Patient not found.");
                }
                break;
            case 2:
                String name = getStringInput("Enter name: ");
                List<Patient> patients = patientService.searchByName(name);
                if (patients.isEmpty()) {
                    System.out.println("No patients found.");
                } else {
                    patients.forEach(Patient::displayInfo);
                }
                break;
            case 3:
                int age = getIntInput("Enter age: ");
                List<Patient> agePatients = patientService.searchByAge(age);
                if (agePatients.isEmpty()) {
                    System.out.println("No patients found.");
                } else {
                    agePatients.forEach(Patient::displayInfo);
                }
                break;
        }
    }
    
    private static void updatePatient() throws InvalidDataException {
        String id = getStringInput("Enter Patient ID: ");
        Patient patient = patientService.searchById(id);
        
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }
        
        System.out.println("Leave blank to keep current value.");
        
        String phone = getStringInput("New phone [" + patient.getPhone() + "]: ");
        if (!phone.isEmpty()) patient.setPhone(phone);
        
        String email = getStringInput("New email [" + patient.getEmail() + "]: ");
        if (!email.isEmpty()) patient.setEmail(email);
        
        String address = getStringInput("New address [" + patient.getAddress() + "]: ");
        if (!address.isEmpty()) patient.setAddress(address);
        
        patientService.updatePatient(patient);
    }
    //Delete Patient
    private static void deletePatient() {
        String id = getStringInput("Enter Patient ID: ");
        boolean deleted = patientService.deletePatient(id);
        if (!deleted) {
            System.out.println("Patient not found.");
        }
    }
    
    // ===== Appointment Management =====
    
    private static void appointmentMenu() throws Exception {
        System.out.println("\n=== Appointment Management ===");
        System.out.println("1. Create Appointment");
        System.out.println("2. View All Appointments");
        System.out.println("3. View Appointment Details");
        System.out.println("4. Confirm Appointment");
        System.out.println("5. Cancel Appointment");
        System.out.println("6. Complete Appointment");
        System.out.println("7. View Upcoming Appointments");
        System.out.println("0. Back");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: createAppointment(); break;
            case 2: viewAllAppointments(); break;
            case 3: viewAppointmentDetails(); break;
            case 4: confirmAppointment(); break;
            case 5: cancelAppointment(); break;
            case 6: completeAppointment(); break;
            case 7: viewUpcomingAppointments(); break;
        }
    }
    
    private static void createAppointment() throws InvalidDataException {
        System.out.println("\n=== Create Appointment ===");
        
        String patientId = getStringInput("Enter Patient ID: ");
        Patient patient = patientService.searchById(patientId);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }
        
        String doctorId = getStringInput("Enter Doctor ID: ");
        Doctor doctor = doctorService.searchById(doctorId);
        if (doctor == null) {
            System.out.println("Doctor not found.");
            return;
        }
        
        int days = getIntInput("Appointment in how many days from now? ");
        int hour = getIntInput("Appointment hour (0-23): ");
        
        LocalDateTime dateTime = LocalDateTime.now().plusDays(days).withHour(hour).withMinute(0);
        
        Appointment appointment = appointmentService.createAppointment(patient, doctor, dateTime);
        appointment.displayInfo();
    }
    
    private static void viewAllAppointments() {
        appointmentService.displayAllAppointments();
    }
    
    private static void viewAppointmentDetails() throws AppointmentNotFoundException {
        String id = getStringInput("Enter Appointment ID: ");
        Appointment appointment = appointmentService.getAppointment(id);
        appointment.displayInfo();
    }
    
    private static void confirmAppointment() throws AppointmentNotFoundException {
        String id = getStringInput("Enter Appointment ID: ");
        appointmentService.confirmAppointment(id);
    }
    
    private static void cancelAppointment() throws AppointmentNotFoundException {
        String id = getStringInput("Enter Appointment ID: ");
        appointmentService.cancelAppointment(id);
    }
    
    private static void completeAppointment() throws AppointmentNotFoundException {
        String id = getStringInput("Enter Appointment ID: ");
        appointmentService.completeAppointment(id);
    }
    
    private static void viewUpcomingAppointments() {
        List<Appointment> appointments = appointmentService.getUpcomingAppointments();
        
        if (appointments.isEmpty()) {
            System.out.println("No upcoming appointments.");
            return;
        }
        
        System.out.println("\n=== Upcoming Appointments ===");
        for (Appointment apt : appointments) {
            System.out.println(apt);
        }
    }
    
    // ===== Billing Management =====
    
    private static void billingMenu() throws InvalidDataException {
        System.out.println("\n=== Billing Management ===");
        System.out.println("1. Generate Bill");
        System.out.println("2. View All Bills");
        System.out.println("3. View Bill Details");
        System.out.println("4. Process Payment");
        System.out.println("5. View Unpaid Bills");
        System.out.println("0. Back");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: generateBill(); break;
            case 2: viewAllBills(); break;
            case 3: viewBillDetails(); break;
            case 4: processPayment(); break;
            case 5: viewUnpaidBills(); break;
        }
    }
    
    private static void generateBill() throws InvalidDataException {
        String appointmentId = getStringInput("Enter Appointment ID: ");
        
        try {
            Appointment appointment = appointmentService.getAppointment(appointmentId);
            Bill bill = billingService.createBill(appointment);
            bill.displayInfo();
            
            // Display bill summary
            BillSummary summary = bill.generateBillSummary();
            summary.display();
        } catch (AppointmentNotFoundException e) {
            System.out.println("Appointment not found.");
        }
    }
    
    private static void viewAllBills() {
        billingService.displayAllBills();
    }
    
    private static void viewBillDetails() throws InvalidDataException {
        String billId = getStringInput("Enter Bill ID: ");
        Bill bill = billingService.getBill(billId);
        
        if (bill == null) {
            System.out.println("Bill not found.");
            return;
        }
        
        bill.displayInfo();
        BillSummary summary = billingService.generateBillSummary(billId);
        summary.display();
    }
    
    private static void processPayment() throws InvalidDataException {
        String billId = getStringInput("Enter Bill ID: ");
        Bill bill = billingService.getBill(billId);
        
        if (bill == null) {
            System.out.println("Bill not found.");
            return;
        }
        
        if (bill.isPaid()) {
            System.out.println("Bill is already paid.");
            return;
        }
        
        System.out.println("Total Amount: ₹" + bill.getTotalAmount());
        double amount = getDoubleInput("Enter payment amount: ");
        String method = getStringInput("Enter payment method (Cash/Card/UPI): ");
        
        billingService.processPayment(billId, amount, method);
    }
    
    private static void viewUnpaidBills() {
        List<Bill> unpaidBills = billingService.getUnpaidBills();
        
        if (unpaidBills.isEmpty()) {
            System.out.println("No unpaid bills.");
            return;
        }
        
        System.out.println("\n=== Unpaid Bills ===");
        for (Bill bill : unpaidBills) {
            System.out.println(bill);
        }
    }
    
    // ===== Reports & Analytics =====
    
    private static void reportsMenu() {
        System.out.println("\n=== Reports & Analytics ===");
        System.out.println("1. Doctor Statistics");
        System.out.println("2. Patient Statistics");
        System.out.println("3. Appointment Statistics");
        System.out.println("4. Revenue Statistics");
        System.out.println("0. Back");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: doctorStatistics(); break;
            case 2: patientStatistics(); break;
            case 3: appointmentStatistics(); break;
            case 4: revenueStatistics(); break;
        }
    }
    
    private static void doctorStatistics() {
        System.out.println("\n=== Doctor Statistics ===");
        System.out.println("Total Doctors: " + doctorService.getCount());
        System.out.println("Average Consultation Fee: ₹" + 
                         String.format("%.2f", doctorService.calculateAverageFee()));
        
        System.out.println("\nDoctors by Specialization:");
        for (Specialization spec : Specialization.values()) {
            long count = doctorService.searchBySpecialization(spec).size();
            if (count > 0) {
                System.out.println("  " + spec.getDisplayName() + ": " + count);
            }
        }
    }
    
    private static void patientStatistics() {
        System.out.println("\n=== Patient Statistics ===");
        System.out.println("Total Patients: " + patientService.getCount());
        System.out.println("Average Age: " + 
                         String.format("%.1f", patientService.calculateAverageAge()));
    }
    
    private static void appointmentStatistics() {
        System.out.println("\n=== Appointment Statistics ===");
        System.out.println("Total Appointments: " + appointmentService.getTotalAppointments());
        
        System.out.println("\nAppointments by Status:");
        Map<AppointmentStatus, Long> statusCounts = 
            appointmentService.getAppointmentCountByStatus();
        for (Map.Entry<AppointmentStatus, Long> entry : statusCounts.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
        
        System.out.println("\nAppointments per Doctor:");
        Map<String, Long> doctorCounts = appointmentService.getAppointmentsPerDoctor();
        for (Map.Entry<String, Long> entry : doctorCounts.entrySet()) {
            System.out.println("  Dr. " + entry.getKey() + ": " + entry.getValue());
        }
    }
    
    private static void revenueStatistics() {
        System.out.println("\n=== Revenue Statistics ===");
        System.out.println("Total Bills: " + billingService.getBillCount());
        System.out.println("Total Revenue (Paid): ₹" + 
                         String.format("%.2f", billingService.calculateTotalRevenue()));
        System.out.println("Pending Revenue (Unpaid): ₹" + 
                         String.format("%.2f", billingService.calculatePendingRevenue()));
    }
    
    // ===== AI Recommendations =====
    
    private static void aiMenu() {
        System.out.println("\n=== AI Recommendations ===");
        System.out.println("1. Recommend Doctor by Symptoms");
        System.out.println("0. Back");
        
        int choice = getIntInput("Enter choice: ");
        
        if (choice == 1) {
            recommendDoctorBySymptoms();
        }
    }
    
    private static void recommendDoctorBySymptoms() {
        String symptoms = getStringInput("Enter symptoms: ");
        
        System.out.println(AIHelper.getRecommendationExplanation(symptoms));
        
        List<Doctor> recommendations = AIHelper.recommendDoctor(symptoms, 
                                                               doctorService.getAll());
        
        if (recommendations.isEmpty()) {
            System.out.println("No doctors available for recommendation.");
            return;
        }
        
        System.out.println("\nRecommended Doctors:");
        for (Doctor doctor : recommendations) {
            System.out.println("  - Dr. " + doctor.getName() + 
                             " (" + doctor.getSpecialization() + 
                             ") - ₹" + doctor.getConsultationFee() +
                             " - " + doctor.getYearsOfExperience() + " years exp");
        }
    }
    
    // ===== Data Persistence =====
    
    private static void saveData() {
        try {
            doctorService.saveToCsv();
            patientService.saveToCsv();
            appointmentService.saveToCsv();
            System.out.println("\n✓ All data saved successfully!");
        } catch (Exception e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }
    
    private static void loadDataFromFiles() {
        try {
            System.out.println("Loading data from files...");
            doctorService.loadFromCsv();
            patientService.loadFromCsv();
            System.out.println("✓ Data loaded successfully!");
        } catch (Exception e) {
            System.err.println("Error loading data: " + e.getMessage());
        }
    }
    
    // ===== Initialize Test Data =====
    
    private static void initializeTestData() {
        System.out.println("Initializing test data...\n");
        
        try {
            // Add sample doctors
            doctorService.createDoctor("Rajesh Kumar", 45, "9876543210", "rajesh@hospital.com",
                                      Specialization.CARDIOLOGY, 1500.0, 20);
            doctorService.createDoctor("Priya Sharma", 38, "9876543211", "priya@hospital.com",
                                      Specialization.PEDIATRICS, 1000.0, 15);
            doctorService.createDoctor("Amit Patel", 42, "9876543212", "amit@hospital.com",
                                      Specialization.ORTHOPEDICS, 1200.0, 18);
            
            // Add sample patients
            patientService.createPatient("Ravi Singh", 30, "9123456780", "ravi@email.com",
                                        "O+", "123 Main St");
            patientService.createPatient("Anita Desai", 25, "9123456781", "anita@email.com",
                                        "A+", "456 Park Ave");
            
            System.out.println("✓ Test data initialized successfully!\n");
        } catch (Exception e) {
            System.err.println("Error initializing test data: " + e.getMessage());
        }
    }
    
    // ===== Helper Methods =====
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
    
    private static boolean getBooleanInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("true") || input.equals("yes") || input.equals("y");
    }
}