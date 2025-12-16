package com.dev.project.patient_management;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public enum FindPatientsFilter {
	NONE("none"),
	AGE("age"),
	NAME("name"),
	EMAIL("email"),
	ID("id");

	private String value;

	private static final Logger log = LoggerFactory.getLogger(FindPatientsFilter.class);
	private static final Map<String, FindPatientsFilter> FILTERS_BY_NAME = new HashMap<>();


	static {
		Stream.of(FindPatientsFilter.values()).forEach(e -> FILTERS_BY_NAME.put(e.value, e));
	}

	FindPatientsFilter(String value) {
		this.value = value;
	}

	public static boolean isValid(String name) {
		return FILTERS_BY_NAME.containsKey(name.toLowerCase());
	}

	public static FindPatientsFilter byName(String name) {
		return FILTERS_BY_NAME.getOrDefault(name.toLowerCase(), FindPatientsFilter.NONE);
	}
}
