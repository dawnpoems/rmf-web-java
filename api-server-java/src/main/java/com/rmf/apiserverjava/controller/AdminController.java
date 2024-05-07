package com.rmf.apiserverjava.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.rmf.apiserverjava.dto.users.CreateUserReqDto;
import com.rmf.apiserverjava.dto.users.UserQueryRequestDto;
import com.rmf.apiserverjava.dto.users.UserRepDto;
import com.rmf.apiserverjava.entity.users.User;

public interface AdminController {

	public List<UserRepDto> getAllUsers(UserQueryRequestDto userQueryRequestDto, String orderBy);

	public ResponseEntity<User> createUser(CreateUserReqDto createUserReqDto);

	public ResponseEntity<Void> deleteUser(String userId);
}
