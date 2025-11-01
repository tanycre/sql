package com.kuaishou.sql.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import com.kuaishou.sql.SqlGeneratorApplication;
import com.kuaishou.sql.model.Message;

/**
 * HealthController 测试类
 *
 * @author tanyichao
 */
@SpringBootTest(classes = SqlGeneratorApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class HealthControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testHealthCheck() {
        String url = "http://localhost:" + port + "/health";
        ResponseEntity<Message> response = restTemplate.getForEntity(url, Message.class);
        
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getData());
        
        @SuppressWarnings("unchecked")
        Map<String, Object> healthInfo = (Map<String, Object>) response.getBody().getData();
        assertEquals("UP", healthInfo.get("status"));
        assertEquals("ea-ai-demo", healthInfo.get("service"));
        assertNotNull(healthInfo.get("timestamp"));
        assertEquals("1.0.0-SNAPSHOT", healthInfo.get("version"));
    }

    @Test
    public void testDetailedHealthCheck() {
        String url = "http://localhost:" + port + "/health/details";
        ResponseEntity<Message> response = restTemplate.getForEntity(url, Message.class);
        
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getData());
        
        @SuppressWarnings("unchecked")
        Map<String, Object> healthDetails = (Map<String, Object>) response.getBody().getData();
        assertNotNull(healthDetails.get("basic"));
        assertNotNull(healthDetails.get("components"));
        
        @SuppressWarnings("unchecked")
        Map<String, Object> basicInfo = (Map<String, Object>) healthDetails.get("basic");
        assertEquals("UP", basicInfo.get("status"));
        
        @SuppressWarnings("unchecked")
        Map<String, Object> components = (Map<String, Object>) healthDetails.get("components");
        assertEquals("UP", components.get("database"));
        assertEquals("UP", components.get("cache"));
        assertEquals("UP", components.get("messageQueue"));
    }

    @Test
    public void testSimpleHealthCheck() {
        String url = "http://localhost:" + port + "/health/simple";
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("OK", response.getBody());
    }
}