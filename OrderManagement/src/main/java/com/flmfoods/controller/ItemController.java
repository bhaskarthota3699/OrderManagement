package com.flmfoods.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.flmfoods.dto.AddItemRequestDto;
import com.flmfoods.dto.ItemResponseDto;
import com.flmfoods.dto.UpdateItemRequestDTO;
import com.flmfoods.dto.UpdateRatingDTO;
import com.flmfoods.service.ItemService;

@RestController
@RequestMapping("/items")
public class ItemController {
	
	@Autowired
	ItemService itemService;
	
	private static final Logger log= LoggerFactory.getLogger(ItemController.class); //We have to pass the class name her.
	
	@PostMapping("/add")
	public ResponseEntity addItem( @RequestBody AddItemRequestDto addItemRequestDto) {
		log.trace("Request received for add item in item controller");
		
		log.debug("Received ItemRequestDTO, {}", addItemRequestDto); //Generally we are We can write the debug log as well write while writing the debug logger we can use place holder to concatinate the request along with the object.
		
		log.trace("Calling service from Item controller");
		
		ItemResponseDto item = itemService.addItem(addItemRequestDto);
		
		log.trace("Sending Response for add item from Item controller");
		
		log.trace("sending response from add item from item controller");
		log.info("Returning item response dto -  {}, from item controller", item);	
		return new ResponseEntity<>(item,HttpStatus.CREATED);
	}
	
	@GetMapping("/addAll")
	public List<ItemResponseDto> getAllitems(){
		return itemService.getAllItems();
		
	}
	
	@GetMapping("/{id}") //For path variable we have to define the end point we have to pass the variable
	public ItemResponseDto getItem(@PathVariable int id) {
		return itemService.getItemById(id);
	}
	
	@GetMapping("/byDiscount") // we can make requestparams as optional for that remove variable and give required = false.
	public List<ItemResponseDto> getItemByDiscountGreaterThan(@RequestParam(required=false) Double discount){
		return itemService.getItemsByDiscount(discount);
		
	}
	@DeleteMapping("/delete/{id}")
	public String deleteItem(@PathVariable int id) {
		return itemService.deleteItem(id);
	}
	
	@PutMapping("/update/{id}")
	public ItemResponseDto updateItem(@PathVariable int id, @RequestBody UpdateItemRequestDTO updateItemRequestDTO) {
		return itemService.updateItem(id, updateItemRequestDTO);
	}
	@PutMapping("/rating")
	public ItemResponseDto updateRating(@RequestBody UpdateRatingDTO updadteRatingDTO) {
		return itemService.updateRating(updadteRatingDTO);
	}

}
