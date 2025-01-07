package com.sn.platform.module.security.service.visitrecord;

import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.HomeVisitRecordDayRespVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitReportReqVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitReportRespVO;

import java.math.BigDecimal;
import java.util.List;

/**
 * 访客报表服务接口
 *
 * 提供统计访客数据和分析预约原因的服务
 */
public interface VisitorVisitReportService {

    /**
     * 根据租户和时间维度统计预约人数和到访人数
     *
     * @param vo 请求对象，包含租户信息和时间维度
     * @return 预约人数和到访人数的统计数据列表
     */
    List<VisitorVisitReportRespVO> statisticsVisitor(VisitorVisitReportReqVO vo);

    /**
     * 根据租户和时间维度分析预约原因类型
     *
     * @param vo 请求对象，包含租户信息和时间维度
     * @return 每种预约原因类型的统计数据，以键值对形式返回，键为原因类型名称，值为该类型的预约数量
     */
    List<KeyValue<String, BigDecimal>> analysisAppointmentByReasonType(VisitorVisitReportReqVO vo);

    /**
     * 统计今日及昨日到访信息
     * @return 统计信息
     */
    HomeVisitRecordDayRespVO statisticsVisitRecordHome();

    /**
     * 根据通行位置统计访客记录数
     * @param passAddress 通行位置
     * @return 统计信息
     */
    Long countRecord(String passAddress);
}