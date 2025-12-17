package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.luminar.entity.Driver;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    
}
