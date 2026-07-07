package com.example.customer.service;

import java.util.List;

import org.springframework.validation.BindingResult;

import com.example.customer.entity.Customer;

public interface CustomerService {
	public List<Customer> getCustomers();
	public void validateCustomer(Customer customer, BindingResult result);
	public Customer saveCustomer(Customer customer);
	public Customer updateCustomer(Long id, Customer customer);
	public boolean deleteCustomer(Long id);
	public Customer findById(Long id);
}
