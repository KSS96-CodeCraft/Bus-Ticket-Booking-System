package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.entity.Booking;

public interface BookingService {
	List<Booking> findAllBookings();

	Optional<Booking> findBookingById(Long id);

	Booking saveBooking(Booking booking);

	Booking updateBooking(Long id, Booking booking);

	void deleteBooking(Long id);
}
