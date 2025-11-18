package com.example.demo;

public class CustomerService {

	String addCustomerInDb(Customer c) {

		return "customer added";
	}

	
	
	Customer getCustomerFromDb() {

		Customer c = new Customer();
		c.setAddress("pune");
		c.setName("john");
		c.setEmail("j@gmail.com");
		return c;
	}

}
