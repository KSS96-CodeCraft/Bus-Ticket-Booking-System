package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.Droppings;

public interface DroppingsRepository extends JpaRepository<Droppings, Long> {

}
