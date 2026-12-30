package org.yearup.controllers;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity//letting spring know it represents a table in the database
@Table(name = "orders")
public class Order
{
    @Id//primary key for the order table
    @GeneratedValue(strategy = GenerationType.IDENTITY)//automatically generated the id
    @Column(name = "order_id")
    private int orderId;

    @Column(name = "user_id")
    private int userId;
    //shipping address information and date and time of order
    private LocalDateTime date;
    private String address;
    private String city;
    private String state;
    private String zip;

    @Column(name = "shipping_amount")
    private BigDecimal shippingAmount;
}