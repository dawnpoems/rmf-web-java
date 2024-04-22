package com.rmf.apiserverjava.entity;

import com.rmf.apiserverjava.baseentity.LogMixin;

import jakarta.persistence.Entity;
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
import lombok.Setter;

@Entity
@Table(name = "taskeventlogphaseseventslog", uniqueConstraints = {
	@UniqueConstraint(columnNames = {"id", "seq"})
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TaskEventLogPhasesEventsLog extends LogMixin {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@ManyToOne
	@JoinColumn(name = "event_id", nullable = false)
	private TaskEventLogPhasesEvents event;
}
