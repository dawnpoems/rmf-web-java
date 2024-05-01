package com.rmf.apiserverjava.entity.scheduledtasks;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.quartz.Trigger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "scheduledtask")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ScheduledTask {

	private static final Logger log = LoggerFactory.getLogger(ScheduledTask.class);
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, unique = true, nullable = false, columnDefinition = "INTEGER")
	private int id;

	@Column(name = "task_request", nullable = false, columnDefinition = "jsonb")
	@JdbcTypeCode(SqlTypes.JSON)
	private TaskRequestApi taskRequest;

	@Column(name = "created_by", nullable = false, columnDefinition = "VARCHAR(255)")
	private String createdBy;

	@Column(name = "last_ran", columnDefinition = "TIMESTAMP")
	private Timestamp lastRan;

	@Column(name = "except_dates", columnDefinition = "jsonb")
	@JdbcTypeCode(SqlTypes.JSON)
	private List<String> exceptDates;

	@OneToMany(mappedBy = "scheduledTask")
	private List<ScheduledTaskSchedule> schedules;

	@Builder
	public ScheduledTask(String createdBy, List<String> exceptDates, int id, Timestamp lastRan,
		List<ScheduledTaskSchedule> schedules, TaskRequestApi taskRequest) {
		this.createdBy = createdBy;
		this.exceptDates = exceptDates;
		this.id = id;
		this.lastRan = lastRan;
		this.schedules = schedules;
		this.taskRequest = taskRequest;
	}

	/**
	 * 연관관계 편의 메서드 - 호출
	 */
	protected void addScheduledTaskSchedule(ScheduledTaskSchedule scheduledTaskSchedule) {
		Optional<ScheduledTaskSchedule> result = this.schedules.stream()
			.filter(s -> s.getUuid().equals(scheduledTaskSchedule.getUuid()))
			.findAny();
		result.ifPresent(taskSchedule -> this.schedules.remove(taskSchedule));
		this.schedules.add(scheduledTaskSchedule);
	}

	public void updateLastRun(LocalDateTime now) {
		this.lastRan = Timestamp.valueOf(now);
	}

	/**
	 * Trigger 목록을 반환합니다.
	 */
	public List<Trigger> getTriggers() {
		return this.schedules.stream().map(ScheduledTaskSchedule::toTrigger).toList();
	}

	public void update(TaskRequestApi taskRequest, List<ScheduledTaskSchedule> schedules) {
		this.taskRequest = taskRequest;
		this.schedules = schedules;
	}

	public void addExceptDate(String exceptDate) {
		if (this.exceptDates == null) {
			this.exceptDates = new ArrayList<>();
		}
		exceptDates.add(exceptDate);
	}
}
