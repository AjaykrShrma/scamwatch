package com.scamwatch.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class AuthResponse {
	private String token;
	private String name;
	private String email;
	private String role;

	public AuthResponse() {
		super();
	}

	public AuthResponse(String token, String name, String email, String role) {
		super();
		this.token = token;
		this.name = name;
		this.email = email;
		this.role = role;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "AuthResponse [token=" + token + ", name=" + name + ", email=" + email + ", role=" + role + "]";
	}

}