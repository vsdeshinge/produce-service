package com.posspole.produce.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	  http.csrf(csrf -> csrf.disable())
	     .authorizeHttpRequests(auth -> auth
	       .requestMatchers(
	         "/v3/api-docs", "/v3/api-docs/**",
	         "/swagger-ui.html", "/swagger-ui/**"
	       ).permitAll()
	       .requestMatchers(HttpMethod.GET, "/api/listings/**").permitAll()
	       .anyRequest().hasRole("ADMIN")
	     )
	     .httpBasic(Customizer.withDefaults());
	  return http.build();
	}

	@Bean
	UserDetailsService users(PasswordEncoder encoder) {
	  UserDetails admin = User.builder()
	      .username("admin")
	      .password(encoder.encode("admin123"))
	      .roles("ADMIN")
	      .build();
	  return new InMemoryUserDetailsManager(admin);
	}

	@Bean
	PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

}
