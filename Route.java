package com.luminar.entity;

import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "bus_route")
public class Route {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bus_route_seq")
	@SequenceGenerator(name = "bus_route_seq", sequenceName = "bus_route_seq", allocationSize = 1)
	@Column(name = "route_id")
	private Long routeId;
	private String tripRoute;
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "boarding_id")
	private Boardings boardings;
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "dropping_id")
	private Droppings droppings;
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "bus_id")
	private Bus bus;
	private Time depTime;
	@Column(name = "date")
	private Date depDate;
	private int estTime;
	private double unitPrice;
	@OneToMany(mappedBy = "booking")
	private List<Booking> bookingList = new ArrayList<>();

	public Route() {
	}

	public Boardings getBoardings() {
		return boardings;
	}

	public void setBoardings(Boardings boardings) {
		this.boardings = boardings;
	}

	public Droppings getDroppings() {
		return droppings;
	}

	public void setDroppings(Droppings droppings) {
		this.droppings = droppings;
	}

	public Long getRouteId() {
		return routeId;
	}

	public void setRouteId(Long routeId) {
		this.routeId = routeId;
	}

	public String getTripRoute() {
		return tripRoute;
	}

	public void setTripRoute(String tripRoute) {
		this.tripRoute = tripRoute;
	}

	public Bus getBus() {
		return bus;
	}

	public void setBus(Bus bus) {
		this.bus = bus;
	}

	public Time getDepTime() {
		return depTime;
	}

	public void setDepTime(Time depTime) {
		this.depTime = depTime;
	}

	public Date getDepDate() {
		return depDate;
	}

	public void setDepDate(Date depDate) {
		this.depDate = depDate;
	}

	public int getEstTime() {
		return estTime;
	}

	public void setEstTime(int estTime) {
		this.estTime = estTime;
	}

	public double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public List<Booking> getBookingList() {
		return bookingList;
	}

	public void setBookingList(List<Booking> bookingList) {
		this.bookingList = bookingList;
	}

}
