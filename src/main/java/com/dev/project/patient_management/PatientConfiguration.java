package com.dev.project.patient_management;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.dev.project.patient_management.models.Patient;
import com.dev.project.patient_management.repositories.PatientRepository;

@Configuration
public class PatientConfiguration {

	private static final Logger log = LoggerFactory.getLogger(PatientConfiguration.class);

	@Bean
	public CommandLineRunner init(PatientRepository repo) {
		return args -> {
			Patient p1 = Patient.builder()
								.name("Bobby")
								.age(55)
								.email("bobby@gmail.com")
								.build();
			Patient p2 = Patient.builder()
								.name("John")
								.age(25)
								.email("johnny@gmail.com")
								.build();
			Patient p3 = Patient.builder()
								.name("Bobbert")
								.age(14)
								.email("swagman67@yahoo.com")
								.build();

			repo.save(p1);
			repo.save(p2);
			repo.save(p3);

			log.info("Initializing test config...");
		};
	}
}
