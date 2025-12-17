package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.entity.Driver;

public interface DriverService {
	List<Driver> findAllDrivers();

	Optional<Driver> findDriverById(Long id);

	Driver saveDriver(Driver driver);

	Driver updateDriver(Long id, Driver driver);

	void deleteDriver(Long id);
}
