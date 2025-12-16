package com.dev.project.patient_management.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dev.project.patient_management.models.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

	/**
	 * Find all patients with the given name
	 * @param name
	 * @return
	 */
	List<Patient> findByNameIgnoreCase(String name);

	/**
	 * Find all patients containing this partial name.
	 * @param partialName
	 * @return
	 */
	List<Patient> findByNameContainingIgnoreCase(String partialName);

	/**
	 * Find patients within this age range, inclusive.
	 * @param start
	 * @param end
	 * @return
	 */
	List<Patient> findByAgeBetween(int start, int end);

	/**
	 * Find patient by email. Emails are unique, so only 1 patient should be returned
	 * @param email
	 * @return
	 */
	Optional<Patient> findByEmail(String email);
}
