package com.example.policy.repository;


import com.example.policy.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CustomerRepository {
    private final ConcurrentHashMap<Long, Customer> customerMap = new ConcurrentHashMap<>();


    private final AtomicLong idGenerator = new AtomicLong(1);


    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            customer.setId(idGenerator.getAndIncrement());
        }
        customerMap.put(customer.getId(), customer);
        return customer;
    }


    public Optional<Customer> findById(Long id) {
        return Optional.ofNullable(customerMap.get(id));
    }


    public List<Customer> findAll() {
        return new ArrayList<>(customerMap.values());
    }

}
