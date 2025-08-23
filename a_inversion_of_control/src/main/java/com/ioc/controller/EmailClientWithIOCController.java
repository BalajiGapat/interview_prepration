package com.ioc.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ioc.service.MessageService;

@RestController
@RequestMapping("/api/v1/with-ioc-email")
public class EmailClientWithIOCController {
	 
	private final MessageService messageService;
	
	public EmailClientWithIOCController(/* @Qualifier("emailService") */ MessageService messageService) {  
		this.messageService=messageService; // Dependency created within EmailClient
	}
	
	@GetMapping
	public String sendMessage() {
		return messageService.getMessage(); // Logic to send email 
	}
	
}
