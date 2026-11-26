package com.example.order_service.service;

import com.example.order_service.dto.CustomerDto;
import com.example.order_service.dto.CustomerOrdersDto;
import com.example.order_service.model.Order;
import com.example.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repository;
    private final RestClient customerRestClient;

    public OrderService(OrderRepository repository, RestClient customerRestClient) {
        this.repository = repository;
        this.customerRestClient = customerRestClient;
    }

    public Order create(Order order) { return repository.save(order); }

    public List<Order> findByCustomerId(String customerId) {
        return repository.findByCustomerId(customerId);
    }

    public CustomerOrdersDto getCustomerWithOrders(String customerId) {
        try {
            CustomerDto customer = customerRestClient.get()
                    .uri("/api/customers/{id}", customerId)
                    .retrieve()
                    .body(CustomerDto.class);
            return new CustomerOrdersDto(customer, repository.findByCustomerId(customerId));
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }
}
