package com.suraj.user_service.AOP;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class Logging {

//    "execution(* com.suraj.User_Service.controller..*(..))"  -- For all methods

    @Before("execution(* com.suraj.User_Service.controller.logIn(..))")
    public void  logbefore(JoinPoint jp){
        HttpServletRequest request =
                ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();

        System.out.println("🚀 Incoming Request: " + request.getMethod() + " " + request.getRequestURI());
        System.out.println("👉 Executing Method: " + jp.getSignature().toShortString());
    }

    @AfterReturning(pointcut = "execution(* com.suraj.User_Service.controller..*(..))",returning = "result")
    public void logAfterReturning(JoinPoint jp,Object result){
        System.out.println("✅ Completed: " + jp.getSignature().toShortString());
        System.out.println("📦 Response: " + result);
    }

    @AfterThrowing(pointcut = "execution(* com.example.controller..*(..))", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        System.out.println("❌ Exception in: " + joinPoint.getSignature().toShortString());
        System.out.println("❗ Error Message: " + ex.getMessage());
    }
}
