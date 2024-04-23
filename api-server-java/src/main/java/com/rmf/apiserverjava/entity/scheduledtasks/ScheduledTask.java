package com.rmf.apiserverjava.entity.scheduledtasks;

import java.sql.Timestamp;
import java.util.List;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "scheduledtask")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ScheduledTask {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, unique = true, nullable = false, columnDefinition = "INTEGER")
	private int id;

	@Column(name = "task_request", nullable = false, columnDefinition = "json")
	private String taskRequest;

	@Column(name = "created_by", nullable = false, columnDefinition = "VARCHAR(255)")
	private String createdBy;

	@Column(name = "last_ran", columnDefinition = "TIMESTAMP")
	private Timestamp lastRan;

	@Column(name = "except_dates", columnDefinition = "json")
	@JdbcTypeCode(SqlTypes.JSON)
	private List<String> exceptDates;
}
