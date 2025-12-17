package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.entity.Route;

public interface RouteService {
	List<Route> findAllRoutes();

	Optional<Route> findRouteById(Long id);

	Route saveRoute(Route route);

	Route updateRoute(Long id, Route route);

	void deleteRoute(Long id);
}
