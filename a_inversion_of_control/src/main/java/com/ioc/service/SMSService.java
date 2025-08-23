package com.ioc.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class SMSService implements MessageService{

	@Override 
	public String getMessage() {
		return "SMS Service";
	}

}
