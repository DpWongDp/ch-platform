package com.sn.platform.module.maintenance.service.templatereport;

import com.sn.platform.module.maintenance.service.templatereport.dto.TemplateOrderStatisticsResultDTO;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 保养工单报表 Service 接口类
 * @date 2024/10/31
 */
public interface TemplateReportService {

    /**
     * 根据状态获取工单总数
     * 需要统计出：已处理数，未处理数，总数
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计结果
     */
    List<TemplateOrderStatisticsResultDTO> getStatusTotal(LocalDateTime startTime, LocalDateTime endTime);

}
