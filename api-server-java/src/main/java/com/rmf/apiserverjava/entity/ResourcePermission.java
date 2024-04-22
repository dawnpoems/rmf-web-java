package com.rmf.apiserverjava.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "resourcepermission")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ResourcePermission {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "authz_grp", nullable = false)
	private String authzGrp;

	@Column(nullable = false)
	private String action;

	@ManyToOne
	@JoinColumn(name = "role_id", nullable = false)
	private Role role;

}
