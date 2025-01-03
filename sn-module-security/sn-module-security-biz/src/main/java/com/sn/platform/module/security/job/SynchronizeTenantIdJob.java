package com.sn.platform.module.security.job;

import com.sn.platform.module.security.service.job.SynchronizeTenantIdService;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 同步租户id job(人员通行es)
 * @date 2024/12/31
 */
@Slf4j
@Component
public class SynchronizeTenantIdJob {

    @Resource
    private SynchronizeTenantIdService synchronizeTenantIdService;

    /**
     * 同步租户id
     * 一般不开启，只是为了修复原先文档结构设计不当问题，补充租户id字段
     */
    @XxlJob("synchronizeTenantIdJob")
    public void synchronizeTenantIdJob() {
        log.info("-->开始同步人员通行租户id，当前时间:[{}]", LocalDateTime.now());
        synchronizeTenantIdService.synchronizeTenantIdJob();
        log.info("-->同步人员通行租户id结束，当前时间:[{}]", LocalDateTime.now());
    }
}
