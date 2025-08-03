package com.ardauysal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ardauysal.entities.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
