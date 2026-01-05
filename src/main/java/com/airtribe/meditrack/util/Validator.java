package com.airtribe.meditrack.util;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.exception.InvalidDataException;

/**
 * Validator utility class
 * Demonstrates centralized validation logic
 */
public class Validator {
    
    // Private constructor to prevent instantiation
    private Validator() {
        throw new UnsupportedOperationException("Validator is a utility class");
    }
    
    /**
     * Validate name
     * @param name Name to validate
     * @return true if valid
     * @throws InvalidDataException if invalid
     */
    public static boolean validateName(String name) throws InvalidDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidDataException("Name cannot be empty");
        }
        if (name.length() < 2) {
            throw new InvalidDataException("Name must be at least 2 characters long");
        }
        if (!name.matches("^[a-zA-Z\\s.]+$")) {
            throw new InvalidDataException("Name can only contain letters, spaces, and dots");
        }
        return true;
    }
    
    /**
     * Validate age
     * @param age Age to validate
     * @return true if valid
     * @throws InvalidDataException if invalid
     */
    public static boolean validateAge(int age) throws InvalidDataException {
        if (age < Constants.MIN_AGE || age > Constants.MAX_AGE) {
            throw new InvalidDataException("Age must be between " + Constants.MIN_AGE + 
                                         " and " + Constants.MAX_AGE);
        }
        return true;
    }
    
    /**
     * Validate phone number
     * @param phone Phone number to validate
     * @return true if valid
     * @throws InvalidDataException if invalid
     */
    public static boolean validatePhone(String phone) throws InvalidDataException {
        if (phone == null || phone.trim().isEmpty()) {
            return true; // Phone is optional
        }
        
        String cleanPhone = phone.replaceAll("[\\s-()]", "");
        if (cleanPhone.length() < Constants.MIN_PHONE_LENGTH || 
            cleanPhone.length() > Constants.MAX_PHONE_LENGTH) {
            throw new InvalidDataException("Phone number must be between " + 
                                         Constants.MIN_PHONE_LENGTH + " and " + 
                                         Constants.MAX_PHONE_LENGTH + " digits");
        }
        
        if (!cleanPhone.matches("^[0-9+]+$")) {
            throw new InvalidDataException("Phone number can only contain digits and +");
        }
        return true;
    }
    
    /**
     * Validate email
     * @param email Email to validate
     * @return true if valid
     * @throws InvalidDataException if invalid
     */
    public static boolean validateEmail(String email) throws InvalidDataException {
        if (email == null || email.trim().isEmpty()) {
            return true; // Email is optional
        }
        
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (!email.matches(emailRegex)) {
            throw new InvalidDataException("Invalid email format");
        }
        return true;
    }
    
    /**
     * Validate consultation fee
     * @param fee Fee to validate
     * @return true if valid
     * @throws InvalidDataException if invalid
     */
    public static boolean validateFee(double fee) throws InvalidDataException {
        if (fee < Constants.MIN_FEE || fee > Constants.MAX_FEE) {
            throw new InvalidDataException("Fee must be between ₹" + Constants.MIN_FEE + 
                                         " and ₹" + Constants.MAX_FEE);
        }
        return true;
    }
    
    /**
     * Validate ID format
     * @param id ID to validate
     * @return true if valid
     * @throws InvalidDataException if invalid
     */
    public static boolean validateId(String id) throws InvalidDataException {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidDataException("ID cannot be empty");
        }
        if (id.length() < 3) {
            throw new InvalidDataException("ID must be at least 3 characters long");
        }
        return true;
    }
    
    /**
     * Validate blood group
     * @param bloodGroup Blood group to validate
     * @return true if valid
     * @throws InvalidDataException if invalid
     */
    public static boolean validateBloodGroup(String bloodGroup) throws InvalidDataException {
        if (bloodGroup == null || bloodGroup.trim().isEmpty()) {
            return true; // Blood group is optional
        }
        
        String[] validGroups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        for (String group : validGroups) {
            if (group.equalsIgnoreCase(bloodGroup.trim())) {
                return true;
            }
        }
        throw new InvalidDataException("Invalid blood group. Valid groups: A+, A-, B+, B-, AB+, AB-, O+, O-");
    }
}
