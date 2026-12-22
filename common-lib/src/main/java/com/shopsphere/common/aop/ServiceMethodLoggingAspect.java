package com.shopsphere.common.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

// NOTE: Logs calls to service-layer methods (course 10: within, execution, &&, ||,
//       @Before, @AfterReturning, @AfterThrowing, @After).
//
// NOTE: How Spring runs this aspect (course 10.4)
//       - Spring does not change our class. At startup it wraps each matching bean in a PROXY.
//         Other beans call the proxy -> proxy runs the advice -> proxy calls the real method.
//       - JDK dynamic proxy: built from the bean's INTERFACE (e.g. UserService).
//       - CGLIB proxy: built as a SUBCLASS of the bean's class (e.g. UserServiceImpl).
//         Spring Boot uses CGLIB by default (spring.aop.proxy-target-class=true),
//         so final classes and final/private methods can NOT be advised.
//       - Self-invocation trap: if a method calls another method of the SAME class (this.other()),
//         the call skips the proxy, so this aspect does NOT run for the inner call.
//         Same reason @Transactional, @Cacheable, @Async, @PreAuthorize don't work on self-calls.
//         Fix: move the inner method into another bean and call it through that bean.
@Slf4j
@Aspect
public class ServiceMethodLoggingAspect {

    @Pointcut("within(com.shopsphere..service..*)")
    public void serviceLayerClasses() {
    }

    @Pointcut("execution(public * *(..))")
    public void publicMethods() {
    }

    @Pointcut("serviceLayerClasses() && publicMethods()")
    public void publicServiceMethods() {
    }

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
