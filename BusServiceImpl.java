package com.luminar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Bus;
import com.luminar.repository.BusRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class BusServiceImpl implements BusService {

	@Autowired
	private BusRepository busRepository;

	@Override
	public List<Bus> findAllBuses() {
		return busRepository.findAll();
	}

	public Optional<Bus> findBusById(Long id) {
		return busRepository.findById(id);
	}

	public void saveBus(Bus bus) {
			busRepository.save(bus);
		}
	@Override
	public void deleteBus(Long id) {
		busRepository.deleteById(id);

	}

	@Override
	public Bus getBusById(Long id) {
		return busRepository.findById(id).get();
	}

	@Override
	public void updateBus(Long id, Bus bus) {
		if (busRepository.existsById(id)) {
            bus.setId(id); // Ensure the ID is set for the update
            busRepository.save(bus); // Save or update the bus
        } else {
            throw new EntityNotFoundException("Bus not found with id: " + id);
        }
		
	}

}
