package com.rmf.apiserverjava.entity;

import java.sql.Timestamp;
import java.util.Map;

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
@Table(name = "taskstate")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TaskState {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String id;

	@Column(nullable = false, columnDefinition = "json")
	@JdbcTypeCode(SqlTypes.JSON)
	private Map<String, Object> data;

	private String category;

	private String assignedTo;

	private Timestamp unixMillisStartTime;

	private Timestamp unixMillisFinishTime;

	private String status;

	private Timestamp unixMillisRequestTime;

	private String requester;
}
