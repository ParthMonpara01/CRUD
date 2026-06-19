package org.example.springwithangularcrud.service;

import org.example.springwithangularcrud.entity.MenuItem;
import org.example.springwithangularcrud.entity.MenuItemCategory;
import org.example.springwithangularcrud.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemService {

	@Autowired
	private MenuItemRepository menuItemRepository;

	public List<MenuItem> getAllMenuItems() {
		return menuItemRepository.findAll();
	}

	//Update menu-item
	public MenuItem updateMenuItem(
			Integer id,
			MenuItem menuItem) {

		MenuItem existingItem =
				menuItemRepository.findById(id).orElse(null);

		if (existingItem != null) {
			existingItem.setName(menuItem.getName());
			existingItem.setSlogan(menuItem.getSlogan());
			existingItem.setPrice(menuItem.getPrice());
			existingItem.setCategory(menuItem.getCategory());

			return menuItemRepository.save(existingItem);
		}

		return null;
	}

	//Delete menu-item
	public String deleteMenuItem(Integer id) {
		if(menuItemRepository.existsById(id)) {
			menuItemRepository.deleteById(id);
			return "Menu Item Deleted Successfully";
		}
		return "Menu Item Not Found";
	}

	//Search by name in menu-item
	public List<MenuItem> searchByName(String name) {
		return menuItemRepository.findByNameContainingIgnoreCase(name);
	}

	//Create menu-item method
	public MenuItem createMenuItem(MenuItem menuItem) {
		return menuItemRepository.save(menuItem);
	}

	//Pagination Method
	public Page<MenuItem> getAllMenuItems(
			int page,
			int size,
			String sortBy,
			String direction) {

		Sort sort = direction.equalsIgnoreCase("asc")
				? Sort.by(sortBy).ascending()
				: Sort.by(sortBy).descending();

		Pageable pageable =
				PageRequest.of(page, size, sort);

		return menuItemRepository.findAll(pageable);
	}

	public MenuItem getMenuItemById(Integer id) {

		return menuItemRepository
				.findById(id)
				.orElseThrow(() ->
						new RuntimeException(
								"Menu Item Not Found"));
	}
}