package com.application.xmldataextractor.repository;

import com.application.xmldataextractor.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
