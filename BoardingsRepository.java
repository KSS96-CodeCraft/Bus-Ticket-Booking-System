package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.Boardings;

public interface BoardingsRepository extends JpaRepository<Boardings, Long> {

}
