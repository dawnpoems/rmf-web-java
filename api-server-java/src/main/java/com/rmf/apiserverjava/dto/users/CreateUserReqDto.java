package com.rmf.apiserverjava.dto.users;

import org.testcontainers.shaded.org.checkerframework.checker.units.qual.N;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
public class CreateUserReqDto {

	@NotNull
	@NotEmpty
	private String username;

	@NotNull
	@NotEmpty
	private String email;

	@NotNull
	@NotEmpty
	private boolean isAdmin;

	@Builder
	public CreateUserReqDto(String username, String email, boolean isAdmin) {
		this.username = username;
		this.email = email;
		this.isAdmin = isAdmin;
	}
}
