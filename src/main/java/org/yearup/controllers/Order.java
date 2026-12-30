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

    //getters and setters
    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public BigDecimal getShippingAmount() {
        return shippingAmount;
    }

    public void setShippingAmount(BigDecimal shippingAmount) {
        this.shippingAmount = shippingAmount;
    }
}