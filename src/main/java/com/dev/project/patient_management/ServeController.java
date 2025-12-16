package com.dev.project.patient_management;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller

public class ServeController {

	@RequestMapping("/api/login")
	public String loginPage() {
		return "login";
	}
}
