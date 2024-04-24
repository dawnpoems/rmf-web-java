package com.rmf.apiserverjava.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rmf.apiserverjava.entity.alerts.Alert;
import com.rmf.apiserverjava.repository.AlertRepository;
import com.rmf.apiserverjava.service.AlertService;

import lombok.RequiredArgsConstructor;

/**
 * AlertServiceImpl.
 *
 * <p>
 *
 * </p>
 */
@Service
@RequiredArgsConstructor
public class AlertServiceImpl implements AlertService {
	private final AlertRepository alertRepository;

	@Override
	public Optional<Alert> getAlert(String alertId) {
		return alertRepository.findById(alertId);
	}
}
