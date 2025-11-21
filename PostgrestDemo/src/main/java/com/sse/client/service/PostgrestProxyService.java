package com.sse.client.service;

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
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.sse.client.entity.TableRequest;

@Service
public class PostgrestProxyService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private DataSource dataSource;

    private Process postgrestProcess;

    private static final String EXE_PATH = "C:\\PostgRest\\postgrest.exe";
    private static final String CONF_PATH = "C:\\PostgRest\\postgrest.conf";
    private static final int POSTGREST_PORT = 3000;

    // -------------------- Proxy Request --------------------
    public ResponseEntity<String> proxyRequest(String requestURI, String queryString, HttpMethod method, 
                                               HttpHeaders headers, String body) {
        try {
            String baseUrl = "http://localhost:3000";
            String path = requestURI.replaceFirst("/api", "");
            String query = queryString != null ? "?" + queryString : "";
            String targetUrl = baseUrl + path + query;

            HttpHeaders forwardedHeaders = new HttpHeaders();
            headers.forEach((k, v) -> {
                if (!k.equalsIgnoreCase(HttpHeaders.CONTENT_LENGTH)) {
                    forwardedHeaders.put(k, v);
                }
            });

            if (method == HttpMethod.POST || method == HttpMethod.PUT || method == HttpMethod.PATCH || method == HttpMethod.DELETE) {
                forwardedHeaders.add("Prefer", "return=representation");
            }

            HttpEntity<String> httpEntity = new HttpEntity<>(body, forwardedHeaders);

            ResponseEntity<String> response = restTemplate.exchange(targetUrl, method, httpEntity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                String responseBody = response.getBody();
                if (responseBody == null || responseBody.isBlank()) {
                    return ResponseEntity.ok("{\"message\":\"" + method.name() + " request successful\"}");
                }
                return ResponseEntity.ok(responseBody);
            }

            return ResponseEntity.status(response.getStatusCode())
                    .headers(response.getHeaders())
                    .body(response.getBody());

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    // -------------------- PostgREST Management --------------------
    public Map<String, String> startPostgrest() {
        Map<String, String> response = new HashMap<>();
        try {
            if (isPortOpen("localhost", POSTGREST_PORT, 1000)) {
                response.put("message", "PostgREST already running on port " + POSTGREST_PORT);
                return response;
            }

            File exeFile = new File(EXE_PATH);
            File confFile = new File(CONF_PATH);

            if (!exeFile.exists() || !confFile.exists()) {
                response.put("error", "PostgREST executable or config not found");
                return response;
            }

            ProcessBuilder pb = new ProcessBuilder(EXE_PATH, CONF_PATH);
            pb.redirectErrorStream(true);
            pb.redirectOutput(ProcessBuilder.Redirect.INHERIT);
            postgrestProcess = pb.start();

            Thread.sleep(3000);

            if (isPortOpen("localhost", POSTGREST_PORT, 1000)) {
                response.put("message", "PostgREST server started successfully");
            } else {
                response.put("error", "PostgREST started but not responding on port " + POSTGREST_PORT);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("error", e.getMessage());
        }
        return response;
    }

    public Map<String, String> stopPostgrest() {
        Map<String, String> response = new HashMap<>();
        try {
            if (postgrestProcess != null && postgrestProcess.isAlive()) {
                postgrestProcess.destroy();
                response.put("message", "PostgREST stopped successfully");
            } else {
                response.put("message", "PostgREST is not running");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("error", e.getMessage());
        }
        return response;
    }

    public Map<String, String> checkPostgrest() {
        Map<String, String> response = new HashMap<>();
        try {
            if (isPortOpen("localhost", POSTGREST_PORT, 1000)) {
                try {
                    URL url = new URL("http://localhost:" + POSTGREST_PORT + "/");
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setConnectTimeout(1000);
                    connection.setReadTimeout(1000);
                    connection.setRequestMethod("GET");

                    int code = connection.getResponseCode();
                    response.put("status", "running");
                    response.put("httpStatus", String.valueOf(code));
                    response.put("message", "PostgREST responding on port " + POSTGREST_PORT);
                } catch (IOException e) {
                    response.put("status", "running (no response)");
                    response.put("message", "Port open but PostgREST didn’t respond properly");
                }
            } else {
                response.put("status", "stopped");
                response.put("message", "PostgREST not running");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("error", e.getMessage());
        }
        return response;
    }

    private boolean isPortOpen(String host, int port, int timeoutMs) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), timeoutMs);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // -------------------- Schema Management --------------------
    public Map<String, String> reloadSchema() {
        Map<String, String> response = new HashMap<>();
        String sql = "NOTIFY pgrst, 'reload schema';";
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            conn.commit();
            response.put("message", "Schema reload triggered");
        } catch (SQLException e) {
            e.printStackTrace();
            response.put("error", e.getMessage());
        }
        return response;
    }

    // -------------------- Table Creation --------------------
    public Map<String, String> createTable(TableRequest request, String schema) {
        Map<String, String> response = new HashMap<>();
        String tableName = request.getTableName();
        List<TableRequest.Column> columns = request.getColumns();

        if (tableName == null || columns == null || columns.isEmpty()) {
            response.put("error", "tableName and columns are required");
            return response;
        }

        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {

            // Check if table exists
            ResultSet rs = conn.getMetaData().getTables(null, schema, tableName, null);
            if (rs.next()) {
                response.put("message", "Table '" + schema + "." + tableName + "' already exists");
                return response;
            }

            // Build SQL
            StringBuilder sql = new StringBuilder("CREATE TABLE ");
            sql.append("\"").append(schema).append("\".")
               .append("\"").append(tableName).append("\"").append(" (");

            for (TableRequest.Column col : columns) {
                sql.append("\"").append(col.getName()).append("\" ");
                
                String sqlType=mapToSqlType(col.getType(), col.getTypeSize(),col.isAutoIncrement());
                sql.append(sqlType);
                
                if (col.isPrimaryKey()&& !col.isAutoIncrement()) { sql.append(" PRIMARY KEY");}
                if (col.isNotNull()) sql.append(" NOT NULL");
                if (col.isUnique()) sql.append(" UNIQUE");
                sql.append(", ");
            }

            sql.setLength(sql.length() - 2); // Remove last comma
            sql.append(");");

            stmt.execute(sql.toString());

            // Restart PostgREST
//            response.putAll(restartPostgrest());
//            response.put("message", "Table '" + schema + "." + tableName + "' created successfully");

         // Just reload schema instead of restart
            try (Statement reloadStmt = conn.createStatement()) {
                reloadStmt.execute("NOTIFY pgrst, 'reload schema';");
            }
            response.put("message", "Table '" + schema + "." + tableName + "' created successfully and schema reloaded");

        } catch (Exception e) {
            e.printStackTrace();
            response.put("error", e.getMessage());
        }
        return response;
    }
    
    /**
     * Converts a user-friendly type ("int", "string", "boolean") into a valid SQL type.
     */
    private String mapToSqlType(String userType, int typeSize, boolean autoIncrement) {
        if (userType == null) return "TEXT";

        switch (userType.toLowerCase()) {
            case "int":
            case "integer":
                if (autoIncrement) return "SERIAL";  
                return "INTEGER";

            case "long":
                if (autoIncrement) return "BIGSERIAL"; 
                return "BIGINT";

            case "double":
            case "float":
            case "decimal":
                return "DECIMAL";

            case "boolean":
            case "bool":
                return "BOOLEAN";

            case "string":
            case "text":
            case "varchar":
                if (typeSize > 0) return "VARCHAR(" + typeSize + ")";
                else return "TEXT";

            case "date":
                return "DATE";

            case "timestamp":
                return "TIMESTAMP";

            default:
                return userType.toUpperCase();
        }
    }


    

//    private Map<String, String> restartPostgrest() {
//        Map<String, String> response = new HashMap<>();
//        try {
//            if (postgrestProcess != null && postgrestProcess.isAlive()) {
//                postgrestProcess.destroy();
//                postgrestProcess.waitFor();
//            }
//
//            File exeFile = new File(EXE_PATH);
//            File confFile = new File(CONF_PATH);
//
//            if (!exeFile.exists() || !confFile.exists()) {
//                response.put("postgrest", "executable or config not found");
//                return response;
//            }
//
//            ProcessBuilder pb = new ProcessBuilder(EXE_PATH, CONF_PATH);
//            pb.redirectErrorStream(true);
//            pb.redirectOutput(ProcessBuilder.Redirect.INHERIT);
//            postgrestProcess = pb.start();
//
//            Thread.sleep(3000);
//
//            if (isPortOpen("localhost", POSTGREST_PORT, 1000)) {
//                response.put("postgrest", "restarted successfully");
//            } else {
//                response.put("postgrest", "restart failed, not responding on port " + POSTGREST_PORT);
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            response.put("postgrest", "error during restart: " + e.getMessage());
//        }
//        return response;
//    }
}
