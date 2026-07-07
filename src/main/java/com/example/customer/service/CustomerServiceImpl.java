package com.example.customer.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import com.example.customer.entity.Customer;
import com.example.customer.repository.CustomerRepository;

import jakarta.transaction.Transactional;

/* Customer service to handle the business login of CRUD*/
@Service
public class CustomerServiceImpl implements CustomerService{
	private final CustomerRepository customerRepository;
	public CustomerServiceImpl(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	@Override
	public List<Customer> getCustomers() {
		return customerRepository.findAll();
	}
	
	@Override
	public void validateCustomer(Customer customer, BindingResult result) {
		if(customerRepository.existsByEmailAndIdNot(customer.getEmail(), customer.getId())) {
			result.rejectValue("email", "email.exists", "Email already exists.");
		}
		if(customerRepository.existsByMobileAndIdNot(customer.getMobile(), customer.getId())) {
			result.rejectValue("mobile", "mobile.exists", "Mobile Number already exists.");
		}
	}
	
	@Override
	public Customer saveCustomer(Customer customer) {
		 return customerRepository.save(customer);
	}
	
	@Override
	@Transactional
	public Customer updateCustomer(Long id, Customer customer) {
		Customer customerToUpdate = customerRepository.findById(id).orElse(null);
		if(customerToUpdate != null) {
			customerToUpdate.setFirstName(customer.getFirstName());
			customerToUpdate.setLastName(customer.getLastName());
			customerToUpdate.setEmail(customer.getEmail());
			customerToUpdate.setDateOfBirth(customer.getDateOfBirth());
			customerToUpdate.setAge(customer.getAge());
			customerToUpdate.setGender(customer.getGender());
			customerToUpdate.setMobile(customer.getMobile());
			customerToUpdate.setAddressLine1(customer.getAddressLine1());
			customerToUpdate.setAddressLine2(customer.getAddressLine2());
			return customerRepository.save(customerToUpdate);
		}
		return null;
	}

	@Override
	@Transactional
	public boolean deleteCustomer(Long id) {
		Customer customerToDelete = customerRepository.findById(id).orElse(null);
		if(customerToDelete != null) {
			customerRepository.delete(customerToDelete);
			 return true;
		}
		return false;
	}
	
	@Override
	public Customer findById(Long id) {
		return customerRepository.findById(id).orElse(null);
	}
}
