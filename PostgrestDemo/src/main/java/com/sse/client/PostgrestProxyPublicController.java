package com.sse.client;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/public")
public class PostgrestProxyPublicController {

    @Autowired
    private RestTemplate restTemplate;

    @RequestMapping("/**")
    public ResponseEntity<String> proxy(HttpServletRequest request,
                                        @RequestBody(required = false) String body,
                                        @RequestHeader HttpHeaders headers) {

        // Resolve HTTP method safely
        HttpMethod method;
        try {
            method = HttpMethod.valueOf(request.getMethod());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
                    .body("{\"error\":\"Method not allowed\"}");
        }

        // Only allow GET, POST, PUT, DELETE, PATCH
        if (!(method == HttpMethod.GET || method == HttpMethod.POST ||
              method == HttpMethod.PUT || method == HttpMethod.DELETE ||
              method == HttpMethod.PATCH)) {
            return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
                    .body("{\"error\":\"Method not allowed\"}");
        }

        try {
            String baseUrl = "http://localhost:3000";
            String path = request.getRequestURI().replaceFirst("/public", "");
            String query = (request.getQueryString() != null ? "?" + request.getQueryString() : "");
            String targetUrl = baseUrl + path + query;

            HttpEntity<String> httpEntity = new HttpEntity<>(body, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    targetUrl,
                    method,
                    httpEntity,
                    String.class
            );

            // Handle success responses
//            if (response.getStatusCode().is2xxSuccessful()) {
//                switch (method) {
//                    case GET:
//                        return ResponseEntity.ok("{\"data\":" + response.getBody() + "}");
//                    case POST:
//                        return ResponseEntity.ok("{\"message\":\"Resource created successfully\"}");
//                    case PUT:
//                        return ResponseEntity.ok("{\"message\":\"Resource updated successfully\"}");
//                    case PATCH:
//                        return ResponseEntity.ok("{\"message\":\"Resource updated successfully\"}");
//                    case DELETE:
//                        return ResponseEntity.ok("{\"message\":\"Resource deleted successfully\"}");
//                    default:
//                        break;
//                }
//            }

            // If not 2xx, forward PostgREST response as is
            return ResponseEntity.status(response.getStatusCode())
                    .headers(response.getHeaders())
                    .body(response.getBody());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    
    @GetMapping("/restart-postgrest")
    public ResponseEntity<String> restartPostgrest() {
        try {
            // Stop PostgREST
            Runtime.getRuntime().exec("taskkill /F /IM postgrest.exe").waitFor();

            // Start PostgREST again
            String postgrestPath = "C:\\PostgRest\\postgrest.exe";
            String configPath = "C:\\PostgRest\\postgrest.conf";
            Runtime.getRuntime().exec(new String[]{postgrestPath, configPath});

            return ResponseEntity.ok("{\"message\":\"PostgREST restarted successfully\"}");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    

}


