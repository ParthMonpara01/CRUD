package org.example.springwithangularcrud.service;

import org.example.springwithangularcrud.entity.MenuItem;
import org.example.springwithangularcrud.exception.CategoryInUseException;
import org.example.springwithangularcrud.exception.DuplicateCategoryException;
import org.example.springwithangularcrud.entity.MenuItemCategory;
import org.example.springwithangularcrud.repository.MenuItemCategoryRepository;
import org.example.springwithangularcrud.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemCategoryService {

	@Autowired
	private MenuItemCategoryRepository categoryRepository;

	@Autowired
	private MenuItemRepository menuItemRepository;

	public List<MenuItemCategory> getAllCategories() {
		return categoryRepository.findAll();
	}

	public List<MenuItemCategory> searchByName(String name) {
		return categoryRepository.findByName(name);
	}

	public MenuItemCategory createCategory(MenuItemCategory category) {
		if(categoryRepository.existsByName(category.getName())) {

			throw new DuplicateCategoryException(
					"Category already exists");

		}

		return categoryRepository.save(category);

	}

	public MenuItemCategory updateCategory(
			Integer id,
			MenuItemCategory category) {
		category.setId(id);
		return categoryRepository.save(category);
	}

	public void deleteCategory(Integer id) {

		boolean isUsed =
				menuItemRepository.existsByCategoryId(id);

		if (isUsed) {
			throw new CategoryInUseException(
					"You cannot delete this category because it is in use."
			);
		}

		categoryRepository.deleteById(id);
	}


	public Page<MenuItemCategory> getAllCategories(
			int page,
			int size,
			String sortBy,
			String direction) {

		Sort sort = direction.equalsIgnoreCase("asc")
				? Sort.by(sortBy).ascending()
				: Sort.by(sortBy).descending();

		Pageable pageable =
				PageRequest.of(page, size, sort);

		return categoryRepository.findAll(pageable);
	}

	public MenuItem getMenuItemById(Integer id) {

		return menuItemRepository
				.findById(id)
				.orElseThrow(() ->
						new RuntimeException(
								"Menu Item Not Found"));
	}

	public MenuItemCategoryService(
			MenuItemCategoryRepository categoryRepository,
			MenuItemRepository menuItemRepository) {

		this.categoryRepository = categoryRepository;
		this.menuItemRepository = menuItemRepository;
	}

	public MenuItemCategory getCategoryById(Integer id) {

		return categoryRepository
				.findById(id)
				.orElseThrow(() ->
						new RuntimeException(
								"Category not found"
						));
	}

}