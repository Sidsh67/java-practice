package com.sse.client.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.sse.client.service.EventConsumerService;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@RestController
public class EventConsumerController {

    @Autowired
    private EventConsumerService eventConsumerService;

    private static final String PRODUCER_URL = "http://localhost:8080/events";

    @GetMapping(path = "/consume-events", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter consumeProducerEvents() {
        SseEmitter emitter = new SseEmitter();

        new Thread(() -> {
            try {
                URL url = new URL(PRODUCER_URL);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setRequestProperty("Accept", "text/event-stream");

                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()))) {

                    String line;
                    while ((line = reader.readLine()) != null) {
                        if (line.startsWith("data:")) {
                            String eventData = line.substring(5).trim();
                            emitter.send(SseEmitter.event()
                                    .name("forwarded-event")
                                    .data("Received from Producer: " + eventData));
                        }
                    }
                }

                emitter.complete();
            } catch (Exception e) {
                emitter.completeWithError(e);
            }
        }).start();

        return emitter;
    }
}

//package com.sse.client.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.MediaType;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
//
//import com.sse.client.service.EventConsumerService;
//
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.net.HttpURLConnection;
//import java.net.URL;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//
//@RestController
//public class EventConsumerController {
//
//    @Autowired
//    private EventConsumerService eventConsumerService;
//
//    private static final String PRODUCER_URL = "http://localhost:8080/events";
//
//    @Autowired
//    private ExecutorService sseExecutor;
//
//    @GetMapping(path = "/consume-events", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
//    public SseEmitter consumeProducerEvents() {
//        // never time out (or specify a timeout in ms)
//        SseEmitter emitter = new SseEmitter(0L);
//
//        sseExecutor.submit(() -> {
//            HttpURLConnection connection = null;
//            try {
//                URL url = new URL(PRODUCER_URL);
//                connection = (HttpURLConnection) url.openConnection();
//                connection.setRequestMethod("GET");
//                connection.setRequestProperty("Accept", "text/event-stream");
//                connection.setConnectTimeout(5000); // 5 sec connect timeout
//                connection.setReadTimeout(0); // infinite read (for streaming)
//
//                try (BufferedReader reader = new BufferedReader(
//                        new InputStreamReader(connection.getInputStream()))) {
//
//                    String line;
//                    while ((line = reader.readLine()) != null) {
//                        // SSE sends event info lines like:
//                        // event: name
//                        // data: something
//                        // so we only react to "data:" lines
//                        if (line.startsWith("data:")) {
//                            String eventData = line.substring(5).trim();
//                            // Optionally, process or transform with eventConsumerService
//                            String processed = eventConsumerService.consumeEvents(eventData);
//
//                            emitter.send(SseEmitter.event()
//                                    .name("forwarded-event")
//                                    .data("Received from Producer: " + processed));
//                        }
//                    }
//                }
//
//                emitter.complete();
//
//            } catch (Exception e) {
//                emitter.completeWithError(e);
//            } finally {
//                if (connection != null) {
//                    connection.disconnect();
//                }
//            }
//        });
//
//        return emitter;
//    }
//}
//
