package com.rmf.apiserverjava.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.rmf.apiserverjava.dto.jwt.JwtUserInfoDto;
import com.rmf.apiserverjava.dto.users.ChangePwReqDto;
import com.rmf.apiserverjava.dto.users.UserResponseDto;

import jakarta.servlet.http.HttpServletRequest;

public interface UserController {

	UserResponseDto getMyInfo(JwtUserInfoDto jwtUserInfoDto);

	ResponseEntity<Void>  changeMyPassword(JwtUserInfoDto jwtUserInfoDto, ChangePwReqDto changePwReqDto);

	ResponseEntity<Void>  changeMyEmail(String before, String after);
}
