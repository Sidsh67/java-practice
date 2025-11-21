package com.etlt.workflow.model;

import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventMessage {

	private String message;
    private LocalTime timestamp;
    
    public EventMessage(String message) {
        this.message = message;
        this.timestamp = LocalTime.now();
    }
	
}
