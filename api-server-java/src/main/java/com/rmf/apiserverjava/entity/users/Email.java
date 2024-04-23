package com.rmf.apiserverjava.entity.users;

import com.rmf.apiserverjava.entity.users.ValidationCode;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Email entity.
 */

// @Entity
// 추후 로그인 추가시 주석 해제
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Email {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(updatable = false, unique = true, columnDefinition = "INTEGER")
	private int id;

	@Column(nullable = false, unique = true, columnDefinition = "VARCHAR(100)")
	private String email;

	@Column(nullable = false, columnDefinition = "TINYINT")
	private boolean isVerified;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "validation_code_id", nullable = false, columnDefinition = "INTEGER")
	private ValidationCode validationCode;
}
