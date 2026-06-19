package com.waleed.vechilerentalsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

private String vehicleName;
private String vehicleType;
private String registrationNumber;
private Double rentPerDay;
private String status;

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getVehicleName() {
    return vehicleName;
}

public void setVehicleName(String vehicleName) {
    this.vehicleName = vehicleName;
}

public String getVehicleType() {
    return vehicleType;
}

public void setVehicleType(String vehicleType) {
    this.vehicleType = vehicleType;
}

public String getRegistrationNumber() {
    return registrationNumber;
}

public void setRegistrationNumber(String registrationNumber) {
    this.registrationNumber = registrationNumber;
}

public Double getRentPerDay() {
    return rentPerDay;
}

public void setRentPerDay(Double rentPerDay) {
    this.rentPerDay = rentPerDay;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}
}