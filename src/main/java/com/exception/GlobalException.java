package com.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
	@ExceptionHandler(AgeNotFoundException.class)
	public ResponseEntity<Object>ageException(AgeNotFoundException e) {
		return new ResponseEntity<Object>( e.getMessage(),HttpStatus.NOT_FOUND);
	}

}
