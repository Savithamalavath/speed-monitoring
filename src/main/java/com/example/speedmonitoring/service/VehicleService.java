package com.example.speedmonitoring.service;

import com.example.speedmonitoring.entity.Vehicle;
import com.example.speedmonitoring.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    // CREATE
    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // READ
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // UPDATE
    public Vehicle updateVehicle(Long id, Vehicle vehicleDetails) {
        Vehicle vehicle = vehicleRepository.findById(id).orElse(null);

        vehicle.setVehicleNumber(vehicleDetails.getVehicleNumber());
        vehicle.setOwnerName(vehicleDetails.getOwnerName());
        vehicle.setSpeed(vehicleDetails.getSpeed());

        return vehicleRepository.save(vehicle);
    }

    // DELETE
    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
    }
}
