package com.flmfoods.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flmfoods.dto.OrderResponseDTO;
import com.flmfoods.dto.PlaceOrderRequestDTO;
import com.flmfoods.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {
	
	
	@Autowired
	OrderService orderService;
	
	@PostMapping()
	public OrderResponseDTO placeOrder( @RequestBody PlaceOrderRequestDTO placeOrderRequestDTO){
		return orderService.placeOrder(placeOrderRequestDTO);
	}

	
}
