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
import lombok.extern.slf4j.Slf4j;

/**
 * AlertServiceImpl.
 *
 * <p>
 *	AlertService의 구현체.
 * </p>
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AlertServiceImpl implements AlertService {
	private final AlertRepository alertRepository;
	private final TaskServiceImpl taskService;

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
	 * 사용자에게 인지된 알림을 생성하고 반환한다. 기존에 존재하던 알림은 삭제한다. id에 해당하는 알림이 존재하지 않을 경우 originalId를 기준으로 조회한다.
	 */
	@Override
	@Transactional
	public Optional<Alert> acknowledgeAlert(String alertId) {
		Optional<Alert> alert = alertRepository.findById(alertId);
		long ackTimeMills = System.currentTimeMillis();
		String username = "username"; //TODO : 유저 기능 추가 후 "username" 필드 개선

		if (!alert.isPresent()) {
			return getAlertByOriginalId(alertId);
		}

		Alert newAlert = alert.get().clone().acknowledge(ackTimeMills, username);
		alertRepository.save(newAlert);
		saveLogAcknowledgedTaskCompletion(alertId, username, ackTimeMills);
		alertRepository.delete(alert.get());

		return Optional.of(newAlert);
	}

	// TODO : Task 및 유저 기능 추가 후 개선
	private void saveLogAcknowledgedTaskCompletion(String alertId, String username, long ackTimeMills) {
		try {
			// taskService.saveLogAcknowledgedTaskCompletion(alertId, "username", ackTimeMills);
		} catch (Exception e) {
			throw new RuntimeException("Error in save_log_acknowledged_task_completion " + e);
		}
	}

	/**
	 * originalId를 기준으로 alert를 조회한다. 존재하지 않을 경우 로그를 남기고 Optional.empty()를 반환한다.
	 */
	private Optional<Alert> getAlertByOriginalId(String originalId) {
		Optional<Alert> alert = alertRepository.findFirstByOriginalId(originalId);
		if (!alert.isPresent()) {
			log.error("Could not find alert with original ID {}", originalId);
		}
		return alert;
	}

	/**
	 * repository에 alert 단일 조회를 요청한다.
	 */
	@Override
	public Optional<Alert> getAlert(String alertId) {
		return alertRepository.findById(alertId);
	}
}
