package com.pedro.fullstacktest.repository;

import com.pedro.fullstacktest.model.RequestLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestLogRepository extends JpaRepository<RequestLog, Long> {
}