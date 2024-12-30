package com.sn.platform.module.security.job;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.module.security.service.visitrecord.VisitorVisitRecordSyncService;
import com.sn.platform.module.security.service.visitrecord.VisitorVisitRecordSyncServiceImpl;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 同步访客记录任务类
 * @date 2024/12/30
 */
@Slf4j
@Component
public class SynchronizeVisitorRecordJob {

    @Resource
    private VisitorVisitRecordSyncService syncService;

    @Resource
    private TenantApi tenantApi;

    /**
     * 定时任务：人员通行记录中的访客记录同步到访客记录表中
     * 执行频率：每3小时同步一次，每次只同步本月及上一月的记录
     * cron：0 0 0/3 * * ?
     */
    @XxlJob("synchronizeVisitorRecord")
    public void synchronizeVisitorRecord(){
        log.info("-->开始同步访客记录,当前时间:[{}]", LocalDateTime.now());
        //分租户查
        //查所有租户
        List<TenantSimpleRespDTO> tenantList = tenantApi.getTenantList().getCheckedData();
        if (CollUtil.isEmpty(tenantList)) {
            return;
        }
        tenantList.forEach(tenant -> syncService.synchronizeByTenant(tenant.getId()));
        log.info("-->同步访客记录完成！当前时间:[{}]", LocalDateTime.now());
    }
}
