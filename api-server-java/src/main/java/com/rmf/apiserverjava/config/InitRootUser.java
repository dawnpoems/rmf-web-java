package com.rmf.apiserverjava.config;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.service.UserService;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class InitRootUser {

	private static final String ROOT_USER_ID = "root";
	private static final String ROOT_USER_PASSWORD = "root";

	private final BCryptPasswordEncoder passwordEncoder;
	private final EntityManager entityManager;
	private final UserService userService;

	@PostConstruct
	public void init() {
		if (entityManager.find(User.class, ROOT_USER_ID) == null) {
			User root = User.builder()
				.username(ROOT_USER_ID)
				.password(passwordEncoder.encode(ROOT_USER_PASSWORD))
				.isAdmin(true)
				.build();
			userService.saveUser(root);
		}
	}
}
