package tn.zynix.zynix.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Collection;

/**
 * Aspect de journalisation (TP 01) appliqué sur les méthodes de la couche Service.
 * Met en œuvre les advices @Before, @AfterReturning et @After.
 */
@Aspect
@Component
@Order(2)
@Slf4j
public class LoggingAspect {

    @Pointcut("execution(* tn.zynix.zynix.Service.*.*(..))")
    public void serviceMethods() {
    }

    /**
     * S'exécute avant chaque méthode de la couche Service :
     * affiche le nom de la méthode appelée et les valeurs des paramètres passés.
     */
    @Before("serviceMethods()")
    public void logMethodEntry(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        String args = Arrays.toString(joinPoint.getArgs());
        log.info("[AOP @Before] Entrée dans la méthode : {} | Paramètres : {}", methodName, args);
    }

    /**
     * S'exécute après le retour normal d'une méthode de la couche Service :
     * affiche le nom de la méthode et un aperçu de la valeur retournée.
     */
    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void logMethodReturn(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().toShortString();
        String resultSummary = (result instanceof Collection<?> col)
                ? "Collection(size=" + col.size() + ")"
                : String.valueOf(result);
        log.info("[AOP @AfterReturning] Retour de la méthode : {} | Résultat : {}", methodName, resultSummary);
    }

    /**
     * S'exécute après chaque méthode de la couche Service (succès ou exception) :
     * affiche le nom de la méthode dont l'exécution vient de se terminer.
     */
    @After("serviceMethods()")
    public void logMethodExit(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        log.info("[AOP @After] Fin d'exécution de la méthode : {}", methodName);
    }
}
