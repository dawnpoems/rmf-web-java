package com.rmf.apiserverjava.entity.tasks;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * TaskEventLog entity.
 */
@Entity
@Table(name = "taskeventlog")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class TaskEventLog {

	@Id
	@Column(updatable = false, unique = true, columnDefinition = "VARCHAR(255)")
	private String taskId;
}
