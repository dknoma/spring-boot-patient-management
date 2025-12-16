package com.dev.project.patient_management.security;

import static org.springframework.security.config.Customizer.withDefaults;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.CorsConfigurer;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	// @Component
	// public class JwtFilter extends OncePerRequestFilter {
	// 	@Override
	// 	protected void doFilterInternal(
	// 		HttpServletRequest request,
	// 		HttpServletResponse response,
	// 		FilterChain chain
	// 	) throws ServletException, IOException {
	// 		// JWT validation logic
	// 	}
	// }
	//
	// @Autowired
	// private JwtFilter jwtFilter;

	@Bean
	public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(userDetailsService);
		authenticationProvider.setPasswordEncoder(passwordEncoder);

		return new ProviderManager(authenticationProvider);
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(AbstractHttpConfigurer::disable);
		http.securityMatcher("/api/**")
			.authorizeHttpRequests(requests -> requests.requestMatchers("/api/admin/**").hasRole(Roles.ADMIN.getRole())
													   .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
													   .requestMatchers(HttpMethod.POST, "/api/**").hasRole(Roles.USER.getRole())
													   // .requestMatchers(HttpMethod.PUT, "/api/**").hasRole(Roles.USER.getRole())
													   .requestMatchers(HttpMethod.GET, "/api/**").permitAll()
													   .anyRequest()
													   .authenticated()
			)
			// .formLogin(withDefaults())
			.formLogin(form -> form.loginPage("/login")
								   .loginProcessingUrl("/api/auth/login")
								   .permitAll()
			)
			.logout(LogoutConfigurer::permitAll);

		return http.build();
	}

	@Bean
	public UserDetailsService userDetailsService() {
		PasswordEncoder encoder = passwordEncoder();
		UserDetails user = User.builder()
							   .username("test-user")
							   .password(encoder.encode("password"))
							   .roles(Roles.USER.getRole())
							   .build();
		UserDetails admin = User.builder()
								.username("admin")
								.password(encoder.encode("password123"))
								.roles(Roles.ADMIN.getRole())
								.build();

		return new InMemoryUserDetailsManager(user, admin);
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return PasswordEncoderFactories.createDelegatingPasswordEncoder();
	}
}
