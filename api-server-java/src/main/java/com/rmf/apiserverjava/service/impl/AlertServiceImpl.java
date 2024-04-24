package com.rmf.apiserverjava.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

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
	 * repository에 alert 단일 조회를 요청한다.
	 */
	@Override
	public Optional<Alert> getAlert(String alertId) {
		return alertRepository.findById(alertId);
	}
}
