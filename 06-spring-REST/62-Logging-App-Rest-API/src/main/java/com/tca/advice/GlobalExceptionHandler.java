package com.tca.advice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.tca.exception.EmployeeAlreadyExistException;
import com.tca.exception.EmployeeNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler 
{
	private static final Logger logger =
	        LoggerFactory.getLogger(GlobalExceptionHandler.class);


	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<String> HandleEmployeeNotFoundException(
	        EmployeeNotFoundException ex) {

	    logger.warn("Employee not found: {}", ex.getMessage());

	    return new ResponseEntity<String>(
	            "Error :" + ex.getMessage(), HttpStatus.NOT_FOUND);
	}


	@ExceptionHandler(EmployeeAlreadyExistException.class)
	public ResponseEntity<String> HandleEmployeeAlreadyExistException(
	        EmployeeAlreadyExistException ex) {

	    logger.warn("Employee already exists: {}", ex.getMessage());

	    return new ResponseEntity<String>(
	            "Error :" + ex.getMessage(), HttpStatus.CONFLICT);
	}


	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> HandleException(Exception ex) {

	    logger.error("Unexpected exception occurred: ", ex);

	    return new ResponseEntity<String>(
	            "Error :" + ex.getMessage(), HttpStatus.BAD_REQUEST);
	}
	
}
