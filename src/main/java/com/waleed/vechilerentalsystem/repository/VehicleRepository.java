package com.waleed.vechilerentalsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.waleed.vechilerentalsystem.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

}