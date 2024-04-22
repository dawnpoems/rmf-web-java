package com.rmf.apiserverjava.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "taskeventlog")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TaskEventLog {

	@Id
	private String taskId;

	@OneToMany(mappedBy = "task")
	private List<TaskEventLogLog> log;

	@OneToMany(mappedBy = "task")
	private List<TaskEventLogPhases> phases;
}
