package com.aspectjump.programming.examples.program6.lombok;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LombokExample {

	public static void main(String[] args) {
		SpringApplication.run(LombokExample.class, args);
		//Lombok Tutorial: Before and After Examples
		//This tutorial demonstrates how Lombok 
		//reduces boilerplate code by comparing 
		//traditional Java code
		//with Lombok-enhanced versions
		
		var user = new User();
		user.setFirstName("Aspect");
		user.setLastName("Jump");
		user.setEmail("aspectjump@gmail.com");
		
		System.out.println(user.getFirstName());
		System.out.println(user.getLastName());
		System.out.println(user.getEmail());
	}

}
