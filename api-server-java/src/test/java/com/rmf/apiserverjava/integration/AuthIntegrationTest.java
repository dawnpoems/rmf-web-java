package com.rmf.apiserverjava.integration;

import static org.assertj.core.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rmf.apiserverjava.config.annotation.IntegrationTest;
import com.rmf.apiserverjava.entity.jwt.RefreshToken;
import com.rmf.apiserverjava.entity.users.Email;
import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.global.utils.JwtUtil;
import com.rmf.apiserverjava.repository.RefreshTokenRepository;
import com.rmf.apiserverjava.repository.UserRepository;

import jakarta.persistence.EntityManager;
import jakarta.servlet.http.Cookie;

@IntegrationTest
@AutoConfigureMockMvc
@Transactional
public class AuthIntegrationTest {
	@Autowired
	EntityManager em;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	JwtUtil jwtUtil;

	@Autowired
	RefreshTokenRepository refreshTokenRepository;

	@Autowired
	UserRepository userRepository;

	@Nested
	@DisplayName("GET /is_login")
	class IsLogin {
		@Test
		@DisplayName("로그인 상태임을 확인한다.")
		void success() throws Exception {
			//Arrange
			//Act
			//Assert
			mockMvc.perform(get("/is_login")).andExpect(status().isOk());
		}
	}

	@Nested
	@DisplayName("POST /logout")
	class Logout {
		@Test
		@DisplayName("로그아웃에 성공한다.")
		void success() throws Exception {
			//Arrange
			//Act
			//Assert
			mockMvc.perform(post("/logout")).andExpect(status().isOk());
		}

		@Test
		@DisplayName("유저가 존재할 경우 DB에 저장된 RefreshToken을 삭제한다.")
		void successWithDeleteRefreshToken() throws Exception {
			//Arrange
			String username = "username";
			Cookie cookie = jwtUtil.createJwtCookie(username, "ROLE_ADMIN", JwtUtil.TokenType.REFRESH);
			Cookie accessCookie = jwtUtil.createJwtCookie(username, "ROLE_ADMIN", JwtUtil.TokenType.ACCESS);
			String ip = "ip";

			Email email = Email.builder().email("email").build();
			User user = User.builder().username(username).password("password").email(email).isAdmin(true).build();
			em.persist(email);
			em.persist(user);
			RefreshToken refreshToken = createRefresh(cookie, user, ip);
			em.persist(refreshToken);
			em.flush();
			em.clear();

			//Act
			//Assert
			mockMvc.perform(post("/logout").cookie(cookie).cookie(accessCookie)).andExpect(status().isOk());
			em.flush();

			Optional<User> existUser = userRepository.findById(username);
			assertThat(existUser).isNotEmpty();
			assertThat(refreshTokenRepository.findByUser(existUser.get())).isEmpty();
		}
	}

	public RefreshToken createRefresh(Cookie cookie, User user, String ip) {
		return RefreshToken.builder()
			.refreshToken(cookie.getValue())
			.user(user)
			.ip(ip)
			.build();
	}
}
