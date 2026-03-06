package com.example.speedmonitoring.repository;

import com.example.speedmonitoring.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}