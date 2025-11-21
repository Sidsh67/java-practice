package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Product;
import com.example.demo.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	private ProductService service;
	
//	@PostMapping
//	public ResponseEntity<Product> saveProduct(@RequestBody Product product){
//		return new ResponseEntity<Product>(HttpStatus.CREATED).ok(service.saveProduct(product));
//	}

	@GetMapping("/hello")
	public String hello(){
		return "Hello";
	}

	@PreAuthorize("hasRole('USER')")
	@GetMapping("/user")
	public String userEndPoint(){
		return "Hello user";
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/admin")
	public String adminEndpoint(){
		return "Hello Admin";
	}

}
