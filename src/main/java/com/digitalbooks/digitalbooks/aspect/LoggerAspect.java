package com.digitalbooks.digitalbooks.aspect;

import com.digitalbooks.digitalbooks.dto.BorrowingDTO;
import com.digitalbooks.digitalbooks.entity.LoggingEntity;
import com.digitalbooks.digitalbooks.repository.LoggingRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Date;

@Aspect
@Component
public class LoggerAspect {
    private final LoggingRepository loggingRepository;

    public LoggerAspect(LoggingRepository loggingRepository) {
        this.loggingRepository = loggingRepository;
    }

    @AfterReturning(
        pointcut = "@annotation(com.digitalbooks.digitalbooks.annotation.LoggerExecutor)",
        returning = "result"
    )
    public void loggingAdvice(JoinPoint joinPoint, BorrowingDTO result) {
        LoggingEntity loggingEntity = new LoggingEntity();
        loggingEntity.setBookName(result.getBookName());
        loggingEntity.setBorrowerName(result.getBorrowerName());
        loggingEntity.setCreatedAt(new Date());
        loggingEntity.setQuantity(result.getQuantity());
        loggingRepository.save(loggingEntity);
        System.out.println("[Borrowing Service] A book was borrowed: " + joinPoint.getSignature().getName());
    }
}
