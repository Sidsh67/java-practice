package com.example.demo.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Product;
import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long> {
	
	List<Product> findByProductName(String productName);

}
