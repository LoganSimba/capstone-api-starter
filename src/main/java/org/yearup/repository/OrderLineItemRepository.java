package org.yearup.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yearup.models.OrderLineItem;
//OrderLine repositoryt that extends Jpa Repository
public interface OrderLineItemRepository extends JpaRepository<OrderLineItem, Integer> { }