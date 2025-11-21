package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Employees;
import java.util.List;


public interface EmployeesRepository extends JpaRepository<Employees, Integer> {

//	List<Employees> findByFirstNameIgnoreCaseContainingOrLastNameIgnoreCaseContainingOrFullNameIgnoreCaseContainingOrEmailIgnoreCaseContaining(String keyword);

	@Query("SELECT e FROM Employees e WHERE " +
		       "LOWER(e.firstName) ILIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		       "LOWER(e.lastName) ILIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		       "LOWER(e.fullName) ILIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		       "LOWER(e.email) ILIKE LOWER(CONCAT('%', :keyword, '%'))")
		List<Employees> searchEmployees(@Param("keyword") String keyword);

	
}
