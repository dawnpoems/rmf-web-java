package com.rmf.apiserverjava.service;

import java.util.List;
import java.util.Optional;

import com.rmf.apiserverjava.dto.users.ChangePwReqDto;
import com.rmf.apiserverjava.dto.users.CreateUserReqDto;
import com.rmf.apiserverjava.dto.users.UserQueryRequestDto;
import com.rmf.apiserverjava.entity.users.User;

public interface UserService {

	List<User> getAllUsers(UserQueryRequestDto userQueryRequestDto);

	Optional<User> getUser(String username);

	User createUser(CreateUserReqDto createUserReqDto);

	void deleteUser(String username);

	void changePassword(String username, ChangePwReqDto changePwReqDto);

	void changeEmail(String before, String newEmail);

	void emailVerification(User user, String code);

	void saveUser(User user);
}
