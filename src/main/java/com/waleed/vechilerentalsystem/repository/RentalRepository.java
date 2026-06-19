package com.waleed.vechilerentalsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.waleed.vechilerentalsystem.entity.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long> {

}
