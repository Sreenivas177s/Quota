package com.quota.backend.common.aspect;


import com.quota.backend.common.annotation.LogExecutedTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Aspect
@Component
public class LoggingAspect {
    @Around("@annotation(logExecutedTime)")
    public Object printLogExecutedTime(ProceedingJoinPoint pjp, LogExecutedTime logExecutedTime) throws Throwable {
        System.out.println("Logging method"+pjp.getSignature().getDeclaringTypeName()+" execution : "+ Instant.now().toString());
        return pjp.proceed();
    }


}
