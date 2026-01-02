package com.example.SpringBatchProcessing.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CUSTOMER_INFO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

	@Id
	@Column(name = "CUST_ID")
	private int id;
	@Column(name = "FIRST_NAME")
	private String firstName;
	@Column(name = "LAST_NAME") 
	private String lastName;
	@Column(name = "GENDER")
	private String gender;
	@Column(name = "EMAIL")
	private String email;
	@Column(name = "CONTACT_NO")
	private String contact;
	@Column(name = "DOB")
	private String dob;
}
