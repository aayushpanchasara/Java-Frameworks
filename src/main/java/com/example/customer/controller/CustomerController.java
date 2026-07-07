package com.example.customer.controller;

import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.customer.entity.Customer;
import com.example.customer.service.CustomerService;
import com.example.customer.service.CustomerServiceImpl;
import jakarta.validation.Valid;

/*
Customer controller to handle the incoming HTTP request.
Complete Route Map
URL						HTTP Method		Controller Method		HTML Returned
/						GET					home()				home.html
/customers				GET				getCustomers()			customers.html
/customers/add			GET				showAddForm()			add-customer.html
/customers/save			POST			saveCustomer()		    Redirect /customers
/customers/edit/{id}	GET				showEditForm()			edit-customer.html
/customers/update		POST			updateCustomer()        Redirect /customers
/customers/delete/{id}	GET				deleteCustomer()	    Redirect /customers*/

@Controller
public class CustomerController {
	private final CustomerService customerService;
	CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}

	@GetMapping("/customers")
	public String getCustomers(Model model) {
		List<Customer> customerList = customerService.getCustomers();
		model.addAttribute("customers", customerList);
		return "customers";
	}
	
	@GetMapping("/customers/add")
	public String showAddForm(Model model) {
		model.addAttribute("customer", new Customer());
		return "add-customer";
	}
	
	@PostMapping("/customers/save")
	public String saveCustomer(@Valid @ModelAttribute("customer") Customer customer, BindingResult result, RedirectAttributes redirectAttributes) {
		customerService.validateCustomer(customer, result);
		if(result.hasErrors()) {
			return "add-customer";
		}
		customerService.saveCustomer(customer);
		redirectAttributes.addFlashAttribute("successMessage", "Customer Added Successfully.");
		return "redirect:/customers";
	}
	
	@GetMapping("/customers/edit/{id}")
	public String showEditForm(@PathVariable Long id, Model model) {
		Customer customer = customerService.findById(id);
		model.addAttribute("customer", customer);
		return "edit-customer";
	}
	
	@PostMapping("/customers/update")
	public String updateCustomer(@Valid @ModelAttribute("customer") Customer customer, BindingResult result, RedirectAttributes redirectAttributes) {
		customerService.validateCustomer(customer, result);
		if(result.hasErrors()) {
			return "edit-customer";
		}
		customerService.updateCustomer(customer.getId(), customer);
		redirectAttributes.addFlashAttribute("successMessage", "Customer Updated Successfully.");
		return "redirect:/customers";
	}
	
	@GetMapping("/customers/delete/{id}")
	public String deleteCustomer(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		customerService.deleteCustomer(id);
		redirectAttributes.addFlashAttribute("successMessage", "Customer Deleted Successfully.");
		return "redirect:/customers";
	}
}
