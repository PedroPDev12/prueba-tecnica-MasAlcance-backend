package com.pedro.fullstacktest.controller;

import com.pedro.fullstacktest.model.RequestLog;
import com.pedro.fullstacktest.service.RequestLogService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Optional;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
@CrossOrigin(origins = "http://localhost:4200")
public class RequestLogController {

    private final RequestLogService service;

    public RequestLogController(RequestLogService service) {
        this.service = service;
    }

@PostMapping
public RequestLog createLog(@RequestBody RequestLog log) {
    return service.saveLog(
            log.getEndpoint(),
            log.getMethod(),
            log.getResponse()
    );
}

    @GetMapping
    public List<RequestLog> getLogs() {
        return service.getAllLogs();
    }

    @PutMapping("/{id}")
    public RequestLog updateLog(@PathVariable Long id,
                                @RequestBody RequestLog updatedLog) {
        return service.updateLog(id, updatedLog);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLog(@PathVariable Long id) {

        Optional<RequestLog> existingLog = service.findById(id);

        if (existingLog.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.deleteLog(id);
        return ResponseEntity.noContent().build();
    }
}