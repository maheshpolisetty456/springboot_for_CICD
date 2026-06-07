package com.example.demo.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class EmployeeExceptionHandle {

	@ExceptionHandler(RuntimeException.class)
	public String handleException(RuntimeException message) {
		return message.getMessage();
	}
}
