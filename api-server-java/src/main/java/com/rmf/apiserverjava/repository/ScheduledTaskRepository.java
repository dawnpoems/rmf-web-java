package com.rmf.apiserverjava.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rmf.apiserverjava.entity.scheduledtasks.ScheduledTask;

@Repository
public interface ScheduledTaskRepository extends JpaRepository<ScheduledTask, Integer>, ScheduledTaskRepositoryCustom {
}
