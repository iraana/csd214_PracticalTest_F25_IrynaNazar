package com.test.services;

import com.test.entities.*;
import com.test.repositories.Repository;

import java.util.List;
import java.util.Optional;

public class VehicleService {

    private final Repository<VehicleEntity> repository;

    public VehicleService(Repository<VehicleEntity> repository) {
        this.repository = repository;
    }

    public VehicleEntity createCar(String make, String model, int year, int numDoors) {
        CarEntity car = new CarEntity(make, model, year, numDoors);
        return repository.save(car);
    }

    public VehicleEntity createMotorcycle(String make, String model, int year, boolean hasSidecar) {
        MotorcycleEntity moto = new MotorcycleEntity(make, model, year, hasSidecar);
        return repository.save(moto);
    }

    public List<VehicleEntity> getAllVehicles() {
        return repository.findAll();
    }

    public Optional<VehicleEntity> getVehicleById(Long id) {
        return repository.findById(id);
    }

    public boolean deleteVehicle(Long id) {
        repository.deleteById(id);
        return false;
    }

    public VehicleEntity updateVehicle(VehicleEntity entity) {
        return repository.save(entity);
    }


}
