package com.sse.client.service;

import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

@Service
public class EventConsumerService {

    private static final String PRODUCER_URL = "http://localhost:8080/events";

    public void consumeEvents() {
        try {
            URL url = new URL(PRODUCER_URL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "text/event-stream");

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()))) {

                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.isEmpty() && line.startsWith("data:")) {
                        System.out.println("Received: " + line.substring(5).trim());
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
//    public String consumeEvents(String data) {
//        StringBuilder events = new StringBuilder();
//
//        try {
//            URL url = new URL(PRODUCER_URL);
//            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//            connection.setRequestMethod("GET");
//            connection.setRequestProperty("Accept", "text/event-stream");
//
//            try (BufferedReader reader = new BufferedReader(
//                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
//
//                String line;
//                while ((line = reader.readLine()) != null) {
//                    if (!line.isEmpty() && line.startsWith("data:")) {
//                        String eventData = line.substring(5).trim();
//                        System.out.println("Received: " + eventData);
//                        events.append(eventData).append("\n");
//                    }
//                }
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return events.toString();
//    }

}
