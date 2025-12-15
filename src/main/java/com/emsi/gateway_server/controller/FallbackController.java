package com.emsi.gateway_server.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
@Slf4j
public class FallbackController {

    @GetMapping("/employes")
    public ResponseEntity<Map<String, Object>> employeServiceFallback(ServerWebExchange exchange) {
        log.error("🔴 FALLBACK ACTIVÉ - Service EMPLOYE indisponible");
        log.error("Path demandé: {}", exchange.getRequest().getPath());

        Map<String, Object> response = new HashMap<>();
        response.put("service", "EMPLOYE-SERVICE");
        response.put("status", "SERVICE_UNAVAILABLE");
        response.put("message", "Le service des employés est temporairement indisponible. Veuillez réessayer plus tard.");
        response.put("data", Collections.emptyList());
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("path", exchange.getRequest().getPath().value());

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }

    @GetMapping("/conges")
    public ResponseEntity<Map<String, Object>> congeServiceFallback(ServerWebExchange exchange) {
        log.error("🔴 FALLBACK ACTIVÉ - Service CONGE indisponible");
        log.error("Path demandé: {}", exchange.getRequest().getPath());

        Map<String, Object> response = new HashMap<>();
        response.put("service", "CONGE-SERVICE");
        response.put("status", "SERVICE_UNAVAILABLE");
        response.put("message", "Le service des congés est temporairement indisponible. Veuillez réessayer plus tard.");
        response.put("data", Collections.emptyList());
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("path", exchange.getRequest().getPath().value());

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }

    @GetMapping("/default")
    public ResponseEntity<Map<String, Object>> defaultFallback(ServerWebExchange exchange) {
        log.error("🔴 FALLBACK DEFAULT ACTIVÉ");
        log.error("Path demandé: {}", exchange.getRequest().getPath());

        Map<String, Object> response = new HashMap<>();
        response.put("service", "UNKNOWN-SERVICE");
        response.put("status", "SERVICE_UNAVAILABLE");
        response.put("message", "Le service demandé est temporairement indisponible.");
        response.put("data", Collections.emptyList());
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("path", exchange.getRequest().getPath().value());

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
}