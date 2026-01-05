package com.airtribe.meditrack.entity;

import java.io.Serializable;

/**
 * Abstract base class for all medical entities
 * Demonstrates abstraction and common behavior
 */
public abstract class MedicalEntity implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // Instance variable
    protected String id;
    protected long createdTimestamp;
    
    // Static variable to track total entities created
    private static int totalEntitiesCreated = 0;
    
    // Static block initialization
    static {
        System.out.println("MedicalEntity class loaded");
        totalEntitiesCreated = 0;
    }
    
    /**
     * Constructor
     */
    public MedicalEntity(String id) {
        this.id = id;
        this.createdTimestamp = System.currentTimeMillis();
        totalEntitiesCreated++;
    }
    
    // Abstract methods that subclasses must implement
    public abstract String getEntityType();
    public abstract void displayInfo();
    
    // Concrete methods
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public long getCreatedTimestamp() {
        return createdTimestamp;
    }
    
    public static int getTotalEntitiesCreated() {
        return totalEntitiesCreated;
    }
    
    @Override
    public String toString() {
        return getEntityType() + " [ID=" + id + "]";
    }
}
