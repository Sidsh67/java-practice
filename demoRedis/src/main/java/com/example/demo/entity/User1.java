package com.example.demo.entity;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class User1 implements Serializable {
	@JsonProperty(access = Access.READ_ONLY)
	private String id;
	
	private String name;
	
	private String email;
	
	private String number;

}
