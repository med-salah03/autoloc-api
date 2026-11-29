package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.autoloc.service..*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint pjp) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return pjp.proceed();          // exécute la vraie méthode et renvoie son résultat
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String nom = pjp.getSignature().toShortString();
            log.info("[Performance] {} execute en {} ms", nom, duree);
            if (duree > SEUIL_MS) {
                log.warn("[Performance] ALERTE : {} est lente ({} ms > {} ms)", nom, duree, SEUIL_MS);
            }
        }
    }
}