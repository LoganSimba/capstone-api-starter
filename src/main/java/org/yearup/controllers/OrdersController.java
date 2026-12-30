package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Order;
import org.yearup.models.User;
import org.yearup.service.OrderService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/orders")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class OrdersController
{
    private final OrderService orderService;
    private final UserService userService;

    @Autowired//autowire for dependency injection
    public OrdersController(OrderService orderService, UserService userService)
    {
        this.orderService = orderService;
        this.userService = userService;
    }

    @PostMapping//method to create a checkour
    public ResponseEntity<Order> checkout(Principal principal)
    {   //get username by calling the getByUserna, and create that users order
        User user = userService.getByUserName(principal.getName());
        Order order = orderService.checkout(user.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(order);//return status
    }
}