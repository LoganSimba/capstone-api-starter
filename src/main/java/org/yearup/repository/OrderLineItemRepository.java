package org.yearup.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yearup.controllers.OrderLineItem;

public interface OrderLineItemRepository extends JpaRepository<OrderLineItem, Integer> { }