package com.rmf.apiserverjava.service;

import java.util.List;

import com.rmf.apiserverjava.dto.page.PaginationDto;
import com.rmf.apiserverjava.dto.users.CreateUserReqDto;
import com.rmf.apiserverjava.dto.users.UserQueryRequestDto;
import com.rmf.apiserverjava.entity.users.User;

public interface UserService {

	public List<User> getAllUsers(UserQueryRequestDto userQueryRequestDto);

	public User createUser(CreateUserReqDto createUserReqDto);

	public void deleteUser(String userId);

	void saveUser(User user);
}
