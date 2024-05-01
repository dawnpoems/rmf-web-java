package com.rmf.apiserverjava.entity.tasks;

import java.sql.Timestamp;
import java.util.Map;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;
import com.rmf.apiserverjava.rmfapi.tasks.TaskStateApi;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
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
	@Column(nullable = false, columnDefinition = "jsonb")
	private TaskStateApi data;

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

	@Builder
	public TaskState(String id, TaskStateApi data, String category,
						String assignedTo, Timestamp unixMillisStartTime,
						Timestamp unixMillisFinishTime, String status,
						Timestamp unixMillisRequestTime, String requester) {
		this.id = id;
		this.data = data;
		this.category = category;
		this.assignedTo = assignedTo;
		this.unixMillisStartTime = unixMillisStartTime;
		this.unixMillisFinishTime = unixMillisFinishTime;
		this.status = status;
		this.unixMillisRequestTime = unixMillisRequestTime;
		this.requester = requester;
	}
}
