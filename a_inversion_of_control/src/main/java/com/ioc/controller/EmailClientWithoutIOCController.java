package com.ioc.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ioc.service.EmailService;
import com.ioc.service.MessageService;

@RestController
@RequestMapping("/api/v1/without-ioc-email")
public class EmailClientWithoutIOCController {
	
	private MessageService messageService;
	
	public EmailClientWithoutIOCController() {  
		this.messageService=new EmailService(); // Dependency created within EmailClient
	}
	
	@GetMapping
	public String sendMessage() {
		return messageService.getMessage(); // Logic to send email 
	}
	
}
