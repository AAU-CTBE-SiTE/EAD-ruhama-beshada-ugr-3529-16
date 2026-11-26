package com.example.order_service.controller;

import com.example.order_service.dto.CustomerOrdersDto;
import com.example.order_service.model.Order;
import com.example.order_service.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order create(@RequestBody Order order) { return service.create(order); }

    @GetMapping("/customer/{customerId}")
    public List<Order> byCustomer(@PathVariable String customerId) {
        return service.findByCustomerId(customerId);
    }

    @GetMapping("/customer/{customerId}/details")
    public ResponseEntity<CustomerOrdersDto> details(@PathVariable String customerId) {
        CustomerOrdersDto result = service.getCustomerWithOrders(customerId);
        return result == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }
}
