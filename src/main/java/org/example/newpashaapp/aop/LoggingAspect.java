package org.example.newpashaapp.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Component
@Aspect
public class LoggingAspect {

    @Pointcut("execution(* org.example.newpashaapp.service..*(..))")
    private void ServiceLoggingPointCut() {}

    @Pointcut("execution(* org.example.newpashaapp.controller..*(..))")
    private void ControllerLoggingPointCut(){}


    @Before("ServiceLoggingPointCut()")
    public void logServiceBefore(JoinPoint joinPoint) {
      log.debug("Service method: {}, started with args: {}", joinPoint.getSignature().getName(), Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "ServiceLoggingPointCut()", returning = "result")
    public void logServiceAfter(JoinPoint joinPoint, Object result) {
      log.debug("Service method: {}, finished with result: {}", joinPoint.getSignature().getName(),
              result != null ? result.toString() : "void");
    }

    @Before("ControllerLoggingPointCut()")
    public void logControllerBefore(JoinPoint joinPoint) {
      log.info("Controller method: {}, started with args: {}", joinPoint.getSignature().getName(), Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "ControllerLoggingPointCut()", returning = "result")
    public void logControllerAfter(JoinPoint joinPoint, Object result) {
      log.info("Controller method: {}, finished with result: {}", joinPoint.getSignature().getName(),
              result != null ? result.toString() : "void");
    }
}
