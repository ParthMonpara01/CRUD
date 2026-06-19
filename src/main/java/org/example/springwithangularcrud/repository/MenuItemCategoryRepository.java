package org.example.springwithangularcrud.repository;

import org.example.springwithangularcrud.entity.MenuItemCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemCategoryRepository
		extends JpaRepository<MenuItemCategory, Integer> {
		List<MenuItemCategory> findByName(String name);
		boolean existsByName(String name);
}