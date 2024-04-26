package com.rmf.apiserverjava.controller;

import org.springframework.http.ResponseEntity;

import com.rmf.apiserverjava.rmfapi.tasks.TaskRequestApi;

/**
 * Task와 관련된 REST API 엔드포인트를 정의한다.
 * */
public interface TaskRestController {

	/*
	 * TaskId를 기준으로 TaskRequest를 조회한다.
	 * */
	ResponseEntity<TaskRequestApi> getTaskRequest(String taskId);

	// /*
	// * TaskId와 쿼리파라미터를 기준으로 TaskState를 조회한다.
	// * */
	// List<TaskState> queryTaskState(String taskId);
	//
	// /*
	// * TaskId와 쿼리파라미터를 기준으로 TaskState를 조회한다.
	// * */
	// ResponseEntity<TaskState> getTaskState(String taskId);
	//
	// /*
	// * TaskId와 쿼리파라미터의 시간을 기준으로 TaskEventLog를 조회한다.
	// * */
	// ResponseEntity<TaskEventLog> getTaskLog(String taskId);
}
