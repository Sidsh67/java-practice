package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import io.swagger.v3.oas.annotations.Hidden;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeesDto {

	@Hidden
	@JsonProperty(access = Access.READ_ONLY)
	private int id;

	private String firstName;

	private String lastName;

	@Hidden
	@JsonProperty(access = Access.READ_ONLY)
	private String fullName;

	private String dob;

	private String gender;

	private String maritalStatus;

	private String nationality;

	private String email;

	private String contactNumber;

	private String status;
}
