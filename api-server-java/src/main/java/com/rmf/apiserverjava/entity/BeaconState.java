package com.rmf.apiserverjava.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "beaconstate", indexes = {
	@Index(columnList = "online"),
	@Index(columnList = "category"),
	@Index(columnList = "activated"),
	@Index(columnList = "level")
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BeaconState {

	@Id
	private String id;

	@Column(nullable = false)
	private int online;

	@Column(length = 255)
	private String category;

	@Column(nullable = false)
	private int activated;

	@Column(length = 255)
	private String level;

}
