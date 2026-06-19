package org.example.springwithangularcrud.controller;

import jakarta.validation.Valid;
import org.example.springwithangularcrud.entity.MenuItem;
import org.example.springwithangularcrud.service.MenuItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/menu-items")
public class MenuItemController {

	@Autowired
	private MenuItemService menuItemService;

	//Update menu-items
	@PutMapping("/{id}")
	public MenuItem updateMenuItem(
			@PathVariable Integer id,
			@Valid @RequestBody MenuItem menuItem) {
		System.out.println("Updating Menu Item...");
		return menuItemService.updateMenuItem(id, menuItem);
	}

	//Delete menu-items by ID
	@DeleteMapping("/{id}")
	public String deleteMenuItem(
			@PathVariable Integer id) {

		return menuItemService.deleteMenuItem(id);
	}

	//Get menu-item by Name
	@GetMapping("/search")
	public List<MenuItem> searchByName(
			@RequestParam String name) {
		return menuItemService.searchByName(name);
	}

	//Create menu-items
	@PostMapping
	public MenuItem createMenuItem(
			@Valid @RequestBody MenuItem menuItem) {
		return menuItemService.createMenuItem(menuItem);
	}

	//Pagination Method
	@GetMapping("/pagination")
	public Page<MenuItem> getAllMenuItems(

			@RequestParam(defaultValue = "0") int page,

			@RequestParam(defaultValue = "10") int size,

			@RequestParam(defaultValue = "name") String sortBy,

			@RequestParam(defaultValue = "asc") String direction) {

		return menuItemService.getAllMenuItems(page, size, sortBy, direction);
	}

	@GetMapping("/{id}")
	public MenuItem getMenuItemById(
			@PathVariable Integer id) {

		return menuItemService.getMenuItemById(id);
	}

}