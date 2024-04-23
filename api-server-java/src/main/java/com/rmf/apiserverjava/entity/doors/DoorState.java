package com.rmf.apiserverjava.entity.doors;

import com.rmf.apiserverjava.baseentity.JsonMixin;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "doorstate")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DoorState extends JsonMixin {
}
