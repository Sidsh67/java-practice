package com.sse.client;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sse.client.service.EventConsumerService;

@SpringBootApplication
public class RealTimeNotificationClientApplication{

//	   private final EventConsumerService consumerService;
//
//	    public RealTimeNotificationClientApplication(EventConsumerService consumerService) {
//		super();
//		this.consumerService = consumerService;
//	}
	
	public static void main(String[] args) {
		SpringApplication.run(RealTimeNotificationClientApplication.class, args);
		
	}

	

//	@Override
//    public void run(String... args) throws Exception {
//        System.out.println("Connecting to Producer SSE...");
//        consumerService.consumeEvents();
//    }

}
