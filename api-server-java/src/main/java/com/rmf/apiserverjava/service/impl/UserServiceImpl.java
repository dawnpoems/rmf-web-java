package com.rmf.apiserverjava.service.impl;

import java.security.SecureRandom;
import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rmf.apiserverjava.dto.page.PaginationDto;
import com.rmf.apiserverjava.dto.users.CreateUserReqDto;
import com.rmf.apiserverjava.dto.users.UserQueryRequestDto;
import com.rmf.apiserverjava.entity.users.Email;
import com.rmf.apiserverjava.entity.users.User;
import com.rmf.apiserverjava.global.exception.custom.InvalidClientArgumentException;
import com.rmf.apiserverjava.global.exception.custom.NotFoundException;
import com.rmf.apiserverjava.repository.EmailRepository;
import com.rmf.apiserverjava.repository.UserQueryRepository;
import com.rmf.apiserverjava.repository.UserRepository;
import com.rmf.apiserverjava.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	private final UserQueryRepository userQueryRepository;

	private final EmailRepository emailRepository;

	private final BCryptPasswordEncoder bCryptPasswordEncoder;

	public static final String ID_EXIST_ERROR_MSG = "ID already exists.";
	public static final String EMAIL_EXIST_ERROR_MSG = "Email already exists.";

	public static final String ID_NOT_FOUND = "ID %s not found";

	@Override
	public List<User> getAllUsers(UserQueryRequestDto userQueryRequestDto) {
		PaginationDto paginationDto = PaginationDto.builder()
			.limit(userQueryRequestDto.getLimit())
			.offset(userQueryRequestDto.getOffset())
			.orderBy(userQueryRequestDto.getOrderBy())
			.build();
		return userQueryRepository.findAllUserByQuery(paginationDto);
	}

	public boolean sendEmail(String email, String password) {
		//TODO: 테스트코드 작성 후 실제 메일 보내기로 변경.
		return true;
	}

	private String generatePassword() {
		int length = 10;

		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
			+ "abcdefghijklmnopqrstuvwxyz"
			+ "0123456789!@#$%";
		SecureRandom random = new SecureRandom();
		StringBuilder password = new StringBuilder(length);

		for (int i = 0; i < length; i++) {
			int index = random.nextInt(characters.length());
			password.append(characters.charAt(index));
		}
		return password.toString();
	}

	@Override
	public User createUser(CreateUserReqDto createUserReqDto) {
		if (userRepository.existsById(createUserReqDto.getId())) {
			throw new InvalidClientArgumentException(ID_EXIST_ERROR_MSG);
		}
		if (emailRepository.existsByEmail(createUserReqDto.getEmail())) {
			throw new InvalidClientArgumentException(EMAIL_EXIST_ERROR_MSG);
		}
		Email email = Email.builder()
			.email(createUserReqDto.getEmail())
			.isVerified(true)
			.build();
		String password = generatePassword();
		User user = User.builder()
			.username(createUserReqDto.getId())
			.isAdmin(createUserReqDto.isAdmin())
			.password(bCryptPasswordEncoder.encode(password))
			.email(email)
			.build();
		emailRepository.save(email);
		User saved = userRepository.save(user);
		//TODO: 다른 스레드로 실행
		sendEmail(createUserReqDto.getEmail(), password);
		return saved;
	}

	@Override
	public void deleteUser(String userId) {
		User user = userRepository.findById(userId).orElseThrow(()
			-> new NotFoundException(String.format(ID_NOT_FOUND, userId)));
		userRepository.delete(user);
	}

	@Override
	@Transactional
	public void saveUser(User user) {
		userRepository.save(user);
	}
}
