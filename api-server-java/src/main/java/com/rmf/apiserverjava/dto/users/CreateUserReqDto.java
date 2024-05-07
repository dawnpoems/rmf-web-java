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
	private String id;

	@NotNull
	@NotEmpty
	private String email;

	@NotNull
	@NotEmpty
	private boolean isAdmin;

	@Builder
	public CreateUserReqDto(String id, String email, boolean isAdmin) {
		this.id = id;
		this.email = email;
		this.isAdmin = isAdmin;
	}
}
