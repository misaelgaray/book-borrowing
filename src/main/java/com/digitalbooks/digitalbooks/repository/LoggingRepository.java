package com.digitalbooks.digitalbooks.repository;

import com.digitalbooks.digitalbooks.entity.LoggingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoggingRepository extends JpaRepository<LoggingEntity, String> {
}
