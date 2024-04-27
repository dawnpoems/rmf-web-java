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
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * FleetLogLog entity.
 *
 */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "fleetloglog", indexes = {
	@Index(name = "FK_FLEETLOGLOG_FLEET_ID", columnList = "fleet_id"),
	@Index(name = "IDX_FLEETLOGLOG_UNIX_MILLIS_TIME_00", columnList = "unix_millis_time")},
	uniqueConstraints = {
		@UniqueConstraint(name = "UIDX_FLEETLOGLOG_FLEET_ID_SEQ_00", columnNames = {"fleet_id", "seq"})
	}
)
public class FleetLogLog extends LogMixin {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, unique = true, columnDefinition = "INTEGER")
	private Integer id;

	@JoinColumn(name = "fleet_id", nullable = false, columnDefinition = "VARCHAR(255)")
	@ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
	private FleetLog fleet;
}
