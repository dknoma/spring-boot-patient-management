package com.dev.project.patient_management;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailUtil {

	private static final Pattern EMAIL_PATTERN = Pattern.compile("(?<username>\\w+)@(?<domain>[a-zA-Z0-9.-]+)\\.[a-zA-Z]{2,}");

	private EmailUtil() {}

	public static boolean formatValid(String email) {
		final Matcher matcher = EMAIL_PATTERN.matcher(email);
		return matcher.matches();
	}
}
