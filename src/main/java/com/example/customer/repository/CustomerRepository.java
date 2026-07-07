package com.example.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customer.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
	public boolean existsByEmailAndIdNot(String email, Long id);
	public boolean existsByMobileAndIdNot(String mobile, Long id);
}
