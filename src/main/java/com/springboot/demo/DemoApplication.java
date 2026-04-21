package com.springboot.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	private final GreetingService greetingService;

 DemoApplication(GreetingService greetingService) {
  this.greetingService = greetingService;
 }

 public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	// ============== Afficher Hello World directement depuis main ==============
	// @Bean
	// public CommandLineRunner run() {
	// 	return args -> {
	// 		System.out.println("Hello World!");
	// 	};
	// }

	// ============== Afficher Hello World directement depuis la class concernée ==============
	@Bean
	public CommandLineRunner run(GreetingService greetingService) {
		return args -> {
			greetingService.sayHello();
		};
	}
}
