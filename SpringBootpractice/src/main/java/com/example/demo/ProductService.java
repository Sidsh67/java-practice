package com.example.demo;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repo.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repo;
	
//	public Product saveProduct(Product products) {
//
//		String serialNumber=UUID.randomUUID().toString();
//		products.setSerialNumber(UUID.randomUUID().toString());
//		return repo.save(products);
//	}
//
//
//	public List<Product> findProductByName(String productName) {
//	return repo.findByProductName(productName);
//	}
//
//	public List<Product> findAll(){
//		return repo.findAll();
//	}
	
}
