package com.rmf.apiserverjava.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.rmf.apiserverjava.dto.users.CreateUserReqDto;
import com.rmf.apiserverjava.dto.users.UserQueryRequestDto;
import com.rmf.apiserverjava.dto.users.UserResponseDto;

public interface AdminController {

	List<String> getAllUsers(UserQueryRequestDto userQueryRequestDto, Boolean isAdmin, String orderBy);

	UserResponseDto getUser(String username);

	ResponseEntity<UserResponseDto> createUser(CreateUserReqDto createUserReqDto);

	ResponseEntity<Void> deleteUser(String username);

	List<String> getUserRoles();
}
