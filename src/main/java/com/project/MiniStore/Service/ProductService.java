package com.project.MiniStore.Service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.MiniStore.Model.Product;

@Service
public interface ProductService {
	
	Product addProduct(Product product);
	
	Optional<Product> getProductById(Long id);

}
