package com.dev.project.patient_management.security;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import lombok.Getter;

@Getter
public enum Roles {
	NONE("NONE"),
	USER("USER"),
	ADMIN("ADMIN");

	private final String role;
	private static final Map<String, Roles> ROLES = new HashMap<>();

	static {
		Arrays.asList(Roles.values()).forEach(r -> ROLES.put(r.role, r));
	}

	Roles(String role) {
		this.role = role;
	}

	public Roles byName(String role) {
		return ROLES.getOrDefault(role.toLowerCase(), NONE);
	}
}
