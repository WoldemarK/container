package org.example.container;

import org.springframework.boot.SpringApplication;

public class TestContainerApplication {

	public static void main(String[] args) {
		SpringApplication.from(ContainerApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
