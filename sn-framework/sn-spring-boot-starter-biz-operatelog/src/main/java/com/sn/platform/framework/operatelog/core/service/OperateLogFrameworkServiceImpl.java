package com.sn.platform.framework.operatelog.core.service;

import cn.hutool.json.JSONUtil;
import com.sn.platform.module.system.api.logger.OperateLogApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;

/**
 * 操作日志 Framework Service 实现类
 *
 * 基于 {@link OperateLogApi} 远程服务，记录操作日志
 *
 * @author ""
 */
@Slf4j
@RequiredArgsConstructor
public class OperateLogFrameworkServiceImpl implements OperateLogFrameworkService {

    private final OperateLogApi operateLogApi;

    @Override
    @Async
    public void createOperateLog(OperateLog operateLog) {
        // 2024年6月28日: 移除日志实际保存类
        // OperateLogCreateReqDTO reqDTO = BeanUtil.copyProperties(operateLog, OperateLogCreateReqDTO.class);
        // operateLogApi.createOperateLog(reqDTO);
        if (log.isDebugEnabled()) {
            log.debug("[OperateLogFrameworkServiceImpl] createOperateLog: [{}]", JSONUtil.toJsonStr(operateLog));
        }
    }

}
