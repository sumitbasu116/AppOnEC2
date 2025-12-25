package com.sumitbasu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Greetings {

	@GetMapping("/hello")
	public String fetchGreeting() {
		return "Welcome to the Spring Boot App";
	}
	
}
