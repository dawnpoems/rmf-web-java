package com.rmf.apiserverjava.entity.buildingmaps;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.fasterxml.jackson.core.type.TypeReference;
import com.rmf.apiserverjava.global.converter.JsonConverter;
import com.rmf.apiserverjava.rosmsgs.buildingmap.BuildingMapMsg;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "buildingmap")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BuildingMap {

	@Id
	@Column(name = "id", nullable = false, unique = true, columnDefinition = "VARCHAR(255)")
	private String id;

	@Convert(converter = BuildingMapConverter.class)
	@Column(name = "data", nullable = false, columnDefinition = "json")
	@JdbcTypeCode(SqlTypes.JSON)
	private BuildingMapMsg data;

	@Builder
	public BuildingMap(String id, BuildingMapMsg data) {
		this.id = id;
		this.data = data;
	}

	/**
	 * BuildingMapConverter
	 *
	 * <p>
	 *     BuildingMapMsg를 변환하기 위한 Converter.
	 *     JsonConverter를 상속받아 구현한다.
	 * </p>
	 */
	static class BuildingMapConverter extends JsonConverter<BuildingMapMsg> {
		public BuildingMapConverter() {
			super(new TypeReference<>() {
			});
		}
	}
}

