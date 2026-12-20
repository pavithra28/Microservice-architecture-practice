package com.makemistakes.orderapplication.repository;

import com.makemistakes.orderapplication.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
}
