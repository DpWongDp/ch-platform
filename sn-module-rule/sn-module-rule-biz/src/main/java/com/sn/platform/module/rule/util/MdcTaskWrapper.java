package com.sn.platform.module.rule.util;

import org.slf4j.MDC;
import java.util.Map;
import java.util.concurrent.Callable;

/**
 * MDC上下文传递工具类
 * 用于在异步任务中保留MDC上下文（如traceId）
 */
public class MdcTaskWrapper {

    /**
     * 包装Runnable任务，保留MDC上下文
     *
     * @param runnable 原始任务
     * @return 包装后的任务
     */
    public static Runnable wrap(Runnable runnable) {
        Map<String, String> mdcContext = MDC.getCopyOfContextMap();
        return () -> {
            if (mdcContext != null) {
                MDC.setContextMap(mdcContext);
            }
            try {
                runnable.run();
            } finally {
                MDC.clear();
            }
        };
    }

    /**
     * 包装Callable任务，保留MDC上下文
     *
     * @param callable 原始任务
     * @param <T> 返回值类型
     * @return 包装后的任务
     */
    public static <T> Callable<T> wrap(Callable<T> callable) {
        Map<String, String> mdcContext = MDC.getCopyOfContextMap();
        return () -> {
            if (mdcContext != null) {
                MDC.setContextMap(mdcContext);
            }
            try {
                return callable.call();
            } finally {
                MDC.clear();
            }
        };
    }
}

