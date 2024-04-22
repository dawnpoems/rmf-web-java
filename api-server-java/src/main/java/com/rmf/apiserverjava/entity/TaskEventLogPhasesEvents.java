package com.rmf.apiserverjava.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
import lombok.Setter;

@Entity
@Table(name = "taskeventlogphasesevents")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TaskEventLogPhasesEvents {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@ManyToOne
	@JoinColumn(name = "phase_id", nullable = false)
	private TaskEventLogPhases phase;

	@Column(nullable = false)
	private String event;

	@OneToMany(mappedBy = "event")
	private List<TaskEventLogPhasesEventsLog> log;
}
