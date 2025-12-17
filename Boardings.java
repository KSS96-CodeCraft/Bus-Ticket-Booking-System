package com.luminar.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "boardings")
public class Boardings {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "boardings_seq")
	@SequenceGenerator(name = "boardings_seq", sequenceName = "boardings_seq", allocationSize = 1)
	@Column(name = "boarding_id")
	private Long boardingId;
	private String boarding_point;
	@ManyToOne(fetch = FetchType.LAZY, cascade = { CascadeType.MERGE })
	@JoinColumn(name = "address_id")
	private Address address;
	@ManyToOne(fetch = FetchType.LAZY, cascade = { CascadeType.MERGE })
	@JoinColumn(name = "bus_id")
	private Bus bus;
	@ManyToOne(fetch = FetchType.LAZY, cascade = { CascadeType.MERGE })
	@JoinColumn(name = "user_id")
	private User user;

	public Boardings() {
	}

	public Long getBoardingId() {
		return boardingId;
	}

	public void setBoardingId(Long stationId) {
		this.boardingId = stationId;
	}

	public String getBoarding_point() {
		return boarding_point;
	}

	public void setBoarding_point(String boarding_point) {
		this.boarding_point = boarding_point;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public Bus getBus() {
		return bus;
	}

	public void setBus(Bus bus) {
		this.bus = bus;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

}
