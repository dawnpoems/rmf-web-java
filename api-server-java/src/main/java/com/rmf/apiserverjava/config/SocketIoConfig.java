package com.rmf.apiserverjava.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.corundumstudio.socketio.SocketIOServer;

/**
 * SocketIoConfig.
 */
@Configuration
public class SocketIoConfig {

	/**
	 * Tomcat 서버와 별도로 돌아가는 netty 서버를 생성
	 */
	@Bean
	public SocketIOServer socketIoServer() {
		com.corundumstudio.socketio.Configuration config = new com.corundumstudio.socketio.Configuration();
		config.setHostname("localhost");
		config.setPort(8081);
		return new SocketIOServer(config);
	}
}
