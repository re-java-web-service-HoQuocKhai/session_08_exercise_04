package com.re.exercise_04.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionLoggingAspect {

    // Bắt mọi Exception văng ra từ package service
    @AfterThrowing(pointcut = "execution(* com.re.exercise_04.service.*.*(..))", throwing = "ex")
    public void logServiceException(JoinPoint joinPoint, Throwable ex) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        
        System.err.println("=== SILENT ERROR LOG ===");
        System.err.println("[Class]: " + className);
        System.err.println("[Method]: " + methodName);
        System.err.println("[Error]: " + ex.getMessage());
        System.err.println("========================");
    }
}
