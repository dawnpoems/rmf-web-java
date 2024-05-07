package com.rmf.apiserverjava.controller.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rmf.apiserverjava.controller.AdminController;
import com.rmf.apiserverjava.dto.users.CreateUserReqDto;
import com.rmf.apiserverjava.dto.users.UserQueryRequestDto;
import com.rmf.apiserverjava.dto.users.UserRepDto;
import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.global.exception.hadler.GlobalExceptionHandlerAdvice;
import com.rmf.apiserverjava.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;

@Controller
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminControllerImpl implements AdminController {

	private final UserService userService;

	@Override
	@Operation(summary = "Get User list", description = "유저 목록을 조회합니다.")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "유저 목록 조회 성공"),
	})
	@GetMapping("/users")
	public List<UserRepDto> getAllUsers(UserQueryRequestDto userQueryRequestDto,
		@RequestParam(name = "order_by", required = false) String orderBy) {
		userQueryRequestDto.setOrderBy(orderBy);
		List<User> allUsers = userService.getAllUsers(userQueryRequestDto);
		List<UserRepDto> userRepDtoList = allUsers.stream()
			.map(UserRepDto.MapStruct.INSTANCE::toDto)
			.collect(Collectors.toList());
		return userRepDtoList;
	}

	@Override
	@Operation(summary = "Post User", description = "새로운 User를 생성합니다")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "USER 생성 성공"),
		@ApiResponse(responseCode = "400", description = "아이디 중복 등의 이유로 USER 생성 실패",
			content = @Content(schema = @Schema(implementation = GlobalExceptionHandlerAdvice.ErrorResponse.class)))
	})
	@PostMapping("/users")
	public ResponseEntity<User> createUser(@RequestBody CreateUserReqDto createUserReqDto) {
		return ResponseEntity.created(null).body(userService.createUser(createUserReqDto));
	}

	@Override
	@Operation(summary = "Delete User", description = "해당 유저를 삭제합니다.")
	@ApiResponses({
		@ApiResponse(responseCode = "204", description = "유저 삭제 성공"),
		@ApiResponse(responseCode = "404", description = "존재하지 않는 유저",
			content = @Content(schema = @Schema(implementation = GlobalExceptionHandlerAdvice.ErrorResponse.class)))
	})
	@DeleteMapping("/users/{userId}")
	public ResponseEntity<Void> deleteUser(@PathVariable String userId) {
		userService.deleteUser(userId);
		return ResponseEntity.noContent().build();
	}
}
