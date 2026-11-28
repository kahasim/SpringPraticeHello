package com.example.springpraticehello.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import com.example.springpraticehello.model.Order;
import com.example.springpraticehello.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public List<Order> getOrders() {
        return orderRepository.findAllByOrderByIdAsc();
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable long id) {
        return findOrder(id);
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@Valid @RequestBody OrderRequest request) {
        Order order = orderRepository.save(new Order(request.productName(), request.quantity()));

        var location = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(order.getId())
                .toUri();
        return ResponseEntity.created(location).body(order);
    }

    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable long id, @Valid @RequestBody OrderRequest request) {
        Order order = findOrder(id);
        order.setProductName(request.productName());
        order.setQuantity(request.quantity());
        return orderRepository.save(order);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable long id) {
        orderRepository.delete(findOrder(id));
        return ResponseEntity.noContent().build();
    }

    private Order findOrder(long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> orderNotFound(id));
    }

    private ResponseStatusException orderNotFound(long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found: " + id);
    }

    public record OrderRequest(@NotBlank String productName, @Positive int quantity) {
    }
}
