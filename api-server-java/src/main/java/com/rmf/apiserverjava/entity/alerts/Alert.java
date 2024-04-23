package com.rmf.apiserverjava.entity.alerts;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Alert entity.
 */
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "alert", indexes = {
	@Index(name = "IDX_ALERT_ORIGINAL_ID_00", columnList = "original_id"),
	@Index(name = "IDX_ALERT_CATEGORY_00", columnList = "category"),
	@Index(name = "IDX_ALERT_UNIX_MILLIS_CREATED_TIME_00", columnList = "unix_millis_created_time"),
	@Index(name = "IDX_ALERT_ACKNOWLEDGED_BY_00", columnList = "acknowledged_by"),
	@Index(name = "IDX_ALERT_UNIX_MILLIS_ACKNOWLEDGED_TIME_00", columnList = "unix_millis_acknowledged_time")
})
public class Alert {
	@Id
	@Column(name = "id", updatable = false, unique = true, columnDefinition = "VARCHAR(255)")
	private String id;

	@Column(name = "original_id", nullable = false, columnDefinition = "VARCHAR(255)")
	private String originalId;

	@Enumerated(EnumType.STRING)
	@Column(name = "category", nullable = false, columnDefinition = "VARCHAR(7)")
	private Category category;

	@Column(name = "unix_millis_created_time", nullable = false, columnDefinition = "BIGINT")
	private long unixMillisCreatedTime;

	@Column(name = "acknowledged_by", columnDefinition = "VARCHAR(255)")
	private String acknowledged_by;

	@Column(name = "unix_millis_acknowledged_time", columnDefinition = "BIGINT")
	private Long unixMillisAcknowledgedTime;

	public enum Category {
		Default("default"),
		Task("task"),
		Fleet("fleet"),
		Robot("robot");

		private final String value;

		Category(String value) {
			this.value = value;
		}
	}
}
