package com.rmf.apiserverjava.entity.tasks;

import java.sql.Timestamp;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.rmf.apiserverjava.rmfapi.tasks.TaskStateApi;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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

	private Timestamp timeConverter(Long unixMillis) {
		if (unixMillis == null) {
			return null;
		}
		return new Timestamp(unixMillis / 1000 * 1000);
	}

	public void updateTaskState(TaskStateApi taskStateApi) {

		this.data = taskStateApi;
		this.category = taskStateApi.getCategory().getCategory();
		this.assignedTo = taskStateApi.getAssignedTo().getName();
		this.unixMillisStartTime = timeConverter(taskStateApi.getUnixMillisStartTime());
		this.unixMillisFinishTime = timeConverter(taskStateApi.getUnixMillisFinishTime());
		this.status = taskStateApi.getStatus().getValue();
		this.unixMillisRequestTime = timeConverter(taskStateApi.getBooking().getUnixMillisRequestTime());
		this.requester = taskStateApi.getBooking().getRequester();
	}

	@Builder
	public TaskState(String id, TaskStateApi data, String category,
		String assignedTo, Long unixMillisStartTime,
		Long unixMillisFinishTime, String status,
		Long unixMillisRequestTime, String requester) {
		this.id = id;
		this.data = data;
		this.category = category;
		this.assignedTo = assignedTo;
		this.unixMillisStartTime = timeConverter(unixMillisStartTime);
		this.unixMillisFinishTime = timeConverter(unixMillisFinishTime);
		this.status = status;
		this.unixMillisRequestTime = timeConverter(unixMillisRequestTime);
		this.requester = requester;
	}
}
