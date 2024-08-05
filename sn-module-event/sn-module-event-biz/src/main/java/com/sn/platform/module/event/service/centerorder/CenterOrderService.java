package com.sn.platform.module.event.service.centerorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.controller.admin.centerorder.vo.*;
import com.sn.platform.module.event.dal.dataobject.centerorder.CenterOrderDO;
import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 事件中心 Service 接口
 *
 * @author ZHH
 */
public interface CenterOrderService {

    /**
     * 创建事件中心
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createCenterOrder(@Valid CenterOrderCreateReqVO createReqVO);

    /**
     * 更新事件中心
     *
     * @param updateReqVO 更新信息
     */
    void updateCenterOrder(@Valid CenterOrderUpdateReqVO updateReqVO);

    /**
     * 删除事件中心
     *
     * @param id 编号
     */
    void deleteCenterOrder(String id);

    /**
    * 批量删除事件中心
    * @param ids ids
    */
    void deleteBatchCenterOrder(Set<String> ids);

    /**
     * 获得事件中心
     *
     * @param id 编号
     * @return 事件中心
     */
    CenterOrderDO getCenterOrder(String id);

    /**
     * 获得事件中心列表
     *
     * @param ids 编号
     * @return 事件中心列表
     */
    List<CenterOrderDO> getCenterOrderList(Collection<String> ids);

    /**
     * 获得事件中心分页
     *
     * @param pageReqVO 分页查询
     * @return 事件中心分页
     */
    PageResult<CenterOrderDO> getCenterOrderPage(CenterOrderPageReqVO pageReqVO);

    /**
     * 获得事件中心列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 事件中心列表
     */
    List<CenterOrderDO> getCenterOrderList(CenterOrderExportReqVO exportReqVO);

    /**
     * 统计近日，月，年事件个数统计
     */
    List<Map<String, Object>> statisticsCountEventDate(Long userId, String dateType);

    /**
     * 统计近日，月，年事件类型统计
     * @param userId 用户id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param statusCodes 时间状态逗号分隔
     * @author ZHH
     */
    List<Map<String, Object>> statisticsEventTypeByDate(Long userId, String startTime, String endTime, String statusCodes);

    /**
     * 统计近日，月，年事件状态统计
     * @param userId 用户id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param eventType 事件类型
     * @author ZHH
     */
    List<Map<String, Object>> statisticsEventByDate(Long userId, String startTime, String endTime,Integer eventType);

    /**
    * 查询待处理事件统计
    * @return {@link CenterOrderCounterVO}
    * @author ZHH
    */
    CenterOrderCounterVO toDoEventCount();

    /**
     * <h2>根据所有时间段获取所有待办总数</h2>
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param statusCodes 事件状态逗号隔开
     * @param eventType 事件类型
     * @return 所有待办总数
     */
    BigDecimal countTotalByTimeSpan(String startTime, String endTime, String statusCodes, Integer eventType);

    /**
    * 查询日均已办/待办/处理中
    * @param statusCodes 状态
    * @return {@link BigDecimal}
    * @author ZHH
    */
    BigDecimal selectAvgByDay(String statusCodes);
    /**
    * 事件趋势
    * @param dateType  year/month/week/day
    * @param startTime  开始时间
    * @param endTime  结束时间
    * @return {@link CenterOrderTrendVO}
    * @author ZHH
    */
    CenterOrderTrendVO overviewEventTrends(String dateType, String startTime, String endTime);


    /**
    * 根据时间段获取发起部门前五
    * @param dateType year/month/week/day
	* @param startTimeTemp 开始时间
	* @param endTimeTemp 结束时间
	* @param eventType 事件类型
    * @author ZHH
    */
    List<Map<String, Object>> selectTotalByTimeSpanTop(String dateType, String startTimeTemp, String endTimeTemp, Integer eventType);

    /**
     * 新增事件left/AI告警事件middle/隐患处理事件right
     * @param dateType  year/month/week/day
     * @param status  状态
     * @param eventType  事件类型
     * @return {@link CenterOrderTopVO}
     * @author ZHH
     */
    CenterOrderTopVO overviewEventTop(String dateType,  String status, String eventType);

    /**
     * 更新事件中心
     *
     * @param updateReqVO 更新信息
     */
    void updateCenterOrderApi(@Valid CenterOrderUpdateReqVO updateReqVO);

    /**
     * 根据业务更新事件
     *
     * @param updateReqVO 更新信息
     */
    void updateBusiness(CenterOrderUpdateReqVO updateReqVO);

    /**
    * 根据id查询对应业务的数据
    * @param id id
    * @return {@link Object}
    * @author ZHH
    */
    Object eventBusinessFind(String id);
    /**
     * bim获取工单统计
     * @param
     * @return {@link Object}
     * @author Lg
     */
    List<OrderStatusByTodayRespVO> getOrderByToday();
    /**
     * bim获取工单类型
     * @param
     * @return {@link Object}
     * @author Lg
     */
    List<OrderTypeByTodayRespVO> getOrderTypeByToday();
    /**
     * bim今日工单状态
     * @param
     * @return {@link Object}
     * @author Lg
     */
    CenterOrderVerticalRespVO getOrderVerticalChart();
    /**
     * bim今日工单列表
     * @param
     * @return {@link Object}
     * @author Lg
     */
    List<CenterOrderListChartRespVO> getOrderListChart();
    /**
     * bim近7天工单趋势
     * @param
     * @return {@link Object}
     * @author Lg
     */
    CenterOrderServenDayRespVO getOrderTrendServenDay();
    /**
     * bim近一年工单统计
     * @param
     * @return {@link Object}
     * @author Lg
     */
    CenterOrderTrendYearRespVO getOrderTrendYear();

    void sendEventBusinessMessage(CenterOrderBusinessReqDTO dto);
}
