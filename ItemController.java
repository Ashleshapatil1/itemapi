package com.example.itemapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.itemapi.model.Item;
import com.example.itemapi.service.ItemService;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/items")
public class ItemController {
	@Autowired
	private ItemService itemService;

	@PostMapping
	public ResponseEntity<Item> addItem(@Valid @RequestBody Item item){
		return ResponseEntity.ok(itemService.addItem(item));
	}
	@GetMapping("/{id}")
	public ResponseEntity<Item> getItem(@PathVariable int id){
		Item item=itemService.getItemById(id);
		if(item==null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(item);
	}
	

}
