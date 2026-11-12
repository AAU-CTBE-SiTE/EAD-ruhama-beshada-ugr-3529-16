package com.craft.aspect;

import com.craft.annotation.Audit;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Order(1)
@Component
public class AuditAspect {

    // Pointcut: any method annotated with @Audit; the annotation is bound to "audit"
    @Before("@annotation(audit)")
    public void logAudit(JoinPoint joinPoint, Audit audit) {
        System.out.println("[AUDIT] " + audit.value() + " -> "
                + joinPoint.getSignature().getName()
                + " with args: " + Arrays.toString(joinPoint.getArgs()));
    }

}