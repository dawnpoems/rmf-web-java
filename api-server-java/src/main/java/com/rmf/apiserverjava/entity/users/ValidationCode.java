package com.rmf.apiserverjava.entity.users;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * UserRole entity.
 */

// 추후 관련기능 추가시 Entity 어노테이션 추가
// @Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ValidationCode {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(updatable = false, unique = true, columnDefinition = "INTEGER")
	private int id;

	@Column(nullable = false, columnDefinition = "VARCHAR(50)")
	private String code;

	@Column(name = "expiration_time", nullable = false, columnDefinition = "DATETIME")
	private LocalDateTime expirationTime;
}
