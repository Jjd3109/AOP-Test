package com.example.aoptest;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class PerfAspect {

    @Around("@annotation(com.example.aoptest.PerfLog)")
    public Object logPerf(ProceedingJoinPoint pjp) throws Throwable {
        MethodSignature methodSignature = (MethodSignature) pjp.getSignature();
        PerfLog annotation = methodSignature.getMethod().getAnnotation(PerfLog.class);

        long start = System.currentTimeMillis();

        try {
            Object retVal = pjp.proceed();
            long elapsed = System.currentTimeMillis() - start;

            log.info(
                    "[AOP-SUCCESS] method={}, page={}, action={}, crud={}, elapsedMs={}",
                    methodSignature.toShortString(),
                    annotation.pageName(),
                    annotation.actionName(),
                    annotation.crudType(),
                    elapsed
            );
            return retVal;
        } catch (Throwable throwable) {
            long elapsed = System.currentTimeMillis() - start;

            log.error(
                    "[AOP-ERROR] method={}, page={}, action={}, crud={}, elapsedMs={}, message={}",
                    methodSignature.toShortString(),
                    annotation.pageName(),
                    annotation.actionName(),
                    annotation.crudType(),
                    elapsed,
                    throwable.getMessage(),
                    throwable
            );
            throw throwable;
        }
    }
}
