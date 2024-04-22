package com.rmf.apiserverjava.entity;

import java.sql.Timestamp;
import java.util.List;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.data.annotation.CreatedBy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "scheduledtask")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ScheduledTask {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column
	private String taskRequest;

	@Column
	@CreatedBy
	private String createdBy;

	@Column
	private Timestamp lastRan;

	@Column(nullable = false, columnDefinition = "json")
	@JdbcTypeCode(SqlTypes.JSON)
	private List<String> exceptDates;

	@OneToMany(mappedBy = "scheduledTask")
	private List<ScheduledTaskSchedule> schedules;
}
