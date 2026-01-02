package com.example.SpringBatchProcessing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SpringBatchProcessing.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Integer>{

	
}
