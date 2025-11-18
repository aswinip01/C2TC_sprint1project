package com.tnsif.orderservice.controller;
import com.tnsif.orderservice.entity.Order;
import com.tnsif.orderservice.service.OrderService;
import org.springframework.web.bind.annotation.*;


import java.util.List;
public class OrderController {
	    private final OrderService orderService;

	    public OrderController(OrderService orderService) {
	        this.orderService = orderService;
	    }

	    @PostMapping
	    public Order createOrder(@RequestBody Order order) {
	        return orderService.createOrder(order);
	    }

	    @GetMapping
	    public List<Order> getAllOrders() {
	        return orderService.getAllOrders();
	    }

	    @GetMapping("/{id}")
	    public Order getOrderById(@PathVariable int id) {
	        return orderService.getOrderById(id).orElse(null);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteOrder(@PathVariable int id) {
	        orderService.deleteOrder(id);
	        return "Order deleted successfully!";
	    }
	}

