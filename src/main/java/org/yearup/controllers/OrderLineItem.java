package org.yearup.controllers;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity//maps the table in the database
@Table(name = "order_line_items")
public class OrderLineItem {
    @Id//primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_line_item_id")
    private int orderLineItemId;

    @Column(name = "order_id")
    private int orderId;

    @Column(name = "product_id")
    private int productId;

    @Column(name = "sales_price")//column storing the product sales price
    private BigDecimal salesPrice;

    private int quantity;//number of quantity
    private BigDecimal discount;
}