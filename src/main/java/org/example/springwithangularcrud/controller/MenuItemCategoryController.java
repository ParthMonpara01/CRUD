package org.example.springwithangularcrud.controller;

import org.example.springwithangularcrud.entity.MenuItemCategory;
import org.example.springwithangularcrud.service.MenuItemCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@CrossOrigin(origins = "http://localhost:4200")
public class MenuItemCategoryController {
	@Autowired
	private MenuItemCategoryService categoryService;

	@Autowired
	private MenuItemCategoryService service;

	//Search menu-item-category by Name
	@GetMapping("/search")
	public List<MenuItemCategory> searchByName(
			@RequestParam String name) {

		return service.searchByName(name);
	}

	//Create menu-item-category
	@PostMapping
	public MenuItemCategory createCategory(
			@RequestBody MenuItemCategory category) {
		return service.createCategory(category);
	}

	//Update menu-item-category by id
	@PutMapping("/{id}")
	public MenuItemCategory updateCategory(
			@PathVariable Integer id,
			@RequestBody MenuItemCategory category) {

		return service.updateCategory(id, category);

	}

	//Delete menu-item-category by ID
	@DeleteMapping("/{id}")
	public void deleteCategory(
			@PathVariable Integer id) {

		categoryService.deleteCategory(id);
	}

	@GetMapping
	public Page<MenuItemCategory> getAllCategories(

			@RequestParam(defaultValue = "0")
			int page,

			@RequestParam(defaultValue = "20")
			int size,

			@RequestParam(defaultValue = "name")
			String sortBy,

			@RequestParam(defaultValue = "asc")
			String direction) {

		return categoryService.getAllCategories(page, size, sortBy, direction);
	}

	@GetMapping("/{id}")
	public MenuItemCategory getCategoryById(
			@PathVariable Integer id) {

		return categoryService
				.getCategoryById(id);
	}

}