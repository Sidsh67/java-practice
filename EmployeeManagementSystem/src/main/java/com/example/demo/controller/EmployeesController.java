package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employees;
import com.example.demo.model.EmployeesDto;
import com.example.demo.model.EmployeesUpdatedDto;
import com.example.demo.service.impl.EmployeeServiceImpl;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/emp")
public class EmployeesController {

	@Autowired
	private EmployeeServiceImpl empService;

	@PostMapping("/save")
	public ResponseEntity<?> saveEmployees(@RequestBody Employees emp) {
		try {
		Object ob= empService.saveEmployees(emp);
		return ResponseEntity.status(HttpStatus.CREATED).body(ob);
	}catch(Exception e) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getEmployeeById(@PathVariable Integer id){
		return ResponseEntity.status(HttpStatus.OK).body(empService.getByEmployeesId(id));
	}
	
	@GetMapping()
	public ResponseEntity<?> getAllEmployees(){
		return ResponseEntity.status(HttpStatus.OK).body(empService.getAllEmployees());
	}
	
	@DeleteMapping("/remove/{id}")
	public ResponseEntity<Object> removeEmployeeById(@PathVariable Integer id){
		
		return ResponseEntity.status(HttpStatus.OK.value()).body(empService.removeEmployeeById(id));
	}
	
	@PutMapping("/update-employees/{id}")
	public ResponseEntity<?> updatedEmployees(@RequestBody EmployeesUpdatedDto dto, @PathVariable Integer id){
		
		return ResponseEntity.status(HttpStatus.OK).body(empService.updateEmployee(dto, id));
	}
	
	@GetMapping("/searchByNameOrEmail/{value}")
	public ResponseEntity<?> searchEmployee(@PathVariable String value){
		return ResponseEntity.status(HttpStatus.OK).body(empService.findByNameOrEmail(value));
	}
	

}
