package com.dev.project.patient_management.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dev.project.patient_management.exceptions.PatientNotFoundException;
import com.dev.project.patient_management.models.Patient;
import com.dev.project.patient_management.repositories.PatientRepository;

@Service
public class PatientService {

	@Autowired
	private PatientRepository repository;

	public Patient byId(long id) {
		return repository.findById(id).orElseThrow(PatientNotFoundException::new);
	}

	public Patient byEmail(String email) {
		return repository.findByEmail(email).orElseThrow(PatientNotFoundException::new);
	}

	public List<Patient> byNameIgnoreCase(String name) {
		return repository.findByNameIgnoreCase(name);
	}

	public List<Patient> byNameContainingIgnoreCase(String partialName) {
		return repository.findByNameContainingIgnoreCase(partialName);
	}

	public List<Patient> byAgeBetween(int start, int end) {
		return repository.findByAgeBetween(start ,end);
	}

	public boolean existingEmail(String email) {
		return repository.findByEmail(email).isPresent();
	}

	public List<Patient> getPatients() {
		return repository.findAll();
	}

	public Patient savePatient(Patient patient) {
		return repository.save(patient);
	}

	public void deletePatient(Patient patient) {
		repository.delete(patient);
	}

	public void deletePatient(long id) {
		repository.deleteById(id);
	}
}
