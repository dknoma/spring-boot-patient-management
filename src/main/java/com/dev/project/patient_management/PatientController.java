package com.dev.project.patient_management;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dev.project.patient_management.exceptions.DuplicateEmailException;
import com.dev.project.patient_management.exceptions.InvalidInputException;
import com.dev.project.patient_management.models.Patient;
import com.dev.project.patient_management.services.PatientService;
import com.netflix.appinfo.InstanceInfo;
import com.netflix.discovery.EurekaClient;

@RestController
@RequestMapping("/api")
public class PatientController {

	private static final Logger log = LoggerFactory.getLogger(PatientController.class);
	private static final String PATIENTS_PATH = "/patients";

	@Autowired
	private PatientService service;

	@Autowired
	private EurekaClient eurekaClient;

	@GetMapping("/test-eureka-clients")
	public String testGetClient() {
		InstanceInfo service = eurekaClient.getApplication("USERSCLIENT")
										   .getInstances()
										   .get(0);
		log.info(service.toString());
		return String.format("InstanceInfo - %s:%s", service.getAppName(), service.getPort());
	}

	@GetMapping(PATIENTS_PATH + "/{id}")
	public Patient byId(
		@PathVariable("id") long id
	) {
		return service.byId(id);
	}

	@GetMapping(PATIENTS_PATH + "/find")
	public List<Patient> findPatients(
		@RequestParam Map<String, String> parameters
		// @RequestParam Optional<String> filterType,
		// @RequestParam Optional<String> name,
		// @RequestParam Optional<String> exactMatch,
		// @RequestParam Optional<String> email,
		// @RequestParam Optional<String> age,
		// @RequestParam Optional<String> start,
		// @RequestParam Optional<String> end,
		// @RequestParam Optional<String> id
	) {
		log.info(String.format("parameters=%s", parameters));

		if (parameters.containsKey("filter-type")) {
			final FindPatientsFilter filter = FindPatientsFilter.byName(parameters.get("filter-type"));
			log.info(String.format("Filter = %s", filter));

			if (filter == FindPatientsFilter.NAME) {
				return getPatientsByName(parameters.get("name"),
										 Boolean.parseBoolean(parameters.getOrDefault("exact-match", "true")));
			} else if (filter == FindPatientsFilter.EMAIL) {
				return List.of(getPatientByEmail(parameters.get("email")));
			} else if (filter == FindPatientsFilter.AGE) {
				if (parameters.containsKey("age")) {
					final int age = Integer.parseInt(parameters.get("age"));
					return getPatientsByAgeBetween(age, age);
				} else {
					return getPatientsByAgeBetween(Integer.parseInt(parameters.get("start")),
												   Integer.parseInt(parameters.get("end")));
				}
			} else if (filter == FindPatientsFilter.ID) {
				return List.of(byId(Long.parseLong(parameters.get("id"))));
			}

			return List.of();
		} else {
			return service.getPatients();
		}
	}

	@GetMapping(PATIENTS_PATH)
	public List<Patient> getPatients() {
		return service.getPatients();
	}

	@GetMapping(PATIENTS_PATH + "/find/byName")
	public List<Patient> getPatientsByName(
		@RequestParam("name") String name,
		@RequestParam(value = "exact-match", required = false) boolean exactMatch
	) {
		return exactMatch ? service.byNameIgnoreCase(name) : service.byNameContainingIgnoreCase(name);
	}

	@GetMapping(PATIENTS_PATH + "/find/byAges")
	public List<Patient> getPatientsByAgeBetween(
		@RequestParam("start") int start,
		@RequestParam("end") int end
	) {
		return service.byAgeBetween(start, end);
	}

	@GetMapping(PATIENTS_PATH + "/find/byEmail")
	public Patient getPatientByEmail(
		@RequestParam("email") String email
	) {
		if (email == null || email.isEmpty() || !EmailUtil.formatValid(email)) {
			throw new InvalidInputException("Please enter a valid email");
		}

		return service.byEmail(email);
	}

	@PostMapping(PATIENTS_PATH)
	public ResponseEntity<Patient> createPatient(
		@RequestBody Patient patient
	) {
		if (patient.getName() == null || patient.getName()
												.isEmpty()) {
			throw new InvalidInputException("Please enter a valid name");
		}

		if (patient.getAge() < 0) {
			throw new InvalidInputException("Age must be ≥ 0");
		}

		if (patient.getEmail() == null || patient.getEmail()
												 .isEmpty() || !EmailUtil.formatValid(patient.getEmail())) {
			throw new InvalidInputException("Please enter a valid email");
		}

		if (service.existingEmail(patient.getEmail())) {
			throw new DuplicateEmailException("Email is already in use");
		}

		Patient newPatient = service.savePatient(patient);
		return ResponseEntity.ok(newPatient);
	}

	/**
	 * Updates an existing patient
	 * @param patient
	 * @param id
	 * @return
	 */
	@PutMapping(PATIENTS_PATH + "/{id}")
	public ResponseEntity<Patient> updatePatient(
		@RequestBody Patient patient,
		@PathVariable("id") long id
	) {
		if (patient.getAge() < 0) {
			throw new InvalidInputException("Age must be ≥ 0");
		}

		if (patient.getEmail() != null && !patient.getEmail()
												  .isEmpty() && !EmailUtil.formatValid(patient.getEmail())) {
			throw new InvalidInputException("Please enter a valid email");
		}

		if (service.existingEmail(patient.getEmail())) {
			throw new DuplicateEmailException("Email is already in use");
		}

		Patient original = service.byId(id);

		// only update name if not empty
		if (!patient.getName()
					.isEmpty()) {
			original.setName(patient.getName());
		}

		// do not set age to 0
		if (patient.getAge() > 0 && patient.getAge() != original.getAge()) {
			original.setAge(patient.getAge());
		}

		// only update email if it is present
		if (patient.getEmail() != null || !patient.getEmail()
												  .isEmpty()) {
			original.setEmail(patient.getEmail());
		}

		return ResponseEntity.ok(service.savePatient(original));
	}

	@DeleteMapping("/admin" + PATIENTS_PATH + "/remove/{id}")
	public ResponseEntity<Patient> deletePatient(
		@PathVariable("id") long id
	) {
		Patient p = byId(id);
		service.deletePatient(p);
		return ResponseEntity.ok()
							 .build();
	}


}
