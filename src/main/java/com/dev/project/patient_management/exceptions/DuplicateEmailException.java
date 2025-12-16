package com.dev.project.patient_management.exceptions;

public class DuplicateEmailException extends RuntimeException {
	public DuplicateEmailException(String msg) {
		super(msg);
	}
}
