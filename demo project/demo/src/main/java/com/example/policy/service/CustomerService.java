package com.example.policy.service;

import com.example.policy.exception.BusinessValidationException;
import com.example.policy.model.Customer;
import com.example.policy.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }


    public Customer saveCustomer(Customer customer) {
        validateCustomer(customer);
        return customerRepository.save(customer);
    }


    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    public Customer updateCustomer(Long id, Customer updatedCustomer) {

        Customer existingCustomer = getCustomerById(id);


        validateCustomer(updatedCustomer);


        existingCustomer.setName(updatedCustomer.getName());
        existingCustomer.setAge(updatedCustomer.getAge());
        existingCustomer.setPan(updatedCustomer.getPan());


        return customerRepository.save(existingCustomer);
    }




    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new BusinessValidationException("Customer not found with ID: " + id));
    }


    private void validateCustomer(Customer customer) {
        if (customer.getName() == null || customer.getName().trim().isEmpty()) {
            throw new BusinessValidationException("Customer name is mandatory.");
        }
        if (customer.getAge() < 18 || customer.getAge() > 65) {
            throw new BusinessValidationException("Customer age must be between 18 and 65 years.");
        }
    }

}
