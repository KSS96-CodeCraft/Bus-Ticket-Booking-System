package com.luminar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Droppings;
import com.luminar.repository.DroppingsRepository;

import jakarta.persistence.EntityNotFoundException;
@Service
public class DroppingsServiceImpl implements DroppingsService {

	@Autowired
	private DroppingsRepository droppingsRepository;

	@Override
	public List<Droppings> findAllDroppings() {
		return droppingsRepository.findAll();
	}

	@Override
	public Optional<Droppings> findDroppingsById(Long id) {
		return droppingsRepository.findById(id);
	}

	@Override
	public void saveDroppings(Droppings droppings) {
		droppingsRepository.save(droppings);

	}

	@Override
	public void deleteDroppings(Long id) {
		droppingsRepository.deleteById(id);
	}

	@Override
	public Droppings getDroppingsById(Long id) {
		return droppingsRepository.findById(id).get();
	}

	@Override
	public void updateDroppings(Long id, Droppings droppings) {
		if (droppingsRepository.existsById(id)) {
			droppings.setDroppingId(id);
			droppingsRepository.save(droppings);
		} else {
			throw new EntityNotFoundException("Droppins not found with Id: " + id);
		}

	}

}
