package com.luminar.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "bus_services")
public class Services {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bus_services_seq")
	@SequenceGenerator(name = "bus_services_seq", sequenceName = "bus_services_seq", allocationSize = 1)
	@Column(name = "service_id")
	private Long serviceId;
	private String services;
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "bus_id")
	private Bus bus;

	public Services() {}

	public Long getServiceId() {
		return serviceId;
	}

	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
	}

	public String getServices() {
		return services;
	}

	public void setServices(String services) {
		this.services = services;
	}

	public Bus getBus() {
		return bus;
	}

	public void setBus(Bus bus) {
		this.bus = bus;
	}
}
