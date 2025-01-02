package com.sn.platform.module.security.service.job;

/**
 * @author 94427
 * @version 1.0
 * @description: 同步租户id job Service接口类
 * @date 2025/1/2
 */
public interface SynchronizeTenantIdService {

    /**
     * 同步人员通行记录的租户信息
     */
    void synchronizeTenantIdJob();
}
