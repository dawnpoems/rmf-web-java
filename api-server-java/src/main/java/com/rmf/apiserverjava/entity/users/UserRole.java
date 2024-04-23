package com.rmf.apiserverjava.entity.users;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * UserRole entity.
 */

@Entity
@Table(uniqueConstraints = {
	@UniqueConstraint(columnNames = {"userId", "roleId"})
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserRole {

	// 주석은 추후 로그인 관련 기능 추가시 추가
	// @Id
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	// @Column(updatable = false, unique = true, columnDefinition = "INTEGER")
	// private int id;

	//추후 로그인 관련 기능 추가시 @Id삭제
	@Id
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false, columnDefinition = "INTEGER")
	private User user;

	//추후 로그인 관련 기능 추가시 @Id삭제
	@Id
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "role_id", nullable = false, columnDefinition = "INTEGER")
	private Role role;
}
