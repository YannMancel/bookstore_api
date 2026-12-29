package com.mancel.yann.bookstore_api.observability;

import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OpenTelemetryAspect {

    private final ObservationRegistry registry;

    public OpenTelemetryAspect(ObservationRegistry registry) {
        this.registry = registry;
    }

    @Around("execution(* com.mancel.yann.bookstore_api.*.useCases..*(..))")
    public @Nullable Object observeUseCaseMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        return observeMethod(joinPoint, "useCase");
    }

    @Around("execution(* com.mancel.yann.bookstore_api.*.repositories..*(..))")
    public @Nullable Object observeRepositoryMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        return observeMethod(joinPoint, "repository");
    }

    private @Nullable Object observeMethod(ProceedingJoinPoint joinPoint, String label) throws Throwable {
        Signature signature = joinPoint.getSignature();
        Observation observation = Observation.createNotStarted(label, registry)
                .lowCardinalityKeyValue(label + ".class", signature.getDeclaringType().getSimpleName())
                .lowCardinalityKeyValue(label + ".method", signature.getName())
                .start();
        try (Observation.Scope ignored = observation.openScope()) {
            return joinPoint.proceed();
        } catch (Throwable error) {
            observation.error(error);
            throw error;
        } finally {
            observation.stop();
        }
    }
}
