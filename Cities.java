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
@Table(name = "cities")
public class Cities {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cities_seq")
	@SequenceGenerator(name = "cities_seq", sequenceName = "cities_seq", allocationSize = 1)
	private Long id;
	private String cityName;
	@OneToMany(mappedBy = "address", cascade = CascadeType.ALL)
	private List<Address> addressList = new ArrayList<>();

	public Cities() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public List<Address> getAddressList() {
		return addressList;
	}

	public void setAddressList(List<Address> addressList) {
		this.addressList = addressList;
	}

}
