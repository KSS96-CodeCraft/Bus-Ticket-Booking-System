package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.entity.Bus;

public interface BusService {
	List<Bus> findAllBuses();

	Optional<Bus> findBusById(Long id);

	void saveBus(Bus bus);

	void deleteBus(Long id);

	Bus getBusById(Long id);

	void updateBus(Long id, Bus bus);
}
