package com.sn.platform.module.cockpit.service.cockpit;

import com.sn.platform.module.cockpit.controller.admin.cockpit.vo.*;

import java.time.LocalDateTime;

/**
 * <h1>驾驶舱 - 生产安全事件统计</h1>
 * @author laona
 * @since 2023/12/5
 */
public interface CockpitRiskService {
    /**
     * 通过时间获取检查任务统计信息
     * @param today 时间
     * @return 检查任务统计信息
     */
    InspectRecordTaskRespVO countInspectTaskByTime(LocalDateTime[] today);
    
    VulnerabilityHandlingRespVO countVulnerabilityHandlingByTime(LocalDateTime[] today);
    
    InspectRecordQuestionRateRespVO countInspectQuestionRateByTime(LocalDateTime[] today);
    
    CasualPhotoRespVO countCasualPhotoByTime(LocalDateTime[] today);
    
    VulnerabilityRecordOutOfDateRespVO countVulnerabilityReformOutOfDate();
    
    VulnerabilityRecordRespVO countVulnerabilityExecuteStateByTime(LocalDateTime[] today);
}
