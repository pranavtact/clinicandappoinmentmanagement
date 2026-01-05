package com.airtribe.meditrack.constants;

/**
 * Application-wide constants
 * Demonstrates use of static variables and initialization
 */
public class Constants {
    
    // Private constructor to prevent instantiation
    private Constants() {
        throw new UnsupportedOperationException("Constants class cannot be instantiated");
    }
    
    // Tax rate for billing
    public static final double TAX_RATE = 0.18; // 18% GST
    
    // File paths for data persistence
    public static final String DOCTORS_FILE_PATH = "data/doctors.csv";
    public static final String PATIENTS_FILE_PATH = "data/patients.csv";
    public static final String APPOINTMENTS_FILE_PATH = "data/appointments.csv";
    public static final String SERIALIZED_DATA_PATH = "data/serialized/";
    
    // Application configuration
    public static final String APP_NAME = "MediTrack";
    public static final String APP_VERSION = "1.0.0";
    
    // Validation constants
    public static final int MIN_AGE = 0;
    public static final int MAX_AGE = 150;
    public static final int MIN_PHONE_LENGTH = 10;
    public static final int MAX_PHONE_LENGTH = 15;
    
    // Billing constants
    public static final double MIN_FEE = 100.0;
    public static final double MAX_FEE = 100000.0;
    
    // Static block for initialization
    static {
        System.out.println("Loading " + APP_NAME + " v" + APP_VERSION);
        System.out.println("Tax Rate: " + (TAX_RATE * 100) + "%");
    }
    
    // Date format
    public static final String DATE_FORMAT = "dd-MM-yyyy";
    public static final String DATE_TIME_FORMAT = "dd-MM-yyyy HH:mm";
}
