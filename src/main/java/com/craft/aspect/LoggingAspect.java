package com.craft.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Order(3)
@Component
public class LoggingAspect {

    // POINTCUT: every method in ActorService
    @Pointcut("execution(* com.craft.service.ActorService.*(..))")
    public void actorServiceMethods() {
    }

    // BEFORE advice: runs before the method
    @Before("actorServiceMethods()")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("[BEFORE] " + joinPoint.getSignature().getName()
                + " called with args: " + Arrays.toString(joinPoint.getArgs()));
    }

    // AFTER RETURNING advice: runs only if the method finished successfully
    @AfterReturning(pointcut = "actorServiceMethods()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        System.out.println("[AFTER RETURNING] " + joinPoint.getSignature().getName()
                + " returned: " + result);
    }

    // AFTER THROWING advice: runs only if the method threw an exception
    @AfterThrowing(pointcut = "actorServiceMethods()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Exception ex) {
        System.out.println("[AFTER THROWING] " + joinPoint.getSignature().getName()
                + " threw: " + ex.getMessage());
    }

    // AFTER advice: runs after the method, whether it succeeded or threw
    @After("actorServiceMethods()")
    public void logAfter(JoinPoint joinPoint) {
        System.out.println("[AFTER] " + joinPoint.getSignature().getName() + " finished");
    }

}