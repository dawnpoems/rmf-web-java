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
 * TaskEventLogPhasesEvents entity.
 */
@Entity
@Table(name = "taskeventlogphasesevents")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class TaskEventLogPhasesEvents {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(updatable = false, unique = true, columnDefinition = "INTEGER")
	private int id;

	@Column(nullable = false, columnDefinition = "VARCHAR(255)")
	private String event;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "phase_id", nullable = false, columnDefinition = "INT")
	private TaskEventLogPhases phase;
}
