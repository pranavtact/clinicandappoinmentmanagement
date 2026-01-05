package com.airtribe.meditrack.entity;

/**
 * Enum representing different medical specializations
 */
public enum Specialization {
    CARDIOLOGY("Cardiology", "Heart and cardiovascular system"),
    DERMATOLOGY("Dermatology", "Skin, hair, and nails"),
    NEUROLOGY("Neurology", "Brain and nervous system"),
    PEDIATRICS("Pediatrics", "Children's health"),
    ORTHOPEDICS("Orthopedics", "Bones, joints, and muscles"),
    GENERAL_MEDICINE("General Medicine", "General health care"),
    OPHTHALMOLOGY("Ophthalmology", "Eyes and vision"),
    DENTISTRY("Dentistry", "Teeth and oral health"),
    PSYCHIATRY("Psychiatry", "Mental health"),
    GYNECOLOGY("Gynecology", "Women's reproductive health");

    private final String displayName;
    private final String description;

    // Constructor
    Specialization(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    // Getters
    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
