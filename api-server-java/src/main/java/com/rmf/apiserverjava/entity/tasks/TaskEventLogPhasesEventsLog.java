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
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * TaskEventLogPhasesEventsLog entity.
 */
@Entity
@Table(name = "taskeventlogphaseseventslog", uniqueConstraints = {
	@UniqueConstraint(columnNames = {"id", "seq"})
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class TaskEventLogPhasesEventsLog extends LogMixin {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(updatable = false, unique = true, columnDefinition = "INTEGER")
	private int id;

	@ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
	@JoinColumn(name = "event_id", nullable = false, columnDefinition = "INT")
	private TaskEventLogPhasesEvents event;
}
