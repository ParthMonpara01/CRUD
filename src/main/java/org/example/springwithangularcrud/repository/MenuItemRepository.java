package org.example.springwithangularcrud.repository;

import org.example.springwithangularcrud.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemRepository
		extends JpaRepository<MenuItem, Integer> {
	boolean existsByCategoryId(Integer categoryId);
	List<MenuItem> findByNameContainingIgnoreCase(String name);
}