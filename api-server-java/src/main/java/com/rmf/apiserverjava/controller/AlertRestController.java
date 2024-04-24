package com.rmf.apiserverjava.controller;

import org.springframework.http.ResponseEntity;

import com.rmf.apiserverjava.dto.alerts.AlertResponseDto;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;

/**
 * AlertRestController.
 *
 * <p>
 *
 * </p>
 */
public interface AlertRestController {
	/**
	 * PK인 alertId를 기준으로 Alert의 단일 조회를 수행한다.
	 * @throws NotFoundException
	 * */
	ResponseEntity<AlertResponseDto> getAlert(String alertId);
}
