package com.example.ehr.util;

import org.slf4j.MDC;

import java.util.UUID;

public final class LoggingUtils {
    private LoggingUtils() {}
    public static final String CORRELATION_ID = "corrId";

    public static void withCorrelationId(Runnable runnable) {
        String id = UUID.randomUUID().toString();
        MDC.put(CORRELATION_ID, id);
        try {
            runnable.run();
        } finally {
            MDC.remove(CORRELATION_ID);
        }
    }
}