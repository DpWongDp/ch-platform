package com.sn.platform.module.maintenance.service.report;

import com.sn.platform.module.maintenance.controller.admin.report.vo.OrderStatisticsReqVO;
import com.sn.platform.module.maintenance.service.report.dto.OrderStatisticsResultDTO;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工单报表 Service 接口类
 * @date 2024/10/31
 */
public interface ReportService {

    /**
     * 根据状态获取工单总数
     * 需要统计出：已处理数，未处理数，总数
     * @param reqVO 查询请求对象
     * @return 统计结果
     */
    List<OrderStatisticsResultDTO> getStatusTotal(OrderStatisticsReqVO reqVO);

}
