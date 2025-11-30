package org.example.newpashaapp.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.example.newpashaapp.api.generated.model.GroupDTORequest;
import org.example.newpashaapp.api.generated.model.StudentDTO;
import org.example.newpashaapp.error.LocalApiExceptions.*;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Slf4j
@Component
@Aspect
public class ValidationAspect {

    @Pointcut("execution(* org.example.newpashaapp.service..*(..))")
    private void ServiceExceptionPointCut() {}

    @Pointcut("execution(* org.example.newpashaapp.controller..*(..))")
    private void ControllerExceptionPointCut(){}

    @Before("ControllerExceptionPointCut()")
    public void ValidationControllerBefore(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        for (Object arg : args) {
            if(arg == null) {
                log.warn("NullArgsException from controller method: {}", joinPoint.getSignature().getName());
                throw new NullArgsException(joinPoint.getSignature().getName());
            }
        }
    }

    @Before("ServiceExceptionPointCut()")
    public void ValidationServiceBefore(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        for (Object arg : args) {
            if(arg instanceof StudentDTO studentDTO) {
                StudentDTONullValidation(studentDTO, joinPoint);
            }
            if(arg instanceof GroupDTORequest groupDTORequest) {
                validateNotNull(groupDTORequest.getNumber(),"Group number", joinPoint);
                validateNotNull(groupDTORequest.getDepartment(), "Group department", joinPoint);
                validateNotNull(groupDTORequest.getStudents(), "Students list", joinPoint);
                if(groupDTORequest.getStudents().isEmpty()) throw new InvalidArgsException("Students list cannot be empty");
                groupDTORequest.getStudents().forEach(studentDTO -> StudentDTONullValidation(studentDTO, joinPoint));
            }
            if(arg instanceof String str) {
                if(str.trim().isEmpty()) {
                    log.warn("InvalidArgsException in {}", joinPoint.getSignature().getName());
                    throw new InvalidArgsException("String arg is empty");}
            }
        }
    }

    @Around("execution(* org.example.newpashaapp.repository.GroupRepository.findGroupByNumber(String))")
    public Object ValidateGroupRepositoryResult(ProceedingJoinPoint joinPoint) throws Throwable {
        Object result = joinPoint.proceed();
        if(result == null) {
            log.warn("Group not found Exception with request: {}", joinPoint.getArgs());
            throw new GroupNotFoundException(Arrays.toString(joinPoint.getArgs()));
        }
        return result;
    }

    @Around("execution(* org.example.newpashaapp.repository.StudentRepository.findStudent(..))")
    public Object ValidateStudentRepositoryResult(ProceedingJoinPoint joinPoint) throws Throwable {
    Object result = joinPoint.proceed();
    if(result == null) {
       log.warn("Student not found exception with request: {}", Arrays.toString(joinPoint.getArgs()));
       throw new StudentNotFoundException(Arrays.toString(joinPoint.getArgs()));
    }
    return result;
    }

    private void StudentDTONullValidation(StudentDTO studentDTO, JoinPoint joinPoint){
        validateNotNull(studentDTO.getName(), "Student name", joinPoint);
        validateNotNull(studentDTO.getSurname(), "Student surname", joinPoint);
        validateNotNull(studentDTO.getEnrollmentDate(), "Student enrollmentDate",joinPoint);
    }

    private void validateNotNull(Object value, String fieldName, JoinPoint joinPoint) {
        String message = fieldName.concat(" is required");
        if(value == null) {
            log.warn("NullFieldDataException in {}: {}", joinPoint.getSignature().getName(),message);
            throw new NullFieldDataException(message);
        }
    }
}
