package com.example.policy.service;


import com.example.policy.exception.BusinessValidationException;
import com.example.policy.model.Customer;
import com.example.policy.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void testSaveCustomer_ValidCustomer_ReturnsSavedCustomer() {
        // Arrange: Create a valid customer
        Customer customer = new Customer(1L, "Alice", 30, "ABCDE1234F");
        when(customerRepository.save(any(Customer.class))).thenReturn(customer);

        // Act: Save the customer
        Customer saved = customerService.saveCustomer(customer);

        // Assert: Verify results
        assertNotNull(saved);
        assertEquals("Alice", saved.getName());
        verify(customerRepository, times(1)).save(customer);
    }

    @Test
    void testSaveCustomer_InvalidAge_ThrowsException() {
        // Arrange: Age 17 is below the 18-65 rule
        Customer invalidCustomer = new Customer(1L, "Bob", 17, "ABCDE1234F");

        // Act & Assert
        assertThrows(BusinessValidationException.class, () -> customerService.saveCustomer(invalidCustomer));
    }

    @Test
    void testSaveCustomer_MissingName_ThrowsException() {
        // Arrange: Name is null[cite: 17]
        Customer invalidCustomer = new Customer(1L, "", 25, "ABCDE1234F");

        // Act & Assert
        assertThrows(BusinessValidationException.class, () -> customerService.saveCustomer(invalidCustomer));
    }

    @Test
    void testGetCustomerById_NotFound_ThrowsException() {
        // Arrange: Repository returns empty[cite: 17, 22]
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(BusinessValidationException.class, () -> customerService.getCustomerById(99L));
    }



}
