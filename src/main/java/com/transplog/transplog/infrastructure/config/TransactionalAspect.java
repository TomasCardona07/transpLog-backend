package com.transplog.transplog.infrastructure.config;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

@Aspect
@Component
@RequiredArgsConstructor
public class TransactionalAspect {

    private final TransactionTemplate transactionTemplate;

    @Around("execution(public * com.transplog.transplog.domain.service..*Service.*(..))")
    public Object aplicarTransaccion(ProceedingJoinPoint joinPoint) {
        return transactionTemplate.execute(status -> {
            try {
                return joinPoint.proceed();
            } catch (RuntimeException e) {
                throw e; // Hace rollback automático
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        });
    }
}
