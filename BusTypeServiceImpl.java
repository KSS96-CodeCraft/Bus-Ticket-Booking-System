package com.luminar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.BusType;
import com.luminar.repository.BusTypeRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class BusTypeServiceImpl implements BusTypeService {

	@Autowired
	private BusTypeRepository busTypeRepository;

	@Override
	public List<BusType> findAllBusTypes() {
		return busTypeRepository.findAll();
	}

    
    @Override
    public void saveBusType(BusType busType) {
    	if (busType.getId() != null && busTypeRepository.existsById(busType.getId())) {
            busTypeRepository.save(busType); // This will perform an update
        } else {
            busTypeRepository.save(busType); // This will perform a new insert
        }
    }

    @Override
    public void deleteBusType(Long id) {
        busTypeRepository.deleteById(id);
    }


	@Override
	public Optional<BusType> findBusTypeById(Long id) {
		return busTypeRepository.findById(id);
	}


	@Override
	public void updateBusType(Long id, BusType updatedBusType) {
		if (busTypeRepository.existsById(id)) {
			updatedBusType.setId(id); // Ensure the ID is set for the update
			busTypeRepository.save(updatedBusType); // Save or update the bus
        } else {
            throw new EntityNotFoundException("Bus not found with id: " + id);
        }
	}

}
