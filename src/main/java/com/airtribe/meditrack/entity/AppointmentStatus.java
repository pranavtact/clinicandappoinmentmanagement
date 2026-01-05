package com.airtribe.meditrack.entity;

/**
 * Enum representing different appointment statuses
 */
public enum AppointmentStatus {
    PENDING("Pending", "Appointment is pending confirmation"),
    CONFIRMED("Confirmed", "Appointment has been confirmed"),
    CANCELLED("Cancelled", "Appointment has been cancelled"),
    COMPLETED("Completed", "Appointment has been completed"),
    NO_SHOW("No Show", "Patient did not show up");

    private final String displayName;
    private final String description;

    // Constructor
    AppointmentStatus(String displayName, String description) {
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
