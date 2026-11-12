package com.craft.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Order(2)
@Component
public class PerformanceAspect {

    // AROUND advice: wraps the method and measures how long it takes
    @Around("execution(* com.craft.service.ActorService.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();
        System.out.println("[AROUND] before " + joinPoint.getSignature().getName());

        try {
            // proceed() runs the real method; without it, the method never executes
            return joinPoint.proceed();
        } finally {
            long elapsedMicros = (System.nanoTime() - start) / 1000;
            System.out.println("[AROUND] " + joinPoint.getSignature().getName()
                    + " took " + elapsedMicros + " microseconds");
        }
    }

}