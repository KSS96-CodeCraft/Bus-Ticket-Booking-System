package com.luminar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Route;
import com.luminar.repository.RouteRepository;

@Service
public class RouteServiceImpl implements RouteService {

	@Autowired
	private RouteRepository routeRepository;

	@Override
	public List<Route> findAllRoutes() {
		return routeRepository.findAll();
	}

	@Override
	public Optional<Route> findRouteById(Long id) {
		return routeRepository.findById(id);
	}

	@Override
	public Route saveRoute(Route route) {
		return routeRepository.save(route);
	}

	@Override
	public Route updateRoute(Long id, Route route) {
		if (routeRepository.existsById(id)) {
			route.setRouteId(id);
			return routeRepository.save(route);
		}
		return null; 
	}

	@Override
	public void deleteRoute(Long id) {
		routeRepository.deleteById(id);
	}
}
