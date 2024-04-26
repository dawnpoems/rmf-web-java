package com.rmf.apiserverjava.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rmf.apiserverjava.dto.alerts.CreateAlertDto;
import com.rmf.apiserverjava.entity.alerts.Alert;
import com.rmf.apiserverjava.repository.AlertRepository;
import com.rmf.apiserverjava.service.AlertService;

import lombok.RequiredArgsConstructor;

/**
 * AlertServiceImpl.
 *
 * <p>
 *	AlertService의 구현체.
 * </p>
 */
@Service
@RequiredArgsConstructor
public class AlertServiceImpl implements AlertService {
	private final AlertRepository alertRepository;

	/**
	 * repository에 alert 전체 조회를 요청한다.
	 */
	@Override
	public List<Alert> getAlerts() {
		return alertRepository.findAll();
	}

	/**
	 * <p>
	 * 	repository에 alert 생성을 요청한다.
	 * 	이미 존재하는 alert일 경우 엔티티에 update를 요청한다.
	 * 	생성에 실패할 경우 Optional.empty()를 반환한다.
	 * </p>
	 */
	@Override
	@Transactional
	public Optional<Alert> createAlert(CreateAlertDto createAlertDto) {
		try {
			Optional<Alert> alert = alertRepository.findById(createAlertDto.getAlertId());
			if (alert.isPresent()) {
				Alert existingAlert = alert.get();
				existingAlert.update(createAlertDto.getCategory());
				return Optional.of(existingAlert);
			} else {
				Alert newAlert = CreateAlertDto.MapStruct.INSTANCE.toEntity(createAlertDto);
				alertRepository.save(newAlert);
				return Optional.of(newAlert);
			}
		} catch (Exception e) {
			return Optional.empty();
		}
	}

	/**
	 * repository에 alert 단일 조회를 요청한다.
	 */
	@Override
	public Optional<Alert> getAlert(String alertId) {
		return alertRepository.findById(alertId);
	}
}
