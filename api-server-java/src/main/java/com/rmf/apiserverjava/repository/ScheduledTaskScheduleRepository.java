package com.rmf.apiserverjava.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTaskSchedule;

@Repository
public interface ScheduledTaskScheduleRepository extends JpaRepository<ScheduledTaskSchedule, Integer> {
}
