package com.example.service;

import com.example.model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    private final List<Customer> customers = new ArrayList<>();

    private Long currentId = 1L;

    public List<Customer> findAll() {
        return customers;
    }

    public void save(Customer customer) {
        customer.setId(currentId++);
        customers.add(customer);
    }

    public Customer findById(Long id) {
        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void update(Customer customer) {
        Customer old = findById(customer.getId());

        if (old != null) {
            old.setFullName(customer.getFullName());
            old.setPhone(customer.getPhone());
            old.setEmail(customer.getEmail());
            old.setAddress(customer.getAddress());
            old.setCustomerType(customer.getCustomerType());
            old.setLoyaltyPoints(customer.getLoyaltyPoints());
        }
    }

    public void delete(Long id) {
        customers.removeIf(c -> c.getId().equals(id));
    }

    public boolean existsByEmail(String email) {
        return customers.stream()
                .anyMatch(c ->
                        c.getEmail()
                                .equalsIgnoreCase(email));
    }

    public boolean existsByEmailAndNotId(
            String email,
            Long id
    ) {
        return customers.stream()
                .anyMatch(c ->
                        c.getEmail().equalsIgnoreCase(email)
                                && !c.getId().equals(id));
    }

    public List<Customer> search(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return customers;
        }

        String lower = keyword.toLowerCase();

        return customers.stream()
                .filter(c ->
                        c.getFullName()
                                .toLowerCase()
                                .contains(lower)
                                ||
                                c.getPhone()
                                        .contains(lower)
                )
                .toList();
    }
}