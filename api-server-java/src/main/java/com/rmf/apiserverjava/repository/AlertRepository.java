package com.rmf.apiserverjava.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rmf.apiserverjava.entity.alerts.Alert;

/**
 * AlertRepository.
 *
 * <p>
 *
 * </p>
 */
public interface AlertRepository extends JpaRepository<Alert, String> {
}
