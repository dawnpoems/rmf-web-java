package com.rmf.apiserverjava.entity.tasks;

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
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * TaskState entity.
 */

@Entity
@Table(name = "taskstate")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class TaskState {

	@Id
	@Column(updatable = false, unique = true, columnDefinition = "VARCHAR(255)")
	private String id;

	@JdbcTypeCode(SqlTypes.JSON)
	@Column(nullable = false, columnDefinition = "json")
	private Map<String, Object> data;

	@Column(columnDefinition = "VARCHAR(255)")
	private String category;

	@Column(columnDefinition = "VARCHAR(255)")
	private String assignedTo;

	@Column(columnDefinition = "TIMESTAMP")
	private Timestamp unixMillisStartTime;

	@Column(columnDefinition = "TIMESTAMP")
	private Timestamp unixMillisFinishTime;

	@Column(columnDefinition = "VARCHAR(255)")
	private String status;

	private Timestamp unixMillisRequestTime;

	private String requester;
}
