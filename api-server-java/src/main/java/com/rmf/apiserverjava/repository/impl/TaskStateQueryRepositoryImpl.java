package com.rmf.apiserverjava.repository.impl;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.rmf.apiserverjava.dto.tasks.TaskStatesQueryDto;
import com.rmf.apiserverjava.dto.tasks.TaskStatesQueryRequestDto;
import com.rmf.apiserverjava.entity.tasks.QTaskState;
import com.rmf.apiserverjava.entity.tasks.TaskState;
import com.rmf.apiserverjava.repository.TaskStateQueryRepository;

import jakarta.persistence.EntityManager;

@Repository
@Transactional
public class TaskStateQueryRepositoryImpl implements TaskStateQueryRepository {

	private final JPAQueryFactory qf;

	public TaskStateQueryRepositoryImpl(EntityManager em) {
		this.qf = new JPAQueryFactory(em);
	}

	QTaskState qTaskState = QTaskState.taskState;

	/*
	* QueryDSL을 사용하여 taskStatesQueryDto에서 주어진 조건에 따라 TaskState 목록을 조회한다.
	* */
	@Override
	public List<TaskState> findAllTaskStateByQuery(TaskStatesQueryDto taskStatesQueryDto) {
		BooleanBuilder condition = new BooleanBuilder();
		if (taskStatesQueryDto.getTaskId() != null && !taskStatesQueryDto.getTaskId().isEmpty()) {
			condition.and(qTaskState.id.in(taskStatesQueryDto.getTaskId()));
		}

		if (taskStatesQueryDto.getCategory() != null && !taskStatesQueryDto.getCategory().isEmpty()) {
			condition.and(qTaskState.category.in(taskStatesQueryDto.getCategory()));
		}

		if (taskStatesQueryDto.getAssignedTo() != null && !taskStatesQueryDto.getAssignedTo().isEmpty()) {
			condition.and(qTaskState.assignedTo.in(taskStatesQueryDto.getAssignedTo()));
		}

		if (taskStatesQueryDto.getStartTimeBetween() != null) {
			Timestamp start = new Timestamp(taskStatesQueryDto.getStartTimeBetween().getStartTimeMillis());
			Timestamp end = new Timestamp(taskStatesQueryDto.getStartTimeBetween().getEndTimeMillis());
			condition.and(qTaskState.unixMillisStartTime.goe(start));
			condition.and(qTaskState.unixMillisStartTime.loe(end));
		}

		if (taskStatesQueryDto.getFinishTimeBetween() != null) {
			Timestamp start = new Timestamp(taskStatesQueryDto.getFinishTimeBetween().getStartTimeMillis());
			Timestamp end = new Timestamp(taskStatesQueryDto.getFinishTimeBetween().getEndTimeMillis());
			condition.and(qTaskState.unixMillisFinishTime.goe(start));
			condition.and(qTaskState.unixMillisFinishTime.loe(end));
		}

		if (taskStatesQueryDto.getStatus() != null && !taskStatesQueryDto.getStatus().isEmpty()) {
			condition.and(qTaskState.status.in(taskStatesQueryDto.getStatus()));
		}

		List<TaskState> taskStateList = qf.selectFrom(qTaskState)
										.where(condition)
										.fetch();
		return taskStateList;
	}
}
