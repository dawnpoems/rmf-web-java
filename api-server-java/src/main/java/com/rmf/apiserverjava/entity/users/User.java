package com.rmf.apiserverjava.entity.users;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * User entity.
 */

//주석은 추후 로그인 관련 기능 추가시 추가
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "users")
public class User {

	@Id
	@Column(nullable = false, unique = true, columnDefinition = "VARCHAR(50)")
	private String username;

	// @Column(nullable = false, columnDefinition = "VARCHAR(255)")
	// private String password;

	@Column(name = "is_admin", nullable = false, columnDefinition = "TINYINT")
	private boolean isAdmin;

	// @OneToOne(fetch = FetchType.LAZY)
	// @JoinColumn(name = "email_id", nullable = false, columnDefinition = "INTEGER")
	// private Email email;

	@Builder
	public User(boolean isAdmin, String username) {
		this.isAdmin = isAdmin;
		this.username = username;
	}
}
