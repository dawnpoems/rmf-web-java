package com.rmf.apiserverjava.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

// @Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ValidationCode {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(length = 50, nullable = false)
	private String code;

	@Column(name = "expiration_time", nullable = false)
	private LocalDateTime expirationTime;

}
