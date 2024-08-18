package com.gfg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DebuggingSpringBootApplication
{
	public static void main(String[] args)
	{
		System.out.println("in SpringBoot main method...!!!");
		SpringApplication.run(DebuggingSpringBootApplication.class, args);
	}
}
