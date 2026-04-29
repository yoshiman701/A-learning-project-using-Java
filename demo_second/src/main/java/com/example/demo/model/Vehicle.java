package com.example.demo.model;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name="vehicleinfo")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long vehicle_id;
    private String vehicle_name;
    private String maker_name;

    //@Column(name = "caslslwef")
    private java.time.LocalDateTime update_date;

    @PostConstruct
    public void init() {
        // しょきかじにエーブルにデータを入れれる。
        // if (repository.count() == 0) {
        //     SampleEntity entity = new SampleEntity();
        //     entity.setName("初期値");
        //     repository.save(entity);
        // }
    }
    // getterとsetter
    public Long getVehicle_id() {
        return vehicle_id;
    }

    public void setVehicle_id(Long vehicle_id) {
        this.vehicle_id = vehicle_id;
    }

    public String getVehicle_name() {
        return vehicle_name;
    }

    public void setVehicle_name(String vehicle_name) {
        this.vehicle_name = vehicle_name;
    }

    public String getMaker_name() {
        return maker_name;
    }

    public void setMaker_name(String maker_name) {
        this.maker_name = maker_name;
    }

    public java.time.LocalDateTime getUpdate_date() {
        return update_date;
    }

    public void setUpdate_date(java.time.LocalDateTime update_date) {
        this.update_date = update_date;
    }

    @PrePersist
    public void onPrePersist() {
        this.update_date = java.time.LocalDateTime.now();
    }

    @PreUpdate
    public void onPreUpdate() {
        this.update_date = java.time.LocalDateTime.now();
    }

}

