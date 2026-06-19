package com.waleed.vechilerentalsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.waleed.vechilerentalsystem.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}