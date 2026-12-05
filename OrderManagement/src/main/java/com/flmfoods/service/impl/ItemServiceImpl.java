package com.flmfoods.service.impl;

import java.beans.Beans;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flmfoods.customexceptions.ItemNotFoundException;
import com.flmfoods.controller.ItemController;
import com.flmfoods.customexceptions.InvalidRatingException;
import com.flmfoods.dao.ItemRepository;
import com.flmfoods.dto.AddItemRequestDto;
import com.flmfoods.dto.ItemResponseDto;
import com.flmfoods.dto.UpdateItemRequestDTO;
import com.flmfoods.dto.UpdateRatingDTO;
import com.flmfoods.model.Item;
import com.flmfoods.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService{

	@Autowired
	ItemRepository itemRepository; 
	
	
	private static final Logger log= LoggerFactory.getLogger(ItemServiceImpl.class); //We have to pass the class name here.

	@Override
	public ItemResponseDto addItem(AddItemRequestDto addItemRequestDto) {
		
		log.trace("Entered add item method in ItemService");
		Item  item = new Item();
		
		log.trace("Started Copying	");

		
		item.setItemName(addItemRequestDto.getItemName());
		item.setPrice(addItemRequestDto.getPrice());
		item.setStockQuantity(addItemRequestDto.getStockQuantity());
		item.setDiscount(addItemRequestDto.getDiscount());
		item.setRating(0);
		
		log.debug("Built item object from item request dto, Item - {}", item);
		log.debug("Saving item into itemrepository");

		Item item2 = itemRepository.save(item);
		
		log.info("Saved Item {}", item2);
		log.trace("Started converting item object into item response dto");
		ItemResponseDto response = new ItemResponseDto();
		BeanUtils.copyProperties(item2, response); 
		 
		log.info("returning final saved item response dto {}", response);
		// For all above operations which is created object set the property and calling the property alternative approach if the field names are same
		log.trace("returning back from add item method in item service");
		return response;
		
	}

	@Override
	public List<ItemResponseDto> getAllItems() {
		List<Item> allItems = itemRepository.findAll();
		
		List<ItemResponseDto> list = allItems
									.stream()
									.map(item ->{
										ItemResponseDto dto = new ItemResponseDto();
										BeanUtils.copyProperties(item, dto);
										return dto;
										})
										.toList();
		
		
		return list;
	}

	@Override
	public ItemResponseDto getItemById(int id) {
		
		Item item = itemRepository.findById(id)
		.orElseThrow(()-> new ItemNotFoundException("Item not found with the ID: " + id) ); // If we are not returning .get method it will returnal optional data.
		 ItemResponseDto dto = new ItemResponseDto();
		 BeanUtils.copyProperties(item, dto);
		return dto;
	}

	@Override
	public List<ItemResponseDto> getItemsByDiscount(Double discount) {
		
		List<Item> itemList = itemRepository.findAll();
		
		if(discount ==null) {
			return  itemList
							.stream()
							.map(item ->{
								ItemResponseDto dto = new ItemResponseDto();
								BeanUtils.copyProperties(item, dto);
								return dto;
								})
								.toList();

		}
		List<ItemResponseDto> dtoList = itemList
										.stream()
										.filter(item -> item.getDiscount()>discount)
										.map(item ->{
										ItemResponseDto dto = new ItemResponseDto();
										BeanUtils.copyProperties(item, dto);
										return dto;
										})
										.toList();
		return dtoList;
	}

	@Override
	public String deleteItem(int id) {
		
		itemRepository.deleteById(id);
		return "Deleted Item with Id: " +id;
	}

	@Override
	public ItemResponseDto updateItem(int id, UpdateItemRequestDTO updateItemRequestDTO) {

		Item item = itemRepository.findById(id).get();
		
		BeanUtils.copyProperties(updateItemRequestDTO, item);
		
		Item savedItem = itemRepository.save(item);
		
		ItemResponseDto itemDto = new ItemResponseDto();
		BeanUtils.copyProperties(savedItem, itemDto);
		return itemDto;
	}

	@Override
	public ItemResponseDto updateRating(UpdateRatingDTO upadteRatingDTO) {
		// New lines started.
		double rating = upadteRatingDTO.getRating();
		
		if(rating<0 || rating>5) {
			throw new InvalidRatingException("Invalid Rating");
		}
		
		//Ended

		int itemId = upadteRatingDTO.getItemId();
		
		int updateRows = itemRepository.updateRating(itemId, rating);
		
		if(updateRows ==0) {
			throw new InvalidRatingException("Item not found with id: " + itemId);
		}
		
		Item item = itemRepository.findById(itemId).get();
		ItemResponseDto itemDto = new ItemResponseDto();
		BeanUtils.copyProperties(item, itemDto);
		return itemDto;
		
	} 

}
