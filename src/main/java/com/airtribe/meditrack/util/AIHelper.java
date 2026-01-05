package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.*;
import java.util.*;

/**
 * AIHelper - Rule-based AI for doctor recommendations
 * Optional bonus feature demonstrating AI capabilities
 */
public class AIHelper {
    
    // Symptom to specialization mapping
    private static final Map<String, Specialization> symptomMap;
    
    // Static initialization block
    static {
        symptomMap = new HashMap<>();
        
        // Cardiology symptoms
        symptomMap.put("chest pain", Specialization.CARDIOLOGY);
        symptomMap.put("heart", Specialization.CARDIOLOGY);
        symptomMap.put("palpitation", Specialization.CARDIOLOGY);
        symptomMap.put("blood pressure", Specialization.CARDIOLOGY);
        
        // Dermatology symptoms
        symptomMap.put("skin", Specialization.DERMATOLOGY);
        symptomMap.put("rash", Specialization.DERMATOLOGY);
        symptomMap.put("acne", Specialization.DERMATOLOGY);
        symptomMap.put("hair loss", Specialization.DERMATOLOGY);
        
        // Neurology symptoms
        symptomMap.put("headache", Specialization.NEUROLOGY);
        symptomMap.put("migraine", Specialization.NEUROLOGY);
        symptomMap.put("seizure", Specialization.NEUROLOGY);
        symptomMap.put("memory", Specialization.NEUROLOGY);
        
        // Pediatrics symptoms
        symptomMap.put("child", Specialization.PEDIATRICS);
        symptomMap.put("baby", Specialization.PEDIATRICS);
        symptomMap.put("infant", Specialization.PEDIATRICS);
        
        // Orthopedics symptoms
        symptomMap.put("bone", Specialization.ORTHOPEDICS);
        symptomMap.put("joint", Specialization.ORTHOPEDICS);
        symptomMap.put("fracture", Specialization.ORTHOPEDICS);
        symptomMap.put("back pain", Specialization.ORTHOPEDICS);
        symptomMap.put("knee", Specialization.ORTHOPEDICS);
        
        // Ophthalmology symptoms
        symptomMap.put("eye", Specialization.OPHTHALMOLOGY);
        symptomMap.put("vision", Specialization.OPHTHALMOLOGY);
        symptomMap.put("sight", Specialization.OPHTHALMOLOGY);
        
        // Dentistry symptoms
        symptomMap.put("tooth", Specialization.DENTISTRY);
        symptomMap.put("dental", Specialization.DENTISTRY);
        symptomMap.put("gum", Specialization.DENTISTRY);
        
        // Psychiatry symptoms
        symptomMap.put("depression", Specialization.PSYCHIATRY);
        symptomMap.put("anxiety", Specialization.PSYCHIATRY);
        symptomMap.put("stress", Specialization.PSYCHIATRY);
        symptomMap.put("mental", Specialization.PSYCHIATRY);
        
        // Gynecology symptoms
        symptomMap.put("pregnancy", Specialization.GYNECOLOGY);
        symptomMap.put("menstrual", Specialization.GYNECOLOGY);
        symptomMap.put("women", Specialization.GYNECOLOGY);
    }
    
    /**
     * Recommend doctor based on symptoms
     * @param symptoms Patient symptoms
     * @param doctors List of available doctors
     * @return List of recommended doctors
     */
    public static List<Doctor> recommendDoctor(String symptoms, List<Doctor> doctors) {
        List<Doctor> recommendations = new ArrayList<>();
        
        if (symptoms == null || symptoms.trim().isEmpty()) {
            return recommendations;
        }
        
        String lowerSymptoms = symptoms.toLowerCase();
        Set<Specialization> matchedSpecializations = new HashSet<>();
        
        // Find matching specializations
        for (Map.Entry<String, Specialization> entry : symptomMap.entrySet()) {
            if (lowerSymptoms.contains(entry.getKey())) {
                matchedSpecializations.add(entry.getValue());
            }
        }
        
        // If no match, recommend general medicine
        if (matchedSpecializations.isEmpty()) {
            matchedSpecializations.add(Specialization.GENERAL_MEDICINE);
        }
        
        // Find doctors with matched specializations
        for (Doctor doctor : doctors) {
            if (matchedSpecializations.contains(doctor.getSpecialization()) && doctor.isAvailable()) {
                recommendations.add(doctor);
            }
        }
        
        // Sort by experience (descending)
        recommendations.sort((d1, d2) -> Integer.compare(d2.getYearsOfExperience(), d1.getYearsOfExperience()));
        
        return recommendations;
    }
    
    /**
     * Suggest appointment slots based on availability
     * @param doctor Doctor for appointment
     * @param existingAppointments Existing appointments
     * @return List of suggested time slots
     */
    public static List<String> suggestAppointmentSlots(Doctor doctor, List<Appointment> existingAppointments) {
        List<String> slots = new ArrayList<>();
        
        if (!doctor.isAvailable()) {
            return slots;
        }
        
        // Generate time slots for next 7 days (9 AM to 5 PM)
        for (int day = 1; day <= 7; day++) {
            for (int hour = 9; hour <= 17; hour++) {
                slots.add("Day " + day + " at " + hour + ":00");
            }
        }
        
        // Return first 10 slots
        return slots.subList(0, Math.min(10, slots.size()));
    }
    
    /**
     * Get specialization recommendation explanation
     * @param symptoms Patient symptoms
     * @return Explanation string
     */
    public static String getRecommendationExplanation(String symptoms) {
        if (symptoms == null || symptoms.trim().isEmpty()) {
            return "No symptoms provided. Consider consulting a General Medicine doctor.";
        }
        
        String lowerSymptoms = symptoms.toLowerCase();
        StringBuilder explanation = new StringBuilder("Based on your symptoms: ");
        
        boolean foundMatch = false;
        for (Map.Entry<String, Specialization> entry : symptomMap.entrySet()) {
            if (lowerSymptoms.contains(entry.getKey())) {
                explanation.append("\n  - '").append(entry.getKey()).append("' suggests ")
                          .append(entry.getValue().getDisplayName());
                foundMatch = true;
            }
        }
        
        if (!foundMatch) {
            explanation.append("\n  No specific specialization match. Recommending General Medicine.");
        }
        
        return explanation.toString();
    }
}
