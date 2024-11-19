package com.rak;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.rak.service.EmployeeService;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import lombok.RequiredArgsConstructor;

@SpringBootApplication
@RequiredArgsConstructor
@EnableScheduling
@EnableAsync // Enables asynchronous processing
@OpenAPIDefinition(info = @Info(title = "LMS APIs", version = "1.1.1", description = "Leave Managment App"))
public class EmpLeaveManagmentApplication // implements CommandLineRunner
{
	private final EmployeeService employeeService;
	
	public static void main(String[] args) 
	{
		SpringApplication.run(EmpLeaveManagmentApplication.class, args);
	}

//	@Override
//	public void run(String... args) throws Exception 
//	{
//		RegistrationRequest registrationRequest1=new RegistrationRequest("balaji", "gapat", "gapatbalaji2901@gmail.com");
//		employeeService.registerEmployee(registrationRequest1);
//		
//		RegistrationRequest registrationRequest2=new RegistrationRequest("sachin", "bharate", "gapatbalaji1896@gmail.com");
//		employeeService.registerEmployee(registrationRequest2);
//	}
	
	
}
