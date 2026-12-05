package com.flmfoods.service;

import java.util.List;

import com.flmfoods.dto.AddItemRequestDto;
import com.flmfoods.dto.ItemResponseDto;
import com.flmfoods.dto.UpdateItemRequestDTO;
import com.flmfoods.dto.UpdateRatingDTO;

public interface ItemService {
	
	public ItemResponseDto addItem(AddItemRequestDto addItemRequestDto);
	
	public List<ItemResponseDto> getAllItems();
	
	public ItemResponseDto getItemById(int id);
	
	public List<ItemResponseDto> getItemsByDiscount(Double discount);
	
	public String deleteItem(int id);	
	
	public ItemResponseDto updateItem(int id, UpdateItemRequestDTO updateItemRequestDTO);	
	
	public ItemResponseDto updateRating(UpdateRatingDTO upadteRatingDTO);

}
