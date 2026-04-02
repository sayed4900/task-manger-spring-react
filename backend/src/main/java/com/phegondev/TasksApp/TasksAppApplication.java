package com.phegondev.TasksApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class TasksAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(TasksAppApplication.class, args);
	}

}
