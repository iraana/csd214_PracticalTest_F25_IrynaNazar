package com.test.repositories;


import com.test.entities.VehicleEntity;

import java.util.*;

/**
 * An in-memory implementation of the Repository interface for VehicleEntity.
 */
public class InMemoryVehicleRepository implements Repository<VehicleEntity> {

    private final Map<Long, VehicleEntity> vehicles = new HashMap<>();
    private Long nextId = 1L;

    /**
     * Retrieves a VehicleEntity by its ID from the in-memory map.
     *
     * @param id The ID of the entity to find.
     * @return an Optional containing the found entity, or an empty Optional if not found.
     */
    @Override
    public Optional<VehicleEntity> findById(Long id) {
        // The .ofNullable() factory method conveniently handles cases where the vehicle might not exist.
        return Optional.ofNullable(vehicles.get(id));
    }

    /**
     * Retrieves all VehicleEntity objects from the in-memory map.
     *
     * @return a List of all stored entities.
     */
    @Override
    public List<VehicleEntity> findAll() {
        return new ArrayList<>(vehicles.values());
    }

    /**
     * Saves or updates a VehicleEntity in the in-memory map.
     * If the entity's ID is null, a new ID is generated and assigned.
     *
     * @param entity The entity to save or update.
     * @return the saved entity with its ID assigned.
     */
    @Override
    public VehicleEntity save(VehicleEntity entity) {
        if (entity.getId() == null || entity.getId() == 0L) {
            // This is a new entity, so we generate and set its ID.
            entity.setId(nextId++);
        }
        // Add the new or updated entity to our map.
        vehicles.put(entity.getId(), entity);
        return entity;
    }

    /**
     * Deletes a VehicleEntity by its ID from the in-memory map.
     *
     * @param id The ID of the entity to delete.
     */
    @Override
    public void deleteById(Long id) {
        vehicles.remove(id);
    }

    /**
     * Helper method for tests to clear all data from the repository.
     */
    public void clear() {
        vehicles.clear();
        nextId = 1L;
    }
}