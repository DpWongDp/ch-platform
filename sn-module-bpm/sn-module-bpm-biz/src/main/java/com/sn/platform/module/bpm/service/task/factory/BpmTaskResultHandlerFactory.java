package com.sn.platform.module.bpm.service.task.factory;

import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import com.sn.platform.module.bpm.service.task.handler.BizHandler;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * <H1>任务结果处理对象持有者</H1>
 * @author laona
 * @since 2023/11/2
 */
@Component
public class BpmTaskResultHandlerFactory implements BeanPostProcessor {

    private static final Map<BpmTaskEventTypeEnum, BizHandler> HOLDER = new ConcurrentHashMap<>(16);


    /**
     * <h2>将业务处理方法(由 rpc 调用)注入到 {@see com.sn.platform.module.bpm.service.task.factory.BpmTaskResultHandlerFactory#HOLDER} 对象中 </h2>
     * @param bean bean 对象
     * @param beanName bean 对象名
     */
    @Override
    public Object postProcessAfterInitialization(@NotNull Object bean, @NotNull String beanName) throws BeansException {
        if(bean instanceof BizHandler){
            BpmTaskResultHandlerFactory.register(BpmTaskEventTypeEnum.RISK_CASUAL_PHOTO_TASK, (BizHandler) bean);
        }

        return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
    }

    public static void register(BpmTaskEventTypeEnum eventType, BizHandler bizHandler) {
        if (!HOLDER.containsKey(eventType)) {
            HOLDER.put(eventType, bizHandler);
        }
    }

    public static BizHandler getHolder(BpmTaskEventTypeEnum eventType) {
        return HOLDER.getOrDefault(eventType, null);
    }
}
