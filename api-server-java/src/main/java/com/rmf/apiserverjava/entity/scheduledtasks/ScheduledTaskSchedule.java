package com.rmf.apiserverjava.entity.scheduledtasks;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "scheduledtaskschedule", indexes = {
	@Index(name = "FK_SCHEDULEDTASKSCHEDULE_SCHEDULED_TASK_ID", columnList = "scheduled_task_id"),
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ScheduledTaskSchedule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, unique = true, nullable = false, columnDefinition = "INTEGER")
	private int id;

	@Column(name = "every", columnDefinition = "SMALLINT")
	private short every;

	@Column(name = "start_from", columnDefinition = "TIMESTAMP")
	private Timestamp startFrom;

	@Column(name = "until", columnDefinition = "TIMESTAMP")
	private Timestamp until;

	@Enumerated(EnumType.STRING)
	@Column(name = "period", nullable = false, columnDefinition = "VARCHAR(255)")
	private Period period;

	@Column(name = "at", columnDefinition = "VARCHAR(255)")
	private String at;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "scheduled_task_id", nullable = false, columnDefinition = "INTEGER")
	private ScheduledTask scheduledTask;

	@Getter
	@RequiredArgsConstructor
	enum Period {
		MONDAY("monday"),
		TUESDAY("tuesday"),
		WEDNESDAY("wednesday"),
		THURSDAY("thursday"),
		FRIDAY("friday"),
		SATURDAY("saturday"),
		SUNDAY("sunday"),
		DAY("day"),
		HOUR("hour"),
		MINUTE("minute");

		private final String value;
	}
}
