package com.shopsphere.common.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

// NOTE: Logs how long every @LogExecutionTime method takes (course 10: @Around + @annotation pointcut).
@Slf4j
@Aspect
public class ExecutionTimeLoggingAspect {

    @Pointcut("@annotation(com.shopsphere.common.aop.LogExecutionTime)")
    public void methodsAnnotatedWithLogExecutionTime() {
    }

    @Around("methodsAnnotatedWithLogExecutionTime()")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().toShortString();
        long startTimeNanos = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {
            long elapsedMillis = (System.nanoTime() - startTimeNanos) / 1_000_000;
            log.info("{} took {} ms", methodName, elapsedMillis);
        }
    }
}
