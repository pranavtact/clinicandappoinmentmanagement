package com.airtribe.meditrack.util;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Generic DataStore class for storing entities
 * Demonstrates generics in Java
 * @param <T> The type of entity to store
 */
public class DataStore<T> {
    
    // Using ConcurrentHashMap for thread-safety
    private final Map<String, T> data;
    private final String entityType;
    
    /**
     * Constructor
     * @param entityType The type of entity (for logging)
     */
    public DataStore(String entityType) {
        this.data = new ConcurrentHashMap<>();
        this.entityType = entityType;
    }
    
    /**
     * Add or update an entity
     * @param id Entity ID
     * @param entity Entity object
     */
    public void put(String id, T entity) {
        data.put(id, entity);
    }
    
    /**
     * Get an entity by ID
     * @param id Entity ID
     * @return Entity object or null if not found
     */
    public T get(String id) {
        return data.get(id);
    }
    
    /**
     * Remove an entity
     * @param id Entity ID
     * @return The removed entity or null
     */
    public T remove(String id) {
        return data.remove(id);
    }
    
    /**
     * Check if entity exists
     * @param id Entity ID
     * @return true if exists
     */
    public boolean contains(String id) {
        return data.containsKey(id);
    }
    
    /**
     * Get all entities
     * @return List of all entities
     */
    public List<T> getAll() {
        return new ArrayList<>(data.values());
    }
    
    /**
     * Get all IDs
     * @return Set of all IDs
     */
    public Set<String> getAllIds() {
        return new HashSet<>(data.keySet());
    }
    
    /**
     * Get size
     * @return Number of entities
     */
    public int size() {
        return data.size();
    }
    
    /**
     * Clear all data
     */
    public void clear() {
        data.clear();
    }
    
    /**
     * Check if empty
     * @return true if no entities
     */
    public boolean isEmpty() {
        return data.isEmpty();
    }
    
    /**
     * Get entity type
     * @return Entity type name
     */
    public String getEntityType() {
        return entityType;
    }
    
    /**
     * Display statistics
     */
    public void displayStats() {
        System.out.println(entityType + " DataStore:");
        System.out.println("  Total entries: " + size());
    }
    
    @Override
    public String toString() {
        return "DataStore<" + entityType + "> [size=" + size() + "]";
    }
}
