package com.pedro.fullstacktest.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "request_logs")
public class RequestLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String endpoint;

    private String method;

    @Column(columnDefinition = "TEXT")
    private String response;

    private LocalDateTime createdAt;

    public RequestLog() {}

    public RequestLog(String endpoint, String method, String response, LocalDateTime createdAt) {
        this.endpoint = endpoint;
        this.method = method;
        this.response = response;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }

    public String getEndpoint() { return endpoint; }
    public void setEndpoint(String endpoint) { this.endpoint = endpoint; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}