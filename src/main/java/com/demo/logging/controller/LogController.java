package com.demo.logging.controller;

import com.demo.logging.model.LogEntry;
import com.demo.logging.service.LogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/logs")
public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @GetMapping("/health")
    public String health() {
        return "Logging Service is running";
    }

    @PostMapping
    public ResponseEntity<String> saveLog(@RequestBody LogEntry logEntry) {
        logService.save(logEntry);
        return new ResponseEntity<>("Log saved successfully", HttpStatus.CREATED);
    }

    @GetMapping("/info")
    public ResponseEntity<List<LogEntry>> getInfoLogs() {
        return ResponseEntity.ok(logService.getInfoLogs());
    }

    @GetMapping("/error")
    public ResponseEntity<List<LogEntry>> getErrorLogs() {
        return ResponseEntity.ok(logService.getErrorLogs());
    }
}
