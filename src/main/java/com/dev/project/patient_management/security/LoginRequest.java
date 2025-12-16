package com.dev.project.patient_management.security;

import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class LoginRequest {
	private String username;
	private String password;
}
