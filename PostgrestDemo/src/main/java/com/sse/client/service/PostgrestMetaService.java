//package com.sse.client.service;
//
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import java.util.Map;
// 
//@Service
//public class PostgrestMetaService {
// 
//    private final WebClient webClient;
// 
//    public PostgrestMetaService(WebClient.Builder builder) {
//        this.webClient = builder.baseUrl("http://localhost:3000").build();
//    }
// 
//    public Map<String, String> getAllEndpoints() {
//        return webClient.get()
//                .uri("/")
//                .retrieve()
//                .bodyToMono(Map.class)
//                .block();
//    }
//}