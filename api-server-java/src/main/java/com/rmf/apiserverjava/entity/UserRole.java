package com.rmf.apiserverjava.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(uniqueConstraints = {
	@UniqueConstraint(columnNames = {"userId", "roleId"})
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserRole {

	// @Id
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	// private int id;
	// 주석은 추후 로그인 관련 기능 추가시 추가

	//추후 로그인 관련 기능 추가시 @Id삭제
	@Id
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	//추후 로그인 관련 기능 추가시 @Id삭제
	@Id
	@ManyToOne
	@JoinColumn(name = "role_id", nullable = false)
	private Role role;
}
