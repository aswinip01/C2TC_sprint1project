package com.tnsif.orderservice.service;
import com.tnsif.orderservice.entity.Order;
import com.tnsif.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class OrderService {
	
	    private final OrderRepository orderRepository;

	    public OrderService(OrderRepository orderRepository) {
	        this.orderRepository = orderRepository;
	    }

	    public Order createOrder(Order order) {
	        // Calculate totalAmount automatically
	         order.setOrderDate(java.time.LocalDateTime.now());
	        return orderRepository.save(order);
	    }

	    public List<Order> getAllOrders() {
	        return orderRepository.findAll();
	    }

	    public Optional<Order> getOrderById(int id) {
	        return orderRepository.findById(id);
	    }

	    public void deleteOrder(int id) {
	        orderRepository.deleteById(id);
	    }
	}

