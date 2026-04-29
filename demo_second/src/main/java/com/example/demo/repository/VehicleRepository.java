package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    @Query(value = "SELECT vehicle_id, vehicle_name, maker_name, update_date, register_date FROM VehicleInfo;", nativeQuery = true)
    List<Vehicle> findAllVehicleSummaries();
} 
