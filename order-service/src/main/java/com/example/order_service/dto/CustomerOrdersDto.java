package com.example.order_service.dto;

import com.example.order_service.model.Order;
import java.util.List;

public record CustomerOrdersDto(CustomerDto customer, List<Order> orders) {}
