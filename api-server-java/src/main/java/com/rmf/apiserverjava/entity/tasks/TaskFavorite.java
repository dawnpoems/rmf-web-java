package com.rmf.apiserverjava.entity.tasks;

import java.sql.Timestamp;
import java.util.Map;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * TaskFavorite entity.
 */

@Entity
@Table(name = "taskfavorite", indexes = {
	@Index(columnList = "name"),
	@Index(columnList = "unix_millis_earliest_start_time"),
	@Index(columnList = "category"),
	@Index(columnList = "user")
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class TaskFavorite {

	@Id
	@Column(updatable = false, unique = true, columnDefinition = "VARCHAR(255)")
	private String id;

	@Column(nullable = false, columnDefinition = "VARCHAR(255)")
	private String name;

	@Column(columnDefinition = "TIMESTAMP")
	private Timestamp unixMillisEarliestStartTime;

	@Column(nullable = false, columnDefinition = "json")
	@JdbcTypeCode(SqlTypes.JSON)
	private Map<String, Object> priority;

	@Column(nullable = false, columnDefinition = "VARCHAR(255)")
	private String category;

	@Column(nullable = false, columnDefinition = "json")
	@JdbcTypeCode(SqlTypes.JSON)
	private Map<String, Object> description;

	@Column(nullable = false, columnDefinition = "VARCHAR(255)")
	private String user;
}
