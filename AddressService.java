package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.entity.Address;

public interface AddressService {

	List<Address> findAllAddresses();

	Optional<Address> findAddressById(Long id);

	void saveAddress(Address address);

	void deleteAddress(Long id);

	Address getAddressById(Long id);

	void updateAddress(Long id, Address address);
}
