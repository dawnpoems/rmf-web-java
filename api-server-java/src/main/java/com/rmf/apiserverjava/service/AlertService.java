package com.rmf.apiserverjava.service;

import java.util.Optional;

import com.rmf.apiserverjava.entity.alerts.Alert;

/**
 * AlertService.
 *
 * <p>
 *
 * </p>
 */
public interface AlertService {
	/**
	 * alert 단일 조회를 수행한다.
	 */
	Optional<Alert> getAlert(String alertId);
}
