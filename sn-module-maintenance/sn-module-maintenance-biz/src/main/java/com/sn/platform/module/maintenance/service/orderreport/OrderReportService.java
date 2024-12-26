package com.sn.platform.module.maintenance.service.orderreport;

import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.req.OrderStatisticsReqVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.req.ParkOrderTrendReqVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.HomeRepairDayCountRespVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.ParkOrderStatisticsRespVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.ParkOrderTrendRespVO;
import com.sn.platform.module.maintenance.service.orderreport.dto.OrderStatisticsResultDTO;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工单报表 Service 接口类
 * @date 2024/10/31
 */
public interface OrderReportService {

    /**
     * 根据状态获取工单总数
     * 需要统计出：已处理数，未处理数，总数
     * @param reqVO 查询请求对象
     * @return 统计结果
     */
    List<OrderStatisticsResultDTO> getStatusTotal(OrderStatisticsReqVO reqVO);

    /**
     * 获取保养/巡检/报修工单已完成数/未完成数/总数
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 三种工单的统计结果
     */
    List<ParkOrderStatisticsRespVO> getAllTypeTotal(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 获取保养/巡检/报修工单总数趋势
     * @param reqVO 请求参数(包括开始时间、结束时间、时间间隔、工单类型)
     * @return 某种工单的统计结果
     */
    List<ParkOrderTrendRespVO> getOrderTrend(ParkOrderTrendReqVO reqVO);

    /**
     * 今日及昨日报事报修总数统计
     * @return 统计结果
     */
    HomeRepairDayCountRespVO countRepairOrderHome();

}
