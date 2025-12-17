package com.luminar.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "bus_type")
public class BusType {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bus_type_seq")
	@SequenceGenerator(name = "bus_type_seq", sequenceName = "bus_type_seq", allocationSize = 1)
	private Long id;
	private String busName;
	@OneToMany(mappedBy = "busType", cascade = CascadeType.ALL)
	private List<Bus> busList = new ArrayList<>();

	public BusType() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getBusName() {
		return busName;
	}

	public void setBusName(String busName) {
		this.busName = busName;
	}

	public List<Bus> getBusList() {
		return busList;
	}

	public void setBusList(List<Bus> busList) {
		this.busList = busList;
	}

}
