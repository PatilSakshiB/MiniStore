package com.project.MiniStore.Controller;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.MiniStore.Model.Product;
import com.project.MiniStore.Service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products/")
public class ProductController {

	private final ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService = productService;
	}
	
	//Add new Product
	@PostMapping("/addProduct")
	public ResponseEntity<Product> addProduct(@Valid @RequestBody Product product){
		Product savedProduct = productService.addProduct(product);
		return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
	}
	
	//Get product by id
	@GetMapping("/{id}")
	public ResponseEntity<?> getProductById(@PathVariable Long id){
		 Optional<Product> optionalProduct = productService.getProductById(id);
		    if (optionalProduct.isPresent()) {
		        return ResponseEntity.ok(optionalProduct.get());
		    } else {
		        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found with id: " + id);
		    }
	}
}
