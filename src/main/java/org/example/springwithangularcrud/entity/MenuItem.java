package org.example.springwithangularcrud.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.sql.Timestamp;

@Entity
@Table(name = "menu_item")
public class MenuItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank(message = "Name is required")
	@Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
	private String name;

	private String slogan;

	@NotNull(message = "Price is required")
	@Min(value = 0, message = "Price cannot be negative")
	@Max(value = 1000, message = "Price cannot exceed 1000")
	private Integer price;

	@Column(name = "created_at", insertable = false, updatable = false)
	private Timestamp createdAt;

	@ManyToOne
	@JoinColumn(name = "category_id")
	private MenuItemCategory category;

	// Getters and Setters
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSlogan() {
		return slogan;
	}

	public void setSlogan(String slogan) {
		this.slogan = slogan;
	}

	public Integer getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

	public MenuItemCategory getCategory() {
		return category;
	}

	public void setCategory(MenuItemCategory category) {
		this.category = category;
	}

}