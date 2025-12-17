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
@Table(name="droppings")
public class Droppings {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "droppings_seq")
	@SequenceGenerator(name = "droppings_seq", sequenceName = "droppings_seq", allocationSize = 1)
	@Column(name = "dropping_id")
	private Long droppingId;
	private String dropping_point;
	@ManyToOne(fetch = FetchType.LAZY, cascade = { CascadeType.MERGE })
    @JoinColumn(name = "address_id")
    private Address address;
	@ManyToOne(fetch = FetchType.LAZY, cascade = { CascadeType.MERGE })
    @JoinColumn(name = "bus_id")
    private Bus bus;
	@ManyToOne(fetch = FetchType.LAZY, cascade = { CascadeType.MERGE })
	@JoinColumn(name = "id")
	private User user;
	public Droppings() {}
	public Long getStationId() {
		return droppingId;
	}
	public Long getDroppingId() {
		return droppingId;
	}
	public void setDroppingId(Long droppingId) {
		this.droppingId = droppingId;
	}
	public String getDropping_point() {
		return dropping_point;
	}
	public void setDropping_point(String dropping_point) {
		this.dropping_point = dropping_point;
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
