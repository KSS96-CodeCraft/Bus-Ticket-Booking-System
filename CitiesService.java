package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.entity.Cities;



public interface CitiesService {

	List<Cities> findAllCities();

	Optional<Cities> findCitiesById(Long id);

	void saveCities(Cities cities);

	void deleteCities(Long id);

	Cities getCitiesById(Long id);

	void updateCities(Long id, Cities cities);
}
