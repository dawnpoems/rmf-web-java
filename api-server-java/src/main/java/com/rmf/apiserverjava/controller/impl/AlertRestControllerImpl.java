package com.rmf.apiserverjava.controller.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.AlertRestController;
import com.rmf.apiserverjava.dto.alerts.AlertResponseDto;
import com.rmf.apiserverjava.dto.alerts.CreateAlertDto;
import com.rmf.apiserverjava.dto.alerts.CreateAlertRequestDto;
import com.rmf.apiserverjava.entity.alerts.Alert;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.service.AlertService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * AlertControllerImpl.
 *
 * <p>
 *	AlertRestController의 구현체.
 * </p>
 */
@RestController
@RequestMapping("/alerts")
@RequiredArgsConstructor
public class AlertRestControllerImpl implements AlertRestController {
	public static final String ALTER_WITH_ID_NOT_FOUND = "Alert with ID %s not found";
	public static final String CREATE_ALERT_FAILED = "Failed to create Alert with ID ";
	public static final String ACKNOWLEDGE_ALERT_FAILED = "Could acknowledge alert with ID ";



	private final AlertService alertService;

	/**
	 * 서비스에 alert의 전체 조회를 요청한다.
	 */
	@Override
	@GetMapping
	public ResponseEntity<List<AlertResponseDto>> getAlerts() {
		List<Alert> alerts = alertService.getAlerts();
		List<AlertResponseDto> alertsDto = alerts.stream()
			.map(AlertResponseDto.MapStruct.INSTANCE::toDto)
			.collect(Collectors.toList());
		return ResponseEntity.ok(alertsDto);
	}

	/**
	 * 서비스에 alert의 조회를 요청한다. alert가 존재하지 않을 경우 NotFoundException을 발생시킨다.
	 */
	@Override
	@GetMapping("/{alertId}")
	public ResponseEntity<AlertResponseDto> getAlert(@PathVariable String alertId) {
		Alert alert = alertService.getAlert(alertId)
			.orElseThrow(() -> new NotFoundException(String.format(ALTER_WITH_ID_NOT_FOUND, alertId)));
		return ResponseEntity.ok(AlertResponseDto.MapStruct.INSTANCE.toDto(alert));
	}

	/**
	 * 서비스에 alert 생성을 요청한다. 생성에 실패할 경우 NotFoundException을 발생시킨다.
	 */
	@Override
	@PostMapping
	public ResponseEntity<AlertResponseDto> createAlert(@ModelAttribute @Valid CreateAlertRequestDto requestDto) {
		CreateAlertDto createAlertDto = CreateAlertDto.MapStruct.INSTANCE.toDto(requestDto);
		Alert alert = alertService.createAlert(createAlertDto)
			.orElseThrow(() -> new NotFoundException(CREATE_ALERT_FAILED + createAlertDto.getAlertId()));
		return ResponseEntity.ok(AlertResponseDto.MapStruct.INSTANCE.toDto(alert));
	}

	/**
	 * 서비스에 alert의 acknowledge 이벤트를 요청한다. 실패할 경우 NotFoundException을 발생시킨다.
	 */
	@Override
	@PostMapping("/{alertId}")
	public ResponseEntity<AlertResponseDto> acknowledgeAlert(@PathVariable String alertId) {
		Alert alert = alertService.acknowledgeAlert(alertId)
			.orElseThrow(() -> new NotFoundException(ACKNOWLEDGE_ALERT_FAILED + alertId));
		// TODO: alert_events.alerts.on_next(alert) socket io 구현시 추가
		return ResponseEntity.ok(AlertResponseDto.MapStruct.INSTANCE.toDto(alert));
	}
}
