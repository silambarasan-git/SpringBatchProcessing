package com.example.SpringBatchProcessing.config;

import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

import com.example.SpringBatchProcessing.entity.Customer;

public class CustomerProcesser implements ItemProcessor<Customer, Customer>{

	@Override
	public @Nullable Customer process(Customer customer) throws Exception {
		// TODO Auto-generated method stub
		return customer;
	}

}
