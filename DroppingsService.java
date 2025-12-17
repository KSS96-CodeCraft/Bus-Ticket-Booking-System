package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.entity.Droppings;


public interface DroppingsService {

	List<Droppings> findAllDroppings();

	Optional<Droppings> findDroppingsById(Long id);

	void saveDroppings(Droppings droppings);

	void deleteDroppings(Long id);

	Droppings getDroppingsById(Long id);

	void updateDroppings(Long id, Droppings droppings);
}
