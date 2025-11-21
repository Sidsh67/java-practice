package com.etlt.workflow.service;

import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.etlt.workflow.model.EventMessage;

@Service
public class EventService {

	private AtomicInteger concurent=new AtomicInteger(1);
	
	public EventMessage message() {
		
		String mes="Event #"+concurent.getAndIncrement();
		return new EventMessage(mes);
	}
	
}
