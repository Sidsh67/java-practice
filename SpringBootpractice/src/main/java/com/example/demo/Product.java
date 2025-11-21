package com.example.demo;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter@AllArgsConstructor@NoArgsConstructor
@ToString
@Builder
@Data
@Entity
public class Product {

	@Id
	@JsonProperty(access = Access.READ_ONLY)
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	private String productName;
	
	@JsonProperty(access = Access.READ_ONLY)
	@Column(unique = true)
	private String serialNumber;
//	@PrePersist
//    public void assignSerialNumber() {
//        if (serialNumber == null) {
//            serialNumber = java.util.UUID.randomUUID().toString();
//        }
//    }
	
}
