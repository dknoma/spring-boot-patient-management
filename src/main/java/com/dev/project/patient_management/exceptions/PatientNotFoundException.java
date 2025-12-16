package com.dev.project.patient_management.exceptions;

import lombok.Getter;

@Getter
public class PatientNotFoundException extends RuntimeException {

	public PatientNotFoundException() {
		super("Patient not found...");
	}

	public PatientNotFoundException(String msg) {
		super(msg);
	}
}
