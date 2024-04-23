package com.rmf.apiserverjava.entity.doors;

import com.rmf.apiserverjava.baseentity.Health;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "doorhealth")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DoorHealth extends Health {
}
