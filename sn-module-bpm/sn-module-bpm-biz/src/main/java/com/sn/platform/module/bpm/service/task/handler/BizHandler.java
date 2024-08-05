package com.sn.platform.module.bpm.service.task.handler;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import com.sn.platform.module.bpm.service.task.factory.BpmTaskResultHandlerFactory;

/**
 * <h1>工作流处理结果后，对应业务处理器抽象类</h1>
 * !!! 继承当前类的实例方法必须要添加到 {@link BpmTaskResultHandlerFactory#postProcessAfterInitialization} 方法中
 * !!! 继承当前类的实例方法必须要添加到 {@link BpmTaskResultHandlerFactory#postProcessAfterInitialization} 方法中
 * !!! 继承当前类的实例方法必须要添加到 {@link BpmTaskResultHandlerFactory#postProcessAfterInitialization} 方法中
 * @author laona
 * @since 2023/11/2
 */
public abstract class BizHandler {

    abstract boolean handler(TaskRespResultDTO result);

    abstract BpmTaskEventTypeEnum getEventType();

    public boolean handle(TaskRespResultDTO result){
        if(ObjectUtil.isNull(getEventType())){
            throw new UnsupportedOperationException("需要重写此方法");
        }
        return this.handler(result);
    }
}
