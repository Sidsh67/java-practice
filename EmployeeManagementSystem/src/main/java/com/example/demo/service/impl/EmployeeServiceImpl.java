package com.example.demo.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employees;
import com.example.demo.exceptions.IdInvalidException;
import com.example.demo.model.EmployeesDto;
import com.example.demo.model.EmployeesUpdatedDto;
import com.example.demo.repo.EmployeesRepository;

@Service
public class EmployeeServiceImpl {

	@Autowired
	private EmployeesRepository employeeRepo;

	public EmployeesDto saveEmployees(Employees emp) {
		emp.setFullName(emp.getFirstName()+" "+emp.getLastName());
		Employees empData=employeeRepo.save(emp);
		
		EmployeesDto empDto=new EmployeesDto();
		BeanUtils.copyProperties(empData, empDto);
		return empDto;
	}
	
	public Employees getByEmployeesId(Integer id) {
		Employees emp=employeeRepo.findById(id).get();
		return emp;
	}
	
	public List<Employees> getAllEmployees(){
		return employeeRepo.findAll();
	}
	
	public Boolean removeEmployeeById(Integer id) {
		Employees emp=employeeRepo.findById(id).orElseThrow();
		if(emp != null) {
		 employeeRepo.deleteById(id);
		 return true;
		 }else {
			 throw new IdInvalidException(HttpStatus.NO_CONTENT + "id not found, Please ! enter correct id.");
		}
	}
	
	public EmployeesDto updateEmployee(EmployeesUpdatedDto empUptdateDto, Integer id) {
	    Employees emp = employeeRepo.findById(id)
	        .orElseThrow(() -> new IdInvalidException("Id doesn't exist"));

	    if (empUptdateDto.getFirstName() != null) {
	        emp.setFirstName(empUptdateDto.getFirstName());
	    }
	    if (empUptdateDto.getLastName() != null) {
	        emp.setLastName(empUptdateDto.getLastName());
	    }
	    if (empUptdateDto.getDob() != null) {
	        emp.setDob(empUptdateDto.getDob());
	    }
	    if (empUptdateDto.getMaritalStatus() != null) {
	        emp.setMaritalStatus(empUptdateDto.getMaritalStatus());
	    }
	    if (empUptdateDto.getNationality() != null) {
	        emp.setNationality(empUptdateDto.getNationality());
	    }
	    if(empUptdateDto.getContactNumber() != null) {
	    	emp.setContactNumber(empUptdateDto.getContactNumber());
	    }
	    if(empUptdateDto.getStatus() != null) {
	    	emp.setStatus(empUptdateDto.getStatus());
	    }
	    if(empUptdateDto.getEmail() != null) {
	    	emp.setEmail(empUptdateDto.getEmail());
	    }

	    
	    emp.setFullName(emp.getFirstName()+" "+emp.getLastName());
	    Employees newEmployee = employeeRepo.save(emp);

	    EmployeesDto dto = new EmployeesDto();
	    BeanUtils.copyProperties(newEmployee, dto);

	    return dto;
	}
	
	public List<Employees> findByNameOrEmail(String Keyword) {
		
		List<Employees> searchEmployees = employeeRepo.searchEmployees(Keyword);
		
		return searchEmployees;
		
	}


}
