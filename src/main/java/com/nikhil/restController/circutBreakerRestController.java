package com.nikhil.restController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class circutBreakerRestController {
	
	@GetMapping("/data")
	@CircuitBreaker(fallbackMethod = "fallbackData",name="Nikhil")
	public String getData() {
		System.out.println("Redis Method Called");
		int i = 10/0;
		return "Redis data send to Your Mail";
	}
	
	public String fallbackData(Throwable t) {
		System.out.println("DB Method Called");
		return "DB data Send to Your Mail";
		
		
	}

}
