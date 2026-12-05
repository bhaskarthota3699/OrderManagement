package com.flmfoods.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flmfoods.dao.ItemRepository;
import com.flmfoods.dao.OrderRepository;
import com.flmfoods.dto.OrderItemResponseDTO;
import com.flmfoods.dto.OrderItemsRequestDTO;
import com.flmfoods.dto.OrderResponseDTO;
import com.flmfoods.dto.PlaceOrderRequestDTO;
import com.flmfoods.model.Item;
import com.flmfoods.model.Order;
import com.flmfoods.model.OrderItem;
import com.flmfoods.service.OrderService;
@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	ItemRepository itemRepository;
	
	@Autowired
	OrderRepository orderRepository;
	@Override
	public OrderResponseDTO placeOrder(PlaceOrderRequestDTO placeOrderRequestDTO) {
		
		
		List<OrderItemsRequestDTO> orderItemsRequestList = placeOrderRequestDTO.getOrderItemsRequestList();
		
		List<OrderItem> orderItemList = new ArrayList<OrderItem>();
		
		Order order = new Order();
		
		double finalOrderPrice =0;
		
		for(OrderItemsRequestDTO orderItemDTO:orderItemsRequestList) {
			Item item = itemRepository.findById(orderItemDTO.getItemId()).get();
			
			OrderItem orderItem = new OrderItem();
			orderItem.setItem(item);
			orderItem.setQuantity(orderItemDTO.getQuantity());
			double itemprice = item.getPrice()* orderItemDTO.getQuantity();
			finalOrderPrice += itemprice;
			orderItem.setPrice(itemprice);
			orderItem.setOrder(order); // Reverse tagging bidrectional Tagging 
			
			orderItemList.add(orderItem);
			
		}
		
		order.setOrdeItems(orderItemList);
		order.setPrice(finalOrderPrice);
		
		Order savedOrder = orderRepository.save(order);
		
		OrderResponseDTO orderResponseDTO = new OrderResponseDTO();
		
		List<OrderItemResponseDTO> orderItemResponseDTOs = new ArrayList<OrderItemResponseDTO>();
		
		List<OrderItem> orderItems = savedOrder.getOrdeItems();
		
		for(OrderItem orderitems: orderItems) {
			
			OrderItemResponseDTO orderItemResponseDTO = new OrderItemResponseDTO();
			
			orderItemResponseDTO.setItemName(orderitems.getItem().getItemName());
			orderItemResponseDTO.setQunatity(orderitems.getQuantity());
			orderItemResponseDTO.setPrice(orderitems.getItem().getPrice());
			orderItemResponseDTO.setSubTotal(orderitems.getPrice());
			
			orderItemResponseDTOs.add(orderItemResponseDTO);
			
		}
		orderResponseDTO.setOrderId(order.getOrderId());
		orderResponseDTO.setOrderItemsResponseDTO(orderItemResponseDTOs);
		orderResponseDTO.setTotalPrice(order.getPrice());

		return orderResponseDTO;
	}

}
