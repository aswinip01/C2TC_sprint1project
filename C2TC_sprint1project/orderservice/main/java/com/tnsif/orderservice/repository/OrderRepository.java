package com.tnsif.orderservice.repository;
import com.tnsif.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
	public interface OrderRepository extends JpaRepository<Order, Integer> {
		
	}

