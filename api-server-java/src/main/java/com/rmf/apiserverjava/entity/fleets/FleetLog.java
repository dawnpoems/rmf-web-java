package com.rmf.apiserverjava.entity.fleets;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * FleetLog entity.
 */
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "fleetlog")
public class FleetLog {
	@Id
	@Column(name = "name", updatable = false, unique = true, columnDefinition = "VARCHAR(255)")
	private String name;
}
