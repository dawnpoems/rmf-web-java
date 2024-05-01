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
import lombok.Setter;

/**
 * TaskEventLogPhasesLog entity.
 */
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
@Table(name = "taskeventlogphaseslog", uniqueConstraints = {
	@UniqueConstraint(columnNames = {"id", "seq"})
})
@SequenceGenerator(
	name = "TASKEVENTLOGPHASESLOG_SEQ_GENERATOR",
	sequenceName = "TASKEVENTLOGPHASESLOG_SEQ",
	allocationSize = 1000
)
public class TaskEventLogPhasesLog extends LogMixin {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TASKEVENTLOGPHASESLOG_SEQ_GENERATOR")
	@Column(updatable = false, unique = true, columnDefinition = "INTEGER")
	private int id;

	@ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
	@JoinColumn(name = "phase_id", nullable = false, columnDefinition = "INT")
	private TaskEventLogPhases phase;
}
