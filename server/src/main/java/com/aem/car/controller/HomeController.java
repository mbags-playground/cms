package com.aem.car.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    /**
     * Root endpoint providing API navigation aid.
     * @return a map containing welcome message and available endpoints
     */
    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
            "message", "Welcome to Car Management System!",
            "endpoints", Map.of(
                "rest_api", "/api/cars",
                "legacy_servlet", "/servlet/fuel-stats?carId={id}",
                "swagger_ui", "/swagger-ui/index.html"
            )
        );
    }
}
