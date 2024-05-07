package com.rmf.apiserverjava.dto.users;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import com.rmf.apiserverjava.entity.users.Email;
import com.rmf.apiserverjava.entity.users.User;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserRepDto {

	private String username;
	private String email;
	private boolean isAdmin;

	@Mapper
	public interface MapStruct {
		UserRepDto.MapStruct INSTANCE = Mappers.getMapper(UserRepDto.MapStruct.class);


		@Mapping(source = "email", target = "email", qualifiedByName = "emailToEmailName")
		UserRepDto toDto(User user);

		@Named("emailToEmailName")
		default String emailToEmailName(Email email) {
			return email.getEmail();
		}
	}
}
