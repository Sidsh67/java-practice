
package com.sse.client;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sse.client.entity.TableRequest;

import jakarta.servlet.http.HttpServletRequest;



//@RestController
//@RequestMapping("/api")
public class PostgrestProxyController {



	@Autowired
	private RestTemplate restTemplate;

	private final ObjectMapper objectMapper = new ObjectMapper();


	@Autowired
	private DataSource dataSource;
//	
//	@RequestMapping("/**")
////	@RequestMapping(value = "/{path:^(?!reload-schema$).*$}/**", method = {
////	        RequestMethod.GET, RequestMethod.POST,
////	        RequestMethod.PUT, RequestMethod.PATCH,
////	        RequestMethod.DELETE})
//	public ResponseEntity<String> proxy(@PathVariable(required = false) String path1 ,HttpServletRequest request, @RequestBody(required = false) String body,
//			@RequestHeader HttpHeaders headers) {
//		HttpMethod method;
//		try {
//			// Use valueOf to avoid HttpMethod.resolve issues
//			method = HttpMethod.valueOf(request.getMethod());
//		} catch (IllegalArgumentException e) {
//			return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body("{\"error\":\"Method not allowed\"}");
//		}
//		System.out.println("method  " + method);
//		try {
//			// Construct target PostgREST URL
//			String baseUrl = "http://localhost:3000";
//			String path = request.getRequestURI().replaceFirst("/api", "");
//			String query = request.getQueryString() != null ? "?" + request.getQueryString() : "";
//			String targetUrl = baseUrl + path + query;
//
//			// Forward headers but remove Content-Length
//			HttpHeaders forwardedHeaders = new HttpHeaders();
//			headers.forEach((k, v) -> {
//				if (!k.equalsIgnoreCase(HttpHeaders.CONTENT_LENGTH)) {
//					forwardedHeaders.put(k, v);
//				}
//			});
//			
//			System.out.println("path   "+path);
//			System.out.println("forwardHeader  "+ forwardedHeaders);
//
//			// Forward body as-is
//			HttpEntity<String> httpEntity = new HttpEntity<>(body, forwardedHeaders);
//
//			System.out.println("httpEntity   "+httpEntity);
//			// Send request to PostgREST
//			ResponseEntity<String> response = restTemplate.exchange(targetUrl, method, httpEntity, String.class);
//
//			System.out.println("request  "+ request);
//			System.out.println("response   "+response);
//			// Return PostgREST response to client
//			return ResponseEntity.status(response.getStatusCode()).headers(response.getHeaders())
//					.body(response.getBody());
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//					.body("{\"error\":\"" + e.getMessage() + "\"}");
//		}
//	}


//	@GetMapping("/reload-schema")
//	public ResponseEntity<String> reloadSchema() {
//		try (Connection conn = dataSource.getConnection(); Statement stmt = conn.createStatement()) {
//			stmt.execute("NOTIFY pgrst, 'reload schema';");
//			return ResponseEntity.ok("{\"message\":\"Schema reload triggered\"}");
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//					.body("{\"error\":\"" + e.getMessage() + "\"}");
//		}
//	}


	@RequestMapping("/**")
	public ResponseEntity<String> proxy(
	        @PathVariable(required = false) String path1,
	        HttpServletRequest request,
	        @RequestBody(required = false) String body,
	        @RequestHeader HttpHeaders headers) {

	    HttpMethod method;
	    try {
	        method = HttpMethod.valueOf(request.getMethod());
	    } catch (IllegalArgumentException e) {
	        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
	                .body("{\"error\":\"Method not allowed\"}");
	    }

	    try {
	        // Construct target PostgREST URL
	        String baseUrl = "http://localhost:3000";
	        String path = request.getRequestURI().replaceFirst("/api", "");
	        String query = request.getQueryString() != null ? "?" + request.getQueryString() : "";
	        String targetUrl = baseUrl + path + query;

	        // Forward headers but remove Content-Length
	        HttpHeaders forwardedHeaders = new HttpHeaders();
	        headers.forEach((k, v) -> {
	            if (!k.equalsIgnoreCase(HttpHeaders.CONTENT_LENGTH)) {
	                forwardedHeaders.put(k, v);
	            }
	        });

	        // For write operations, ask PostgREST to return data
	        if (method == HttpMethod.POST || method == HttpMethod.PUT || method == HttpMethod.PATCH || method == HttpMethod.DELETE) {
	            forwardedHeaders.add("Prefer", "return=representation");
	        }

	        HttpEntity<String> httpEntity = new HttpEntity<>(body, forwardedHeaders);

	        ResponseEntity<String> response = restTemplate.exchange(targetUrl, method, httpEntity, String.class);

	        // Handle success
	        if (response.getStatusCode().is2xxSuccessful()) {
	            String responseBody = response.getBody();

	            if (responseBody == null || responseBody.isBlank()) {
	                // If PostgREST didn't return data
	                return ResponseEntity.ok("{\"message\":\"" + method.name() + " request successful\"}");
	            }

	            // Return the PostgREST response body (with custom message optional)
	            return ResponseEntity.ok(responseBody);
	        }

	        // Otherwise, return whatever PostgREST gave
	        return ResponseEntity.status(response.getStatusCode())
	                .headers(response.getHeaders())
	                .body(response.getBody());

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("{\"error\":\"" + e.getMessage() + "\"}");
	    }
	}


	
	@PostMapping("/reload-schema")
	public ResponseEntity<Map<String, String>> reloadSchema() {
	    String sql = "NOTIFY pgrst, 'reload schema';";
	    try (Connection conn = dataSource.getConnection();
	         Statement stmt = conn.createStatement()) {

	        stmt.execute(sql);
	        conn.commit();
	        Map<String, String> response = new HashMap<>();
	        response.put("message", "Schema reload triggered");
	        return ResponseEntity.ok(response);

	    } catch (SQLException e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", e.getMessage());
	        e.printStackTrace();
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	    }
	}
	
	
	
	  private Process postgrestProcess; // store running process

	    private static final String EXE_PATH = "C:\\PostgRest\\postgrest.exe";
	    private static final String CONF_PATH = "C:\\PostgRest\\postgrest.conf";
	    private static final int POSTGREST_PORT = 3000;

	    // ✅ Start PostgREST
	    @PostMapping("/start")
	    public ResponseEntity<Map<String, String>> startPostgrest() {
	        Map<String, String> response = new HashMap<>();

	        try {
	            if (isPortOpen("localhost", POSTGREST_PORT, 1000)) {
	                response.put("message", "PostgREST is already running on port " + POSTGREST_PORT);
	                return ResponseEntity.ok(response);
	            }

	            File exeFile = new File(EXE_PATH);
	            File confFile = new File(CONF_PATH);

	            if (!exeFile.exists() || !confFile.exists()) {
	                response.put("error", "PostgREST executable or config not found");
	                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	            }

	            ProcessBuilder pb = new ProcessBuilder(EXE_PATH, CONF_PATH);
	            pb.redirectErrorStream(true);
	            pb.redirectOutput(ProcessBuilder.Redirect.INHERIT); // show logs in console

	            postgrestProcess = pb.start();

	            // Wait a few seconds for PostgREST to initialize
	            Thread.sleep(3000);

	            if (isPortOpen("localhost", POSTGREST_PORT, 1000)) {
	                response.put("message", "PostgREST server started successfully");
	                return ResponseEntity.ok(response);
	            } else {
	                response.put("error", "PostgREST process started but not responding on port " + POSTGREST_PORT);
	                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	            response.put("error", e.getMessage());
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	        }
	    }

	    // ✅ Stop PostgREST
	    @PostMapping("/stop")
	    public ResponseEntity<Map<String, String>> stopPostgrest() {
	        Map<String, String> response = new HashMap<>();
	        try {
	            if (postgrestProcess != null && postgrestProcess.isAlive()) {
	                postgrestProcess.destroy();
	                response.put("message", "PostgREST stopped successfully");
	            } else {
	                response.put("message", "PostgREST is not running");
	            }
	            return ResponseEntity.ok(response);
	        } catch (Exception e) {
	            e.printStackTrace();
	            response.put("error", e.getMessage());
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	        }
	    }

	    // ✅ Check PostgREST status
	    @GetMapping("/check")
	    public ResponseEntity<Map<String, String>> checkPostgrest() {
	        Map<String, String> response = new HashMap<>();
	        try {
	            if (isPortOpen("localhost", POSTGREST_PORT, 1000)) {
	                // Optional: make an HTTP request to verify PostgREST actually responds
	                try {
	                    URL url = new URL("http://localhost:" + POSTGREST_PORT + "/");
	                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	                    connection.setConnectTimeout(1000);
	                    connection.setReadTimeout(1000);
	                    connection.setRequestMethod("GET");

	                    int code = connection.getResponseCode();
	                    response.put("status", "running");
	                    response.put("httpStatus", String.valueOf(code));
	                    response.put("message", "PostgREST is responding on port " + POSTGREST_PORT);
	                } catch (IOException e) {
	                    response.put("status", "running (no response)");
	                    response.put("message", "Port is open but PostgREST didn’t respond properly");
	                }
	            } else {
	                response.put("status", "stopped");
	                response.put("message", "PostgREST is not running");
	            }
	            return ResponseEntity.ok(response);
	        } catch (Exception e) {
	            e.printStackTrace();
	            response.put("error", e.getMessage());
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	        }
	    }

	    // 🔍 Helper: Check if port is open
	    private boolean isPortOpen(String host, int port, int timeoutMs) {
	        try (Socket socket = new Socket()) {
	            socket.connect(new InetSocketAddress(host, port), timeoutMs);
	            return true;
	        } catch (IOException e) {
	            return false;
	        }
	    }

	    @PostMapping("/create-table")
	    public ResponseEntity<Map<String, String>> createTable1(
	            @RequestBody Map<String, Object> request,
	            @RequestParam(defaultValue = "api") String schema) {

	        String tableName = (String) request.get("tableName");
	        Map<String, String> columns = (Map<String, String>) request.get("columns");

	        if (tableName == null || columns == null || columns.isEmpty()) {
	            return ResponseEntity.badRequest().body(Map.of("error", "tableName and columns are required"));
	        }

	        // Build SQL with schema
	        StringBuilder sql = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
	        sql.append("\"").append(schema).append("\".")
	           .append("\"").append(tableName).append("\"").append(" (");

	        columns.forEach((col, type) -> sql.append("\"").append(col).append("\" ").append(type).append(", "));
	        sql.setLength(sql.length() - 2); // Remove last comma
	        sql.append(");");

	        try (Connection conn = dataSource.getConnection();
	             Statement stmt = conn.createStatement()) {

	            stmt.execute(sql.toString());

	            // Restart PostgREST
	            Map<String, String> postgrestResponse = restartPostgrest();

	            Map<String, String> response = new HashMap<>();
	            response.put("message", "Table '" + schema + "." + tableName + "' created successfully");
	            response.putAll(postgrestResponse);
	            return ResponseEntity.ok(response);

	        } catch (Exception e) {
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body(Map.of("error", e.getMessage()));
	        }
	    }


	    private Map<String, String> restartPostgrest() {
	        Map<String, String> response = new HashMap<>();
	        try {
	            // Stop if running
	            if (postgrestProcess != null && postgrestProcess.isAlive()) {
	                postgrestProcess.destroy();
	                postgrestProcess.waitFor(); // wait for it to stop
	            }

	            // Start PostgREST again
	            File exeFile = new File(EXE_PATH);
	            File confFile = new File(CONF_PATH);

	            if (!exeFile.exists() || !confFile.exists()) {
	                response.put("postgrest", "executable or config not found");
	                return response;
	            }

	            ProcessBuilder pb = new ProcessBuilder(EXE_PATH, CONF_PATH);
	            pb.redirectErrorStream(true);
	            pb.redirectOutput(ProcessBuilder.Redirect.INHERIT);
	            postgrestProcess = pb.start();

	            Thread.sleep(3000); // wait for initialization

	            if (isPortOpen("localhost", POSTGREST_PORT, 1000)) {
	                response.put("postgrest", "restarted successfully");
	            } else {
	                response.put("postgrest", "restart failed, not responding on port " + POSTGREST_PORT);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	            response.put("postgrest", "error during restart: " + e.getMessage());
	        }

	        return response;
	    }
	    

	    
//	    @PostMapping("/create")
//	    public String createTable(@RequestBody TableRequest request) throws SQLException {
//	        StringBuilder sql = new StringBuilder("CREATE TABLE IF NOT EXISTS public." + request.getTableName() + " (");
//
//	        List<String> columnDefs = new ArrayList<>();
//	        for (TableRequest.Column col : request.getColumns()) {
//	            StringBuilder colDef = new StringBuilder(col.getName() + " " + col.getType());
//	            if (col.isPrimaryKey()) colDef.append(" PRIMARY KEY");
//	            if (col.isNotNull()) colDef.append(" NOT NULL");
//	            if (col.isUnique()) colDef.append(" UNIQUE");
//	            columnDefs.add(colDef.toString());
//	        }
//
//	        sql.append(String.join(", ", columnDefs)).append(");");
//
//	        try (Connection conn = dataSource.getConnection();
//	             Statement stmt = conn.createStatement()) {
//	            stmt.execute(sql.toString());
//	        }
//
//	        return "Table '" + request.getTableName() + "' created successfully.";
//	    }

//	    @PostMapping("/created")
//	    public ResponseEntity<Map<String, String>> createTable(
//	            @RequestBody TableRequest request,
//	            @RequestParam(defaultValue = "api") String schema) {
//
//	        String tableName = request.getTableName();
//	        List<TableRequest.Column> columns = request.getColumns();
//
//	        if (tableName == null || columns == null || columns.isEmpty()) {
//	            return ResponseEntity.badRequest().body(Map.of("error", "tableName and columns are required"));
//	        }
//
//	        // Build SQL with schema
//	        StringBuilder sql = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
//	        sql.append("\"").append(schema).append("\".")
//	           .append("\"").append(tableName).append("\"").append(" (");
//
//	        for (TableRequest.Column col : columns) {
//	            sql.append("\"").append(col.getName()).append("\" ").append(col.getType());
//
//	            if (col.isPrimaryKey()) sql.append(" PRIMARY KEY");
//	            if (col.isNotNull()) sql.append(" NOT NULL");
//	            if (col.isUnique()) sql.append(" UNIQUE");
//
//	            sql.append(", ");
//	        }
//
//	        sql.setLength(sql.length() - 2); // Remove trailing comma
//	        sql.append(");");
//
//	        try (Connection conn = dataSource.getConnection();
//	             Statement stmt = conn.createStatement()) {
//
//	            // Execute the CREATE TABLE SQL
//	            stmt.execute(sql.toString());
//
//	            // Restart PostgREST server
//	            Map<String, String> postgrestResponse = restartPostgrest();
//
//	            // Build response
//	            Map<String, String> response = new HashMap<>();
//	            response.put("message", "Table '" + schema + "." + tableName + "' created successfully");
//	            response.putAll(postgrestResponse); // Include server restart info
//	            return ResponseEntity.ok(response);
//
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//	                    .body(Map.of("error", e.getMessage()));
//	        }
//	    }
	    @PostMapping("/created")
	    public ResponseEntity<Map<String, String>> createTable(
	            @RequestBody TableRequest request,
	            @RequestParam(defaultValue = "api") String schema) {

	        String tableName = request.getTableName();
	        List<TableRequest.Column> columns = request.getColumns();

	        if (tableName == null || columns == null || columns.isEmpty()) {
	            return ResponseEntity.badRequest().body(Map.of("error", "tableName and columns are required"));
	        }

	        try (Connection conn = dataSource.getConnection();
	             Statement stmt = conn.createStatement()) {

	            // Check if table exists
	            ResultSet rs = conn.getMetaData().getTables(null, schema, tableName, null);
	            if (rs.next()) {
	                return ResponseEntity.ok(Map.of("message", "Table '" + schema + "." + tableName + "' already exists"));
	            }

	            // Build SQL
	            StringBuilder sql = new StringBuilder("CREATE TABLE ");
	            sql.append("\"").append(schema).append("\".")
	               .append("\"").append(tableName).append("\"").append(" (");

	            for (TableRequest.Column col : columns) {
	                sql.append("\"").append(col.getName()).append("\" ").append(col.getType());
	                if (col.isPrimaryKey()) sql.append(" PRIMARY KEY");
	                if (col.isNotNull()) sql.append(" NOT NULL");
	                if (col.isUnique()) sql.append(" UNIQUE");
	                sql.append(", ");
	            }

	            sql.setLength(sql.length() - 2); // Remove trailing comma
	            sql.append(");");

	            // Execute CREATE TABLE
	            stmt.execute(sql.toString());

	            // Restart PostgREST server
	            Map<String, String> postgrestResponse = restartPostgrest();

	            Map<String, String> response = new HashMap<>();
	            response.put("message", "Table '" + schema + "." + tableName + "' created successfully");
	            response.putAll(postgrestResponse);
	            return ResponseEntity.ok(response);

	        } catch (Exception e) {
	            e.printStackTrace();
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body(Map.of("error", e.getMessage()));
	        }
	    }


	    

	
}
