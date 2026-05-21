package com.example.order.controller;

import com.example.order.client.ProductClient;
import com.example.order.model.Order;
import com.example.order.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final ProductClient productClient;
    private final Map<Long, Order> orderMap = new HashMap<>();
    private Long nextOrderId = 1L;

    public OrderController(ProductClient productClient) {
        this.productClient = productClient;
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        Product product = productClient.getProduct(order.getProductId());
        order.setId(nextOrderId++);
        order.setProduct(product);
        order.setTotalPrice(product.getPrice() * order.getQuantity());
        orderMap.put(order.getId(), order);
        return order;
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        Order o = orderMap.get(id);
        if (o == null) throw new RuntimeException("Order not found: " + id);
        return o;
    }

    @GetMapping
    public List<Order> getAllOrders() { return new ArrayList<>(orderMap.values()); }
}
