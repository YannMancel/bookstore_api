package com.mancel.yann.bookstore_api.observability;

import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import org.aspectj.lang.ProceedingJoinPoint;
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
        Observation observation = Observation.createNotStarted("usecase.execute", registry)
                .lowCardinalityKeyValue("usecase.class", joinPoint.getSignature().getDeclaringType().getSimpleName())
                .lowCardinalityKeyValue("usecase.method", joinPoint.getSignature().getName())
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
