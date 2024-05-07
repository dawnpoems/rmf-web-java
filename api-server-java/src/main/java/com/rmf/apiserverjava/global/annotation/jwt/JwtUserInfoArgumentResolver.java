package com.rmf.apiserverjava.global.annotation.jwt;

import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import com.rmf.apiserverjava.dto.jwt.JwtUserInfoDto;
import com.rmf.apiserverjava.global.utils.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

/**
 * JwtUserInfoArgumentResolver.
 *
 * <p>
 *     JwtUserInfo 어노테이션을 사용한 파라미터를 해석하는 Resolver. Access Token에 담긴 사용자 정보를 반환한다.
 * </p>
 */
@RequiredArgsConstructor
public class JwtUserInfoArgumentResolver implements HandlerMethodArgumentResolver {
	private final JwtUtil jwtUtil;

	@Override
	public boolean supportsParameter(MethodParameter parameter) {
		boolean hasAnnotation = parameter.hasParameterAnnotation(JwtUserInfo.class);
		boolean hasDtoType = JwtUserInfoDto.class.isAssignableFrom(parameter.getParameterType());
		return hasAnnotation && hasDtoType;
	}

	@Override
	public Object resolveArgument(MethodParameter parameter, ModelAndViewContainer mavContainer,
		NativeWebRequest webRequest, WebDataBinderFactory binderFactory) {
		HttpServletRequest request = (HttpServletRequest)webRequest.getNativeRequest();
		String accessToken = jwtUtil.getAccessTokenFromCookies(request.getCookies());
		String username = jwtUtil.getUsername(accessToken);
		JwtUserInfoDto jwtUserInfoDto = JwtUserInfoDto.builder().username(username).build();
		return jwtUserInfoDto;
	}
}
