package com.shopsphere.common.aop;

import java.lang.annotation.*;

@Target(ElementType.METHOD)// Use this on method only and not class, parameter, constructor. If put gives an error
@Retention(RetentionPolicy.RUNTIME)// The annotation is kept in the compiled .class file
@Documented// When Java doc is created. The annotation is shown on the method that creates it
public @interface LogExecutionTime {
}
