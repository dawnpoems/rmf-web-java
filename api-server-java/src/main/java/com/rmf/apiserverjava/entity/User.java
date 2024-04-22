package com.rmf.apiserverjava.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

//주석은 추후 로그인 관련 기능 추가시 추가
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {
	@Id
	private String username;

	// @Column(nullable = false)
	// private String password;

	@Column(name = "is_admin", nullable = false)
	private boolean isAdmin;

	// @OneToOne
	// @JoinColumn(name = "email_id", nullable = false)
	// private Email email;
}
