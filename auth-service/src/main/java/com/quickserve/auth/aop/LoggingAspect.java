package com.quickserve.auth.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // ✅ Apply ONLY to controller + service (NOT security)
    @Before("execution(* com.quickserve.auth.controller..*(..)) || execution(* com.quickserve.auth.service..*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("➡️ Method called: " + joinPoint.getSignature().getName());
    }

    @AfterReturning(
            pointcut = "execution(* com.quickserve.auth.controller..*(..)) || execution(* com.quickserve.auth.service..*(..))",
            returning = "result"
    )
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        System.out.println("Method finished: " + joinPoint.getSignature().getName());
        System.out.println("Output: " + result);
    }

    @AfterThrowing(
            pointcut = "execution(* com.quickserve.auth.controller..*(..)) || execution(* com.quickserve.auth.service..*(..))",
            throwing = "error"
    )
    public void logError(JoinPoint joinPoint, Throwable error) {
        System.out.println("Error in: " + joinPoint.getSignature().getName());
        System.out.println("Exception: " + error.getMessage());
    }
}