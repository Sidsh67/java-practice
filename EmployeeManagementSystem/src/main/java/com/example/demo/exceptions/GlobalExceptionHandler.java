package com.example.demo.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

//@ControllerAdvice
public class GlobalExceptionHandler {


	@SuppressWarnings({"rawtypes", "unchecked"})
	@ExceptionHandler(IdInvalidException.class)
	public ResponseEntity<?> idInvalidExceptionHandler(IdInvalidException ex, WebRequest request){
		
		ExceptionStatus status=new ExceptionStatus(
				LocalDateTime.now(), HttpStatus.NOT_FOUND.value(),
				HttpStatus.NOT_FOUND.getReasonPhrase(), 
				ex.getMessage(),
				request.getDescription(false));
		
		return new ResponseEntity(status,HttpStatus.NOT_FOUND);
		
	}
}
