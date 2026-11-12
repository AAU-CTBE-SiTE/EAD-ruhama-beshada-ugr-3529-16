package com.craft.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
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

    // AFTER advice: runs after the method, even if it threw an exception
    @After("actorServiceMethods()")
    public void logAfter(JoinPoint joinPoint) {
        System.out.println("[AFTER] " + joinPoint.getSignature().getName() + " finished");
    }

}