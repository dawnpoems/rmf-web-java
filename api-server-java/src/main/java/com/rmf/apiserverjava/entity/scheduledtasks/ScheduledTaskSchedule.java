package com.rmf.apiserverjava.entity.scheduledtasks;

import java.sql.Timestamp;
import java.util.UUID;

import jakarta.persistence.CascadeType;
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
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Table(name = "scheduledtaskschedule", indexes = {
	@Index(name = "FK_SCHEDULEDTASKSCHEDULE_SCHEDULED_TASK_ID", columnList = "scheduled_task_id"),
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ScheduledTaskSchedule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, unique = true, nullable = false, columnDefinition = "INTEGER")
	private int id;

	/**
	 * 연관관계 편의 메서드를 위한 UUID
	 */
	@Column(name = "uuid", nullable = false, columnDefinition = "VARCHAR(255)")
	private final String uuid = UUID.randomUUID().toString();

	@Column(name = "every", columnDefinition = "SMALLINT")
	private Short every;

	@Column(name = "start_from", columnDefinition = "TIMESTAMP")
	private Timestamp startFrom;

	@Column(name = "until", columnDefinition = "TIMESTAMP")
	private Timestamp until;

	@Enumerated(EnumType.STRING)
	@Column(name = "period", nullable = false, columnDefinition = "VARCHAR(255)")
	private Period period;

	@Column(name = "at", columnDefinition = "VARCHAR(255)")
	private String at;

	@ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
	@JoinColumn(name = "scheduled_task_id", nullable = false, columnDefinition = "INTEGER")
	private ScheduledTask scheduledTask;

	/**
	 * 연관관계 편의 메서드 - 주체
	 */
	public void setScheduledTaskWith(ScheduledTask scheduledTask) {
		this.scheduledTask = scheduledTask;
		this.scheduledTask.addScheduledTaskSchedule(this);
	}

	@Builder
	public ScheduledTaskSchedule(int id, Short every, Timestamp startFrom, Timestamp until, Period period, String at,
		ScheduledTask scheduledTask) {
		this.id = id;
		this.every = every;
		this.startFrom = startFrom;
		this.until = until;
		this.period = period;
		this.at = at;
		this.scheduledTask = scheduledTask;
	}

	@Getter
	@RequiredArgsConstructor
	public enum Period {
		monday("monday"),
		tuesday("tuesday"),
		wednesday("wednesday"),
		thursday("thursday"),
		friday("friday"),
		saturday("saturday"),
		sunday("sunday"),
		day("day"),
		hour("hour"),
		minute("minute");

		private final String value;
	}
}
