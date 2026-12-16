package com.shopsphere.common.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.JoinPoint;

@Slf4j
@Aspect
public class ServiceMethodLoggingAspect {

    @Pointcut("within(com.shopsphere..service..*)")
    public void serviceLayerClasses(){

    }

    @Pointcut("execution(public * *(..)")
    public void publicMethods(){

    }

    @Pointcut("serviceLayerClasses() && publicMethods()")
    public void publicServiceMethods(){}


    @Pointcut("execution(* com.shopsphere..service..*.create*(..))"
        + " || execution(* com.shopsphere..service..*.update*(..))"
        + " || execution(* com.shopsphere..service..*.delete*(..))")
    public void dataChangingServiceMethods() {
    }

    @Before("publicServiceMethods()")
    public void logMethodCall(JoinPoint joinPoint) {
        log.debug("Calling {} with {} argument(s)",
            joinPoint.getSignature().toShortString(), joinPoint.getArgs().length);
    }

    @AfterReturning(pointcut = "dataChangingServiceMethods()", returning = "result")
    public void logDataChange(JoinPoint joinPoint, Object result) {
        String resultType = (result == null) ? "nothing" : result.getClass().getSimpleName();
        log.info("{} changed data and returned {}", joinPoint.getSignature().toShortString(), resultType);
    }

    @AfterThrowing(pointcut = "publicServiceMethods()", throwing = "exception")
    public void logMethodFailure(JoinPoint joinPoint, Exception exception) {
        log.warn("{} failed: {} - {}", joinPoint.getSignature().toShortString(),
            exception.getClass().getSimpleName(), exception.getMessage());
    }

    @After("publicServiceMethods()")
    public void logMethodExit(JoinPoint joinPoint) {
        log.debug("Finished {}", joinPoint.getSignature().toShortString());
    }

}
