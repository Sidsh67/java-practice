////package com.sse.client.controller;
////
////
////import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
////
////import com.sse.client.service.PostgrestClient;
////
////@RestController
////@RequestMapping("/tasks")
////public class TaskController {
////
////    private final PostgrestClient postgrestClient;
////
////    public TaskController(PostgrestClient postgrestClient) {
////        this.postgrestClient = postgrestClient;
////    }
////
////    @PostMapping("/add")
////    public ResponseEntity<String> addTask(
////            @RequestParam String task,
////            @RequestParam boolean done,
////            @RequestParam String due) {
////
////        ResponseEntity<String> response = postgrestClient.insertTask(task, done, due);
////        return ResponseEntity.status(response.getStatusCode()).body(response.getBody());
////    }
////}
//
//package com.sse.client.controller;
//
//import com.sse.client.dto.TaskRequest;
//import com.sse.client.service.PostgrestClient;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/tasks")
//public class TaskController {
//
//    private final PostgrestClient postgrestClient;
//
//    public TaskController(PostgrestClient postgrestClient) {
//        this.postgrestClient = postgrestClient;
//    }
//
//    @PostMapping("/add")
//    public ResponseEntity<String> addTask(
//            @RequestParam String task,
//            @RequestParam boolean done,
//            @RequestParam String due) {
//
//        ResponseEntity<String> response = postgrestClient.insertTask(task, done, due);
//        return ResponseEntity.status(response.getStatusCode()).body(response.getBody());
//    }
//    
//    @GetMapping()
//    public ResponseEntity<String> getAllTasks() {
//        ResponseEntity<String> response = postgrestClient.getTasks();
//        return ResponseEntity.status(response.getStatusCode()).body(response.getBody());
//    }
//}
