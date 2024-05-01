package com.rmf.apiserverjava.entity.tasks;

import com.rmf.apiserverjava.baseentity.LogMixin;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * TaskEventLogLog entity.
 */
@Entity
@Table(name = "taskeventloglog", uniqueConstraints = {
	@UniqueConstraint(columnNames = {"task_id", "seq"})
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@SequenceGenerator(
	name = "TASKEVENTLOGLOG_SEQ_GENERATOR",
	sequenceName = "TASKEVENTLOGLOG_SEQ",
	allocationSize = 1000
)
public class TaskEventLogLog extends LogMixin {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TASKEVENTLOGLOG_SEQ_GENERATOR")
	@Column(updatable = false, unique = true, columnDefinition = "INTEGER")
	private int id;

	@ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
	@JoinColumn(name = "task_id", nullable = false, columnDefinition = "VARCHAR(255)")
	private TaskEventLog task;

}
