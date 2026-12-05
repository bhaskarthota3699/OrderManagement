package com.flmfoods.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddItemRequestDto {


	
	private String itemName;
	
	private double price;
	
	private int stockQuantity;
	
	private double discount;
	
}
