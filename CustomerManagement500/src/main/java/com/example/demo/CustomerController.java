package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {

	
	@PostMapping("addCustomer")
	String addCustomer(@RequestBody Customer c)
	{
		CustomerService cs=new CustomerService();
		return cs.addCustomerInDb(c);
		
	}
	
	@GetMapping("getCustomer")
	Customer getCustomer()
	{
		CustomerService cs= new CustomerService();
		Customer c = cs.getCustomerFromDb();
		
		return c;
	}
	
	
	
}
