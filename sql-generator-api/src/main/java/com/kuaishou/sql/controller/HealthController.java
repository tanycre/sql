package com.kuaishou.sql.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kuaishou.sql.model.Message;

/**
 * 健康检查控制器
 *
 * 提供健康检查接口，用于监控系统状态
 *
 * @author tanyichao
 */
@RestController
@RequestMapping("/health")
public class HealthController {

    /**
     * 健康检查接口
     *
     * 返回系统的基本健康状态信息
     *
     * @return 包含健康状态信息的响应
     */
    @GetMapping
    public Message<Map<String, Object>> healthCheck() {
        Map<String, Object> healthInfo = new HashMap<>();
        healthInfo.put("status", "UP");
        healthInfo.put("service", "ea-ai-demo");
        healthInfo.put("timestamp", System.currentTimeMillis());
        healthInfo.put("version", "1.0.0-SNAPSHOT");

        return Message.ok(healthInfo);
    }

    /**
     * 详细健康检查接口
     *
     * 返回更详细的系统健康状态信息，包括各个组件的状态
     *
     * @return 包含详细健康状态信息的响应
     */
    @GetMapping("/details")
    public Message<Map<String, Object>> detailedHealthCheck() {
        Map<String, Object> healthDetails = new HashMap<>();

        // 基本健康状态
        Map<String, Object> basicInfo = new HashMap<>();
        basicInfo.put("status", "UP");
        basicInfo.put("service", "ea-ai-demo");
        basicInfo.put("version", "1.0.0-SNAPSHOT");
        basicInfo.put("timestamp", System.currentTimeMillis());

        // 组件状态
        Map<String, Object> components = new HashMap<>();
        components.put("database", "UP");  // 可以根据实际的数据库连接状态来设置
        components.put("cache", "UP");     // 可以根据实际的缓存连接状态来设置
        components.put("messageQueue", "UP"); // 可以根据实际的消息队列连接状态来设置

        healthDetails.put("basic", basicInfo);
        healthDetails.put("components", components);

        return Message.ok(healthDetails);
    }

    /**
     * 简单健康检查接口
     *
     * 返回最简单的健康状态，通常用于负载均衡器的健康检查
     *
     * @return 简单的健康状态字符串
     */
    @GetMapping("/simple")
    public String simpleHealthCheck() {
        return "OK";
    }
}
