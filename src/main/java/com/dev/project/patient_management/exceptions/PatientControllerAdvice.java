package com.dev.project.patient_management.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice()
public class PatientControllerAdvice extends ResponseEntityExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(PatientControllerAdvice.class);

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(PatientNotFoundException.class)
	public ErrorResponse handlePatientNotFoundException(PatientNotFoundException ex, WebRequest req) {
		log.warn(ex.getMessage());
		return ErrorResponse.create(ex, HttpStatus.BAD_REQUEST, ex.getMessage());
	}

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(DuplicateEmailException.class)
	public ErrorResponse handleDuplicateEmailException(DuplicateEmailException ex, WebRequest req) {
		log.warn(ex.getMessage());
		return ErrorResponse.create(ex, HttpStatus.BAD_REQUEST, ex.getMessage());
	}

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(InvalidInputException.class)
	public ErrorResponse handleInvalidInputException(InvalidInputException ex, WebRequest req) {
		log.warn(ex.getMessage());
		return ErrorResponse.create(ex, HttpStatus.BAD_REQUEST, ex.getMessage());
	}

	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(RuntimeException.class)
	public ErrorResponse handleRuntimeException(RuntimeException ex, WebRequest req) {
		log.warn(ex.getMessage());
		return ErrorResponse.create(ex, HttpStatus.BAD_REQUEST, ex.getMessage());
	}
}
