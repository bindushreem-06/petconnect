package com.example.petconnect.idempotency;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class IdempotencyInterceptor implements HandlerInterceptor {

    private final IdempotencyService idempotencyService;

    public IdempotencyInterceptor(IdempotencyService idempotencyService) {
        this.idempotencyService = idempotencyService;
    }

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        if (!(handler instanceof HandlerMethod method)) {
            return true;
        }

        Idempotent annotation =
                method.getMethodAnnotation(Idempotent.class);

        if (annotation == null) {
            return true;
        }

        String key = request.getHeader("Idempotency-Key");

        if (key == null || key.isBlank()) {
            response.sendError(400, "Idempotency-Key header required");
            return false;
        }

        if (idempotencyService.isProcessed(key)) {
            response.sendError(409, "Duplicate request");
            return false;
        }

        idempotencyService.markProcessed(key);

        return true;
    }
}