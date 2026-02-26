package com.pedro.fullstacktest.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pedro.fullstacktest.model.RequestLog;
import com.pedro.fullstacktest.repository.RequestLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class RequestLogService {

    private final RequestLogRepository repository;
    private final ObjectMapper objectMapper;

    public RequestLogService(RequestLogRepository repository,
                             ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    public RequestLog saveLog(String endpoint, String method, Object responseObject) {

        try {
            String json = objectMapper.writeValueAsString(responseObject);

            RequestLog log = new RequestLog(
                    endpoint,
                    method,
                    json,
                    LocalDateTime.now()
            );

            return repository.save(log);

        } catch (Exception e) {
            throw new RuntimeException("Error serializing response", e);
        }
    }

    public List<RequestLog> getAllLogs() {
        return repository.findAll();
    }

    public Optional<RequestLog> findById(Long id) {
        return repository.findById(id);
    }

    public RequestLog updateLog(Long id, RequestLog updatedLog) {

        RequestLog existingLog = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Log not found"));

        existingLog.setEndpoint(updatedLog.getEndpoint());
        existingLog.setMethod(updatedLog.getMethod());
        existingLog.setResponse(updatedLog.getResponse());

        return repository.save(existingLog);
    }

    public void deleteLog(Long id) {
        repository.deleteById(id);
    }
}