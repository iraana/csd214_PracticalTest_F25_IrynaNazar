package com.test.repositories;


import com.test.entities.VehicleEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;
import java.util.Optional;


/**
 * A concrete implementation of the Repository interface that uses JPA and a MySQL database.
 * This repository is intended for production use, persisting data to a permanent database store.
 * It handles the lifecycle of the EntityManager and transactions for each operation.
 */
public class MySQLVehicleRepository implements Repository<VehicleEntity> {


    private final EntityManagerFactory emf;

    /**
     * Constructs the repository and initializes the EntityManagerFactory for the "default"
     * persistence unit, which is configured for the MySQL database.
     */
    public MySQLVehicleRepository() {
        // The name "default" must match the persistence-unit name for MySQL in persistence.xml
        this.emf = Persistence.createEntityManagerFactory("default");
    }


    @Override
    public Optional<VehicleEntity> findById(Long id) {
        try (EntityManager em = emf.createEntityManager()) {
            VehicleEntity entity = em.find(VehicleEntity.class, id);
            return Optional.ofNullable(entity);
        }
    }


    @Override
    public List<VehicleEntity> findAll() {
        try (EntityManager em = emf.createEntityManager()) {
            // This JPQL query is identical to the one used in the H2 repository.
            return em.createQuery("SELECT p FROM VehicleEntity p", VehicleEntity.class)
                    .getResultList();
        }
    }


    @Override
    public VehicleEntity save(VehicleEntity entity) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            // Merge handles both new entities (INSERT) and existing entities (UPDATE).
            VehicleEntity savedEntity = em.merge(entity);
            em.getTransaction().commit();
            return savedEntity;
        } finally {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            em.close();
        }
    }


    @Override
    public void deleteById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            // Find the managed entity first before attempting to remove it.
            VehicleEntity entityToRemove = em.find(VehicleEntity.class, id);
            if (entityToRemove != null) {
                em.remove(entityToRemove);
            }
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            em.close();
        }
    }


    /**
     * Closes the EntityManagerFactory to release all database connections and resources.
     * This is a crucial step for shutting down the application cleanly.
     */
    @Override
    public void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}