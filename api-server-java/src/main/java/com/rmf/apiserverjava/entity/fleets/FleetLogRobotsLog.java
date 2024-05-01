package com.rmf.apiserverjava.entity.fleets;

import com.rmf.apiserverjava.baseentity.LogMixin;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * FleetLogRobotsLog entity.
 *
 */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "fleetlogrobotslog", indexes = {
	@Index(name = "FK_FLEETLOGROBOTSLOG_ROBOT_ID", columnList = "robot_id"),
	@Index(name = "IDX_FLEETLOGROBOTSLOGG_UNIX_MILLIS_TIME_00", columnList = "unix_millis_time")},
	uniqueConstraints = {
		@UniqueConstraint(name = "UIDX_FLEETLOGROBOTSLOG_ID_SEQ_00", columnNames = {"id", "seq"})
	}
)
@SequenceGenerator(
	name = "FLEETLOGROBOTSLOG_SEQ_GENERATOR",
	sequenceName = "FLEETLOGROBOTSLOG_SEQ",
	allocationSize = 1000
)
public class FleetLogRobotsLog extends LogMixin {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "FLEETLOGROBOTSLOG_SEQ_GENERATOR")
	@Column(name = "id", updatable = false, unique = true, columnDefinition = "INTEGER")
	private Integer id;

	@JoinColumn(name = "robot_id", nullable = false, columnDefinition = "INTEGER")
	@ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
	private FleetLogRobots robot;
}
