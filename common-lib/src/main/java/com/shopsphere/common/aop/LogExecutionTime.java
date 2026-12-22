package com.shopsphere.common.aop;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// NOTE: Custom marker annotation (course 10). Put it on a method and ExecutionTimeLoggingAspect logs how long it took.
//       @Target(METHOD)    - allowed on methods only; anywhere else is a compile error
//       @Retention(RUNTIME) - kept at runtime, so the aspect can see it
//       @Documented         - shown in the generated Javadoc of the method
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogExecutionTime {
}
