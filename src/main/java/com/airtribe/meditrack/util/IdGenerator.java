package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * IdGenerator - Singleton pattern for generating unique IDs
 * Demonstrates both eager and lazy initialization
 */
public class IdGenerator {
    
    // Eager initialization - instance created at class loading
    private static final IdGenerator EAGER_INSTANCE = new IdGenerator();
    
    // Lazy initialization - instance created when needed
    private static IdGenerator lazyInstance;
    
    // Atomic counters for thread-safe ID generation
    private final AtomicInteger doctorCounter;
    private final AtomicInteger patientCounter;
    private final AtomicInteger appointmentCounter;
    private final AtomicInteger billCounter;
    
    // Static block
    static {
        System.out.println("IdGenerator class loaded (Singleton pattern)");
    }
    
    /**
     * Private constructor - prevents direct instantiation
     */
    private IdGenerator() {
        this.doctorCounter = new AtomicInteger(1000);
        this.patientCounter = new AtomicInteger(2000);
        this.appointmentCounter = new AtomicInteger(3000);
        this.billCounter = new AtomicInteger(4000);
    }
    
    /**
     * Get eager singleton instance
     * @return IdGenerator instance
     */
    public static IdGenerator getEagerInstance() {
        return EAGER_INSTANCE;
    }
    
    /**
     * Get lazy singleton instance (thread-safe)
     * @return IdGenerator instance
     */
    public static synchronized IdGenerator getLazyInstance() {
        if (lazyInstance == null) {
            lazyInstance = new IdGenerator();
        }
        return lazyInstance;
    }
    
    /**
     * Get the default instance (using eager initialization)
     * @return IdGenerator instance
     */
    public static IdGenerator getInstance() {
        return getEagerInstance();
    }
    
    /**
     * Generate doctor ID
     * @return Unique doctor ID
     */
    public String generateDoctorId() {
        return "DOC" + doctorCounter.getAndIncrement();
    }
    
    /**
     * Generate patient ID
     * @return Unique patient ID
     */
    public String generatePatientId() {
        return "PAT" + patientCounter.getAndIncrement();
    }
    
    /**
     * Generate appointment ID
     * @return Unique appointment ID
     */
    public String generateAppointmentId() {
        return "APT" + appointmentCounter.getAndIncrement();
    }
    
    /**
     * Generate bill ID
     * @return Unique bill ID
     */
    public String generateBillId() {
        return "BILL" + billCounter.getAndIncrement();
    }
    
    /**
     * Reset all counters (for testing)
     */
    public void resetCounters() {
        doctorCounter.set(1000);
        patientCounter.set(2000);
        appointmentCounter.set(3000);
        billCounter.set(4000);
    }
    
    /**
     * Get current counter values
     */
    public void displayCounters() {
        System.out.println("Current ID Counters:");
        System.out.println("  Doctors: " + doctorCounter.get());
        System.out.println("  Patients: " + patientCounter.get());
        System.out.println("  Appointments: " + appointmentCounter.get());
        System.out.println("  Bills: " + billCounter.get());
    }
}
