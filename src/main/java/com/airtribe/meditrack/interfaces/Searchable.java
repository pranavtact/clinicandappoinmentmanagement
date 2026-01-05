package com.airtribe.meditrack.interfaces;

import java.util.List;

/**
 * Interface for entities that can be searched
 * @param <T> The type of entity being searched
 */
public interface Searchable<T> {
    
    /**
     * Search by ID
     * @param id The ID to search for
     * @return The entity if found, null otherwise
     */
    T searchById(String id);
    
    /**
     * Search by name
     * @param name The name to search for
     * @return List of matching entities
     */
    List<T> searchByName(String name);
    
    /**
     * Get all entities
     * @return List of all entities
     */
    default List<T> getAll() {
        throw new UnsupportedOperationException("getAll() not implemented");
    }
}
