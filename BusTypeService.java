package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.entity.BusType;

public interface BusTypeService {

	List<BusType> findAllBusTypes();

	Optional<BusType> findBusTypeById(Long id);

	void saveBusType(BusType busType);

	void deleteBusType(Long id);

	void updateBusType(Long id, BusType updatedBusType);
}
