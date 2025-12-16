package com.dev.project.patient_management.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

	private static final Logger log = LoggerFactory.getLogger(AuthenticationController.class);
	@Autowired
	private AuthenticationManager authenticationManager;

	private final SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();

	@PostMapping("/login")
	public ResponseEntity<String> login(
		@RequestBody LoginRequest req,
		// @RequestParam("username") String username,
		// @RequestParam("password") String password,
		HttpServletRequest request
	) {
		log.info(String.format("login request '%s'", req.getUsername()));
		Authentication authenticationRequest = UsernamePasswordAuthenticationToken.unauthenticated(req.getUsername(),
																								   req.getPassword());
		Authentication authenticationResponse = this.authenticationManager.authenticate(authenticationRequest);

		SecurityContextHolder.getContext().setAuthentication(authenticationResponse);

		HttpSession session = request.getSession();
		session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());

		log.info(String.format("LOGGED IN '%s'", req.getUsername()));

		return ResponseEntity.ok("Logged in successfully!");
	}

	@PostMapping("/logout")
	public ResponseEntity<String> logout(
		HttpServletRequest request,
		HttpServletResponse response,
		Authentication authentication
	) {
		logoutHandler.logout(request, response, authentication);

		request.getSession().removeAttribute("SPRING_SECURITY_CONTEXT");
		request.getSession().invalidate();
		SecurityContextHolder.clearContext();

		return ResponseEntity.ok("Logged out successfully!");
	}
}
