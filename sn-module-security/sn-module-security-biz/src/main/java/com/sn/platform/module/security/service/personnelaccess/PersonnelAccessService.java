package com.sn.platform.module.security.service.personnelaccess;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessCountReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessPageReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessStatisticsReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessCountRespVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessRespVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessTenantCountRespVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessTrendRespVO;
import com.sn.platform.module.security.service.personnelaccess.BO.PersonnelAccessHistogramReqBO;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行Service接口
 * @date 2024/11/7
 */
public interface PersonnelAccessService {

    /**
     * 分页获取人员通行记录
     * @param reqVO 分页请求对象
     * @return 分页响应对象
     */
    PageResult<PersonnelAccessRespVO> getRecordPage(PersonnelAccessPageReqVO reqVO);

    /**
     * 今日人流量统计
     * @param categoryCode 产品分类code
     * @param enterDeviceIds 入园设备Ids
     * @param exitDeviceIds 出园设备Ids
     * 如果没有入园出园其中一个没有则直接返回全部
     * @return 统计数据(包括进园人数、出园人数和总数)
     */
    PersonnelAccessCountRespVO countTodayTotal(String categoryCode, String enterDeviceIds, String exitDeviceIds);

    /**
     * 统计24小时人流量变化趋势
     * @param enterDeviceIds 入园设备Ids
     * @param exitDeviceIds 出园设备Ids
     * 如果没有入园出园其中一个没有则直接返回全部
     * @param categoryCode 产品分类code
     * @return 统计信息
     */
    List<PersonnelAccessTrendRespVO> countDayTrend(String categoryCode, String enterDeviceIds, String exitDeviceIds);

    /**
     * 近一年入园人数统计
     * @param categoryCode 产品分类code
     * @param enterDeviceIds 入园设备Ids
     * @return 统计信息
     */
    List<PersonnelAccessTrendRespVO> countYearTrend(String categoryCode, String enterDeviceIds);

    /**
     * 获取日期直方图数据集合
     * @param reqBO 请求对象(包括:时间间隔类型、开始时间、结束时间、产品分类code、通行类型、产品类型)
     * @return 日期直方图数据集合
     */
    List<PersonnelAccessTrendRespVO> getHistogramDataList(PersonnelAccessHistogramReqBO reqBO);

    /**
     * 获取每个租户的进出园数量
     * @param reqVO 时间范围
     * @return 统计结果
     */
    List<PersonnelAccessTenantCountRespVO> countTotalByTenant(PersonnelAccessCountReqVO reqVO);

    /**
     * 获取当前租户的进出园数量
     * @param reqVO 时间范围
     * @return 统计结果
     */
    PersonnelAccessTenantCountRespVO countTotalPark(PersonnelAccessCountReqVO reqVO);

    /**
     * 获取当前租户的进出园数据趋势
     * @param reqVO 时间范围、统计维度
     * @return 趋势统计结果
     */
    List<PersonnelAccessTrendRespVO> statisticsTrendPark(PersonnelAccessStatisticsReqVO reqVO);

}
