package com.rmf.apiserverjava.entity.buildingmaps;

import com.rmf.apiserverjava.baseentity.JsonMixin;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "buildingmap")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BuildingMap extends JsonMixin {
}

