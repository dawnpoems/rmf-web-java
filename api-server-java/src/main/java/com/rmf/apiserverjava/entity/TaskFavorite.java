package com.rmf.apiserverjava.entity;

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
import lombok.NoArgsConstructor;

@Entity
@Table(name = "taskfavorite", indexes = {
	@Index(columnList = "name"),
	@Index(columnList = "unix_millis_earliest_start_time"),
	@Index(columnList = "category"),
	@Index(columnList = "user")
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TaskFavorite {

	@Id
	private String id;

	@Column(nullable = false)
	private String name;

	private Timestamp unixMillisEarliestStartTime;

	@Column(nullable = false, columnDefinition = "json")
	@JdbcTypeCode(SqlTypes.JSON)
	private Map<String, Object> priority;

	@Column(nullable = false)
	private String category;

	@Column(nullable = false, columnDefinition = "json")
	@JdbcTypeCode(SqlTypes.JSON)
	private Map<String, Object> description;

	@Column(nullable = false)
	private String user;
}
