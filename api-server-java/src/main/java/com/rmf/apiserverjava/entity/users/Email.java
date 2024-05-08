package com.rmf.apiserverjava.entity.users;

import com.rmf.apiserverjava.entity.users.ValidationCode;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Email entity.
 */

@Entity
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

	// public void setVerified(boolean isVerified) {
	// 	this.isVerified = isVerified;
	// }

	@Builder
	public Email(String email, boolean isVerified, ValidationCode validationCode) {
		this.email = email;
		this.isVerified = isVerified;
		this.validationCode = validationCode;
	}
}
