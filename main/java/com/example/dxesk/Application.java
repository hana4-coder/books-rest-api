package com.example.dxesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.InputStream;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		InputStream inputStream = Application.class.getClassLoader().getResourceAsStream("sample.json");
		if (inputStream == null) {
			System.err.println("Error: sample.json file not found in resources.");
			return;
		}
		SpringApplication.run(Application.class, args);
	}
	}