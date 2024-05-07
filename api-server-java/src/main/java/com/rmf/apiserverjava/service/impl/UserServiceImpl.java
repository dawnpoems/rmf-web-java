package com.rmf.apiserverjava.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.repository.UserRepository;
import com.rmf.apiserverjava.service.UserService;

import lombok.RequiredArgsConstructor;

/**
 * UserServiceImpl.
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	private final UserRepository userRepository;

	@Override
	@Transactional
	public void saveUser(User user) {
		userRepository.save(user);
	}

}
