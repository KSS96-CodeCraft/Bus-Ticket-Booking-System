package com.luminar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Services;
import com.luminar.repository.ServicesRepository;

import jakarta.persistence.EntityNotFoundException;
@Service
public class ServicesServiceImpl implements ServicesService{

	@Autowired ServicesRepository servicesRepository;
	@Override
	public List<Services> findAllServices() {
		return servicesRepository.findAll();
	}

	@Override
	public Optional<Services> findServiceById(Long id) {
		return servicesRepository.findById(id);
	}

	@Override
	public void saveService(Services service) {
		servicesRepository.save(service);
		
	}

	@Override
	public void deleteService(Long id) {
		servicesRepository.deleteById(id);
		
	}

	@Override
	public Services getServiceById(Long id) {
		return servicesRepository.findById(id).get();
	}

	@Override
	public void updateService(Long id, Services service) {
		if(servicesRepository.existsById(id)) {
			service.setServiceId(id);
			servicesRepository.save(service);
		}else {
			throw new EntityNotFoundException("Service not found with id: " + id);
		}
		
	}

}
