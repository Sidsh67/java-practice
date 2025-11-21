package com.sse.client.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sse.client.entity.TableRequest;
import com.sse.client.service.PostgrestProxyService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api")
public class PostgrestProxyController {

    @Autowired
    private PostgrestProxyService service;

    @RequestMapping("/**")
    public ResponseEntity<String> proxy(
            HttpServletRequest request,
            @RequestBody(required = false) String body,
            @RequestHeader HttpHeaders headers) {

        HttpMethod method;
        try {
            method = HttpMethod.valueOf(request.getMethod());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(405).body("{\"error\":\"Method not allowed\"}");
        }

        return service.proxyRequest(request.getRequestURI(), request.getQueryString(), method, headers, body);
    }

    @PostMapping("/reload-schema")
    public ResponseEntity<Map<String, String>> reloadSchema() {
        return ResponseEntity.ok(service.reloadSchema());
    }

    @PostMapping("/start")
    public ResponseEntity<Map<String, String>> startPostgrest() {
        return ResponseEntity.ok(service.startPostgrest());
    }

    @PostMapping("/stop")
    public ResponseEntity<Map<String, String>> stopPostgrest() {
        return ResponseEntity.ok(service.stopPostgrest());
    }

    @GetMapping("/check")
    public ResponseEntity<Map<String, String>> checkPostgrest() {
        return ResponseEntity.ok(service.checkPostgrest());
    }

    @PostMapping("/created")
    public ResponseEntity<Map<String, String>> createTable(
            @RequestBody TableRequest request,
            @RequestParam(defaultValue = "api") String schema) {
        return ResponseEntity.ok(service.createTable(request, schema));
    }
}
