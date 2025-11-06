package com.sn.platform.module.rule.util;

import org.slf4j.MDC;

/**
 * MDC追踪ID上下文工具类
 * 与SkyWalking和Logback集成，实现全局日志追踪ID织入
 */
public class TraceIdContext {

    private static final String TRACE_ID_KEY = "traceId";

    /**
     * 设置追踪ID到MDC上下文
     *
     * @param traceId 追踪ID
     */
    public static void setTraceId(String traceId) {
        MDC.put(TRACE_ID_KEY, traceId);
    }

    /**
     * 获取当前线程的追踪ID
     *
     * @return 追踪ID
     */
    public static String getTraceId() {
        return MDC.get(TRACE_ID_KEY);
    }

    /**
     * 清除MDC中的追踪ID
     */
    public static void clear() {
        MDC.remove(TRACE_ID_KEY);
    }

    /**
     * 清除所有MDC内容
     */
    public static void clearAll() {
        MDC.clear();
    }
}
