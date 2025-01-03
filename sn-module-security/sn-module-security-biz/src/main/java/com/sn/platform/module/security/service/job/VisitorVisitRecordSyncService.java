package com.sn.platform.module.security.service.job;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 访客记录同步Service 接口类
 * @date 2024/12/30
 */
public interface VisitorVisitRecordSyncService {

    /**
     * 根据租户同步
     * @param tenantId 租户id
     */
    void synchronizeByTenant(Long tenantId);

}
