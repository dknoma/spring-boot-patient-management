package com.dev.project.patient_management.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Patient {
	@Id
	@GeneratedValue
	private long id;
	private String name;
	private int age;
	private String email;

	@Override
	public String toString() {
		return String.format("PATIENT[id=%d, name='%s', age=%s, email='%s']", id, name, age, email);
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private Patient patient;

		private Builder() {
			this.patient = new Patient();
		}

		public Builder name(String name) {
			patient.name = name;
			return this;
		}

		public Builder age(int age) {
			patient.age = age;
			return this;
		}

		public Builder email(String email) {
			patient.email = email;
			return this;
		}

		public Patient build() {
			return patient;
		}
	}
}
