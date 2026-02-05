package com.project.MiniStore.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class Product {

	private Long id;
	
	@NotBlank(message = "Product name is requried")
	private String name;
	
	@NotBlank(message = "Product description is requried")
	private String description;
	
	@NotNull(message = "Product price is requried")
	@Positive(message = "Price must be greater than zero")
	private double price;

	public Product(Long id, @NotBlank(message = "Product name is requried") String name,
			@NotBlank(message = "Product description is requried") String description,
			@NotNull(message = "Product price is requried") @Positive(message = "Price must be greater than zero") double price) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
	}

	public Product() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", description=" + description + ", price=" + price + "]";
	}
	
	
}
