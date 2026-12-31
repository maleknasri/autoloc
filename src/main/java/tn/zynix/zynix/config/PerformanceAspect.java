package tn.zynix.zynix.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Aspect de mesure de performance (TP 02) appliqué sur les méthodes du package Service.
 * Utilise @Around pour chronométrer chaque exécution et alerter au-delà de 1000 ms.
 */
@Aspect
@Component
@Order(1)
@Slf4j
public class PerformanceAspect {

    private static final long SLOW_THRESHOLD_MS = 1000L;

    /**
     * Intercepte les méthodes du package Service, mesure le temps d'exécution,
     * signale les exécutions dépassant 1000 ms et retourne le résultat de la méthode.
     */
    @Around("execution(* tn.zynix.zynix.Service.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint pjp) throws Throwable {
        String methodName = pjp.getSignature().toShortString();
        long start = System.currentTimeMillis();
        try {
            return pjp.proceed();
        } finally {
            long elapsedTime = System.currentTimeMillis() - start;
            if (elapsedTime > SLOW_THRESHOLD_MS) {
                log.warn("[AOP @Around] Méthode lente détectée : {} | Durée : {} ms (> {} ms)",
                        methodName, elapsedTime, SLOW_THRESHOLD_MS);
            } else {
                log.info("[AOP @Around] Performance {} | Durée d'exécution : {} ms",
                        methodName, elapsedTime);
            }
        }
    }
}
