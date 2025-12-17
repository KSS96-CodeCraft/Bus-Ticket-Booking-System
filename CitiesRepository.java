package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.Cities;

public interface CitiesRepository extends JpaRepository<Cities, Long> {

}
