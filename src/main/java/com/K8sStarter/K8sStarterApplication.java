package com.K8sStarter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class K8sStarterApplication {
	
	@GetMapping("/message")
	public String message() {
		return "K8s deployed succesfully..!!";
	}

	public static void main(String[] args) {
		SpringApplication.run(K8sStarterApplication.class, args);
	}

}
