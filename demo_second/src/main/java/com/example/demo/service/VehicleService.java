package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Vehicle;
import com.example.demo.repository.VehicleRepository;

import jakarta.transaction.Transactional;

@Service
public class VehicleService {
    
    private final VehicleRepository vehicleRepository;

    @Autowired
    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }
    @Transactional
    public List<Vehicle> findAllVehicleSummaries() {
        return vehicleRepository.findAllVehicleSummaries();
    }
    @Transactional
    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(Objects.requireNonNull(id));
    }
    @Transactional
    public Optional<Vehicle> getVehicleById(Long id) {
        System.err.println(vehicleRepository.findById(Objects.requireNonNull(id)));
        return vehicleRepository.findById(id);
    }
    @Transactional
    public Vehicle updateVehicle(Vehicle vehicleData) {
        Vehicle existVehicle = vehicleRepository.findById(Objects.requireNonNull(vehicleData.getVehicle_id())).orElseThrow();
        existVehicle.setMaker_name(vehicleData.getMaker_name());
        existVehicle.setVehicle_id(vehicleData.getVehicle_id());
        existVehicle.setVehicle_name(vehicleData.getVehicle_name());
        existVehicle.setUpdate_date(LocalDateTime.now());
        return vehicleRepository.save(existVehicle);
    }
}
