//package com.sse.client.controller;
//
//import java.util.Map;
//
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.sse.client.service.PostgrestMetaService;
// 
//@RestController
//public class MetaController {
// 
//    private final PostgrestMetaService metaService;
// 
//    public MetaController(PostgrestMetaService metaService) {
//        this.metaService = metaService;
//    }
// 
//    @GetMapping("/api/postgrest/endpoints")
//    public Map<String, String> listAllPostgrestEndpoints() {
//        return metaService.getAllEndpoints();
//    }
//}