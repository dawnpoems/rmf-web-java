package com.rmf.apiserverjava;

import org.quartz.SchedulerException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.corundumstudio.socketio.SocketIOServer;

import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;

/**
 * ApiServerJavaApplication.
 */
@SpringBootApplication
@Slf4j
public class ApiServerJavaApplication {

	private static SocketIOServer nettyServer;

	/**
	 * main 분기를 시작하며 nettyServer를 시작
	 */
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(ApiServerJavaApplication.class, args);

		nettyServer = context.getBean(SocketIOServer.class);
		nettyServer.start();
	}

	/**
	 * 서버가 종료될 때 nettyServer를 종료
	 */
	@PreDestroy
	public void onExit() throws SchedulerException {
		log.info("SERVER SHUT DOWN");
		nettyServer.stop();
	}
}
