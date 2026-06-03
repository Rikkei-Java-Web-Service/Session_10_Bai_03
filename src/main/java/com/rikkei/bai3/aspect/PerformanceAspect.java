package com.rikkei.bai3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* com.rikkei.bai3.service.InventoryService.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        
        Object proceed = joinPoint.proceed();
        
        long executionTime = System.currentTimeMillis() - start;
        
        log.info("Hàm {} chạy mất {} ms.", joinPoint.getSignature().getName(), executionTime);
        
        if (executionTime > 500) {
            log.warn("[Performance Alert] Hàm {} quá chậm ({} ms).", joinPoint.getSignature().getName(), executionTime);
        }
        
        return proceed;
    }
}
