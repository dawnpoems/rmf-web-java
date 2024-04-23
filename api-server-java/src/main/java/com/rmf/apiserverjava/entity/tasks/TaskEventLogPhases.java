package com.rmf.apiserverjava.entity.tasks;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * TaskEventLogPhases entity.
 */
@Entity
@Table(name = "taskeventlogphases")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class TaskEventLogPhases {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(updatable = false, unique = true, columnDefinition = "INTEGER")
	private int id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "task_id", nullable = false, columnDefinition = "VARCHAR(255)")
	private TaskEventLog task;

	@Column(nullable = false, columnDefinition = "VARCHAR(255)")
	private String phase;
}
