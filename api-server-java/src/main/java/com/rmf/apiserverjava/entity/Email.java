package com.rmf.apiserverjava.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

// @Entity
// 추후 로그인 추가시 주석 해제
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Email {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(length = 100, nullable = false, unique = true)
	private String email;

	@Column(nullable = false)
	private boolean isVerified;

	@OneToOne
	@JoinColumn(name = "validation_code_id", nullable = false)
	private ValidationCode validationCode;
}
