package com.example.it211ss12b1.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // BEFORE CONTROLLER
    @Before("execution(* com.example.it211ss12b1.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {

        log.info("Method called: {}", joinPoint.getSignature().getName());

        log.info("Arguments: {}", Arrays.toString(joinPoint.getArgs()));
    }

    // AFTER RETURNING SERVICE
    @AfterReturning(
            pointcut = "execution(* com.example.it211ss12b1.service..*.*(..))",
            returning = "result"
    )
    public void logAfterReturning(JoinPoint joinPoint, Object result) {

        log.info("Method completed: {}",
                joinPoint.getSignature().getName());

        log.info("Return value: {}", result);
    }

    // AROUND CONTROLLER
    @Around("execution(* com.example.it211ss12b1.controller.*.*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info("{} executed in {} ms",
                joinPoint.getSignature().getName(),
                (end - start));

        return result;
    }
}