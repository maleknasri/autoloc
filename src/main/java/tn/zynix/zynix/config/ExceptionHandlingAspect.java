package tn.zynix.zynix.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Aspect de gestion centralisée des exceptions (TP 03) appliqué sur le package Service.
 * Utilise @AfterThrowing pour journaliser toute exception levée par une méthode métier.
 */
@Aspect
@Component
@Order(2)
@Slf4j
public class ExceptionHandlingAspect {

    /**
     * Intercepte toute exception déclenchée par les méthodes du package Service
     * et journalise la méthode concernée ainsi que le détail de l'exception.
     */
    @AfterThrowing(pointcut = "execution(* tn.zynix.zynix.Service.*.*(..))", throwing = "ex")
    public void logServiceException(JoinPoint joinPoint, Throwable ex) {
        String methodName = joinPoint.getSignature().toShortString();
        log.error("[AOP @AfterThrowing] Exception dans la méthode : {} | Type : {} | Message : {}",
                methodName, ex.getClass().getSimpleName(), ex.getMessage());
    }
}
