package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* tn.esprit.autoloc.service..*.*(..))")
    public void logAvantMethode(JoinPoint joinPoint) {
        String nom = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        log.info("[Before] Appel de la methode : {} | Parametres : {}", nom, Arrays.toString(args));
    }

    @After("execution(* tn.esprit.autoloc.service..*.*(..))")
    public void logApresMethode(JoinPoint joinPoint) {
        log.info("[After] Fin d'execution de la methode : {}", joinPoint.getSignature().getName());
    }
}