package com.example.demo.controller;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.model.Vehicle;
import com.example.demo.service.VehicleService;
import com.example.demo.utils.JwtTokenProvider;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {
    private final VehicleService vehicleService;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }
    @GetMapping("/getVheicleData")
    public ResponseEntity<?> getVheicleData(@CookieValue(value = "jwttoken", required = false) String token) {
        if(token == null || !this.jwtTokenProvider.validateToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        }
        List<Vehicle> vehicleList = vehicleService.findAllVehicleSummaries();
        return ResponseEntity.ok(vehicleList);
    }
    @PostMapping("/updateVehicleData")
    public ResponseEntity<?> updateVehicleData(@RequestBody Vehicle vehicle) {
        
            Optional<Vehicle> vehicleOptional = vehicleService.getVehicleById(vehicle.getVehicle_id());
            System.err.println(vehicleOptional.isPresent());
            if (!vehicleOptional.isPresent()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("データがありません");
            }
            Vehicle getData = vehicleOptional.get();
            LocalDateTime time = getData.getUpdate_date();
            if(!time.equals(vehicle.getUpdate_date())) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("更新済みです");
            }
        try {
            // 更新メソッド
            vehicleService.updateVehicle(vehicle);
            return ResponseEntity.ok("更新に成功しました");
        } catch(ResponseStatusException err) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("エラーが発生しました");
        }
        
    }
    @DeleteMapping("/deleteVehicleData")
    public ResponseEntity<String> deleteVehicleData(@RequestBody Vehicle vehicle) {
        System.out.println(vehicle.getVehicle_id());
        Optional<Vehicle> result = vehicleService.getVehicleById(vehicle.getVehicle_id());
        if(!result.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "車両はすでに存在しません");
        }
        vehicleService.deleteVehicle(vehicle.getVehicle_id());
        return ResponseEntity.ok("削除に成功しました");
    }
}
