package com.example.demo;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User1;
import com.example.demo.serviceImpl.UserServiceImpl;



@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserServiceImpl userService;
	
	@PostMapping("/save")
	public User1 saveData(@RequestBody User1 user){
		return userService.save(user);
		
	}
	
	@GetMapping
	public Map<Object, Object> getAll(){
		return userService.getUser();
	}
	
}
