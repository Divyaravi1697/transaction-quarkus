package com.example.transaction.controller;

import com.example.transaction.entity.Customer;
import com.example.transaction.repository.CustomerRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Exposes customer‑related read‑only operations.
 * Currently provides an endpoint to retrieve a customer's balance.
 */
@Path("/api/customer")
public class CustomerController {

    @Inject
    CustomerRepository customerRepository;

    /**
     * Returns the current balance of the customer with the given {@code id}.
     *
     * @param id the customer identifier
     * @return HTTP 200 with the balance as plain text, or 404 if the customer is not found
     */
    @GET
    @Path("/{id}/balance")
    @Produces(MediaType.TEXT_PLAIN)
    public Response getBalance(@PathParam("id") Long id) {
        Customer customer = customerRepository.findById(id);
        if (customer == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Customer not found")
                    .build();
        }
        return Response.ok(String.valueOf(customer.getBalance()))
                .build();
    }
}
