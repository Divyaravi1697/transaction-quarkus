package com.example.transaction;

import com.example.transaction.entity.Customer;
import com.example.transaction.entity.Product;
import com.example.transaction.repository.CustomerRepository;
import com.example.transaction.repository.ProductRepository;

import io.quarkus.runtime.StartupEvent;
import io.quarkus.runtime.configuration.ProfileManager;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class DatabaseInitializer {

    @Inject
    CustomerRepository customerRepository;

    @Inject
    ProductRepository productRepository;

    @Transactional
    public void init(@Observes StartupEvent ev) {
        if ("test".equals(ProfileManager.getActiveProfile())) {
            return;
        }

        // Create an initial customer with a default balance
        Customer customer = new Customer();
        customer.setName("Vivek Singh");
        customer.setBalance(100.0);
        customerRepository.persist(customer);

        List<Product> products = new ArrayList<>();
        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setPrice(80.00);
        Product p2 = new Product();
        p2.setName("Phone");
        p2.setPrice(50.00);
        products.add(p1);
        products.add(p2);
        
        productRepository.persist(products);
    }
}
