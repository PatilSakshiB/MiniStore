package com.project.MiniStore.Service.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.MiniStore.Model.Product;
import com.project.MiniStore.Service.ProductService;

@Service
public class ProductServiceImpl implements ProductService{

	private final List<Product> productList = new ArrayList<>();
	private Long idCounter = 1L;
	 
	@Override
	public Product addProduct(Product product) {
		product.setId(idCounter++);
		productList.add(product);
		return product;
	}

	@Override
	public Optional<Product> getProductById(Long id) {
		return productList.stream().filter(product -> product.getId().equals(id)).findFirst();
	}

}
