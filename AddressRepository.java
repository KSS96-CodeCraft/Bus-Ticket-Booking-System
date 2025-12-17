package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
