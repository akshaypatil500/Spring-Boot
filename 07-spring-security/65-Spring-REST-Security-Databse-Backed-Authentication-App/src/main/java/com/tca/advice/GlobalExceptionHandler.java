package com.tca.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.tca.exception.BookAlreadyExistException;
import com.tca.exception.BookNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	

	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> HandleException(Exception ex){
		
		return new ResponseEntity<String>("Error :"+ex.getMessage(),HttpStatus.BAD_REQUEST);

	}

}
