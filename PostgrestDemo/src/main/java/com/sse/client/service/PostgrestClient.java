////package com.sse.client.service;
////
////
////import org.springframework.http.HttpEntity;
////import org.springframework.http.HttpHeaders;
////import org.springframework.http.MediaType;
////import org.springframework.http.ResponseEntity;
////import org.springframework.stereotype.Service;
////import org.springframework.web.client.RestTemplate;
////
////import java.util.HashMap;
////import java.util.Map;
////
////@Service
////public class PostgrestClient {
////
////    private final RestTemplate restTemplate = new RestTemplate();
////
////    
////    private final String postgrestUrl = "http://localhost:3000/your_table_name";
////
////    public ResponseEntity<String> insertTask(String task, boolean done, String due) {
////        HttpHeaders headers = new HttpHeaders();
////        headers.setContentType(MediaType.APPLICATION_JSON);
////
////        Map<String, Object> requestBody = new HashMap<>();
////        requestBody.put("task", task);
////        requestBody.put("done", done);
////        requestBody.put("due", due);
////
////        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
////
////        return restTemplate.postForEntity(postgrestUrl, entity, String.class);
////    }
////}
//
//package com.sse.client.service;
//
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Service
//public class PostgrestClient {
//
//    private final RestTemplate restTemplate = new RestTemplate();
//
//    // Use your real table name here
//    private final String postgrestUrl = "http://localhost:3000/todos";
//
//    public ResponseEntity<String> insertTask(String task, boolean done, String due) {
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        Map<String, Object> requestBody = new HashMap<>();
//        requestBody.put("task", task);
//        requestBody.put("done", done);
//        requestBody.put("due", due);
//
//        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
//
//        return restTemplate.postForEntity(postgrestUrl, entity, String.class);
//    }
//    
//    public ResponseEntity<String> getTasks() {
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        HttpEntity<Void> entity = new HttpEntity<>(headers);
//        return restTemplate.exchange(postgrestUrl, 
//                                     org.springframework.http.HttpMethod.GET, 
//                                     entity, 
//                                     String.class);
//    }
//}
