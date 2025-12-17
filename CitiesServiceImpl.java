package com.luminar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Cities;
import com.luminar.repository.CitiesRepository;

import jakarta.persistence.EntityNotFoundException;
@Service
public class CitiesServiceImpl implements CitiesService{

	@Autowired
	private CitiesRepository citiesRepository;
	@Override
	public List<Cities> findAllCities() {
		return citiesRepository.findAll();
	}

	@Override
	public Optional<Cities> findCitiesById(Long id) {
		return citiesRepository.findById(id);
	}

	@Override
	public void saveCities(Cities cities) {
		citiesRepository.save(cities);
		
	}

	@Override
	public void deleteCities(Long id) {
		citiesRepository.deleteById(id);
		
	}

	@Override
	public Cities getCitiesById(Long id) {
		return citiesRepository.findById(id).get();
	}

	@Override
	public void updateCities(Long id, Cities cities) {
		if(citiesRepository.existsById(id)) {
			cities.setId(id);
			citiesRepository.save(cities);
		}else {
			throw new EntityNotFoundException("Cities not Found with Id: "+ id);
		}
		
	}

}
