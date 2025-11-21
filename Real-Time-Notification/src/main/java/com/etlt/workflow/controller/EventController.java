package com.etlt.workflow.controller;

import java.util.concurrent.ExecutorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.etlt.workflow.model.EventMessage;
import com.etlt.workflow.service.EventService;

@RestController
public class EventController {

	@Autowired
	 private EventService eventService;
	
	
//		 @GetMapping(path = "/events", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
//		    public SseEmitter streamEvents() {
//		        SseEmitter emitter = new SseEmitter();
//		       
//		        new Thread(() -> {
//		            try {
//		                for (long i =  0; i < 200; i++) {
//		                    EventMessage event = eventService.message();
//		                    emitter.send(SseEmitter.event()
//		                            .name("event-message")
//		                            .data(event.getMessage() + " at " + event.getTimestamp()));
//		                    Thread.sleep(2000);
//		                    int x =0;
//		                    System.out.println(x++);
//
//		                }
//		                emitter.complete();
//		            } catch (Exception e) {
//		                emitter.completeWithError(e);
//		            }
//		        }).start();
//
//		        return emitter;
//		    }
	

	    @Autowired
	    private ExecutorService eventExecutorService;

	    @GetMapping(path = "/events", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
	    public SseEmitter streamEvents() {
	        SseEmitter emitter = new SseEmitter();

	        eventExecutorService.submit(() -> {
	            try {
	                for (long i = 0; i < 200; i++) {
	                    EventMessage event = eventService.message();
	                    emitter.send(SseEmitter.event()
	                            .name("event-message")
	                            .data(event.getMessage() + " at " + event.getTimestamp()));
	                    Thread.sleep(2000);
	                }
	                emitter.complete();
	            } catch (Exception e) {
	                emitter.completeWithError(e);
	            }
	        });

	        return emitter;
	    }
	
	}

