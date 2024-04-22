package com.rmf.apiserverjava.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "scheduledtaskschedule")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ScheduledTaskSchedule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column
	private short every;

	@Column
	private Timestamp startFrom;

	@Column
	private Timestamp until;

	@Column
	private String period;

	@Column
	private String at;

	@ManyToOne
	@JoinColumn(name = "scheduled_task_id")
	private ScheduledTask scheduledTask;

	@Getter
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

		Period(String value) {
			this.value = value;
		}
	}
}
