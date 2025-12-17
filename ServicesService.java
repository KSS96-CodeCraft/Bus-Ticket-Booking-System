package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.entity.Services;


public interface ServicesService {
	List<Services> findAllServices();
	Optional<Services> findServiceById(Long id);
	void saveService(Services service);
	void deleteService(Long id);
	Services getServiceById(Long id);
	void updateService(Long id, Services service);
}
