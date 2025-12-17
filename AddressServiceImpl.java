package com.luminar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Address;
import com.luminar.repository.AddressRepository;

import jakarta.persistence.EntityNotFoundException;
@Service
public class AddressServiceImpl implements AddressService {

	@Autowired
	private AddressRepository addressRepository;
	@Override
	public List<Address> findAllAddresses() {
		return addressRepository.findAll();
	}

	@Override
	public Optional<Address> findAddressById(Long id) {
		return addressRepository.findById(id);
	}

	@Override
	public void saveAddress(Address address) {
		addressRepository.save(address);
		
	}

	@Override
	public void deleteAddress(Long id) {
		addressRepository.deleteById(id);
		
	}

	@Override
	public Address getAddressById(Long id) {
		return addressRepository.findById(id).get();
	}

	@Override
	public void updateAddress(Long id, Address address) {
		if(addressRepository.existsById(id)) {
			address.setAddressId(id);
			addressRepository.save(address);
		}else {
			throw new EntityNotFoundException("Address Not Found with Id: "+ id);
		}
		
	}

}
