package com.rmf.apiserverjava.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI openAPI() {
		Components components = new Components();
		Info info = apiInfo();
		return new OpenAPI().components(components).info(info);
	}

	private Info apiInfo() {
		return new Info()
			.title("Open-RMF API")
			.description("현대오토에버 로봇서비스 API 고도화 프로젝트 Open-RMF API");
	}
}
