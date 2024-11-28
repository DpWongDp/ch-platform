package com.sn.platform.module.cockpit.service.operational;

import com.sn.platform.module.cockpit.controller.admin.operational.vo.resp.*;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱接口
 * @date 2024/11/26
 */
public interface OperationalService {

    /**
     * 集团侧-获取各租户招商签约指标详情
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 信息
     */
    OperationalGroupSigningRespVO getGroupSigning(String startTime,String endTime);

    /**
     * 集团侧-获取各租户租赁合同指标详情
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 信息
     */
    OperationalGroupLeaseOrSaleRespVO getGroupLease(String startTime, String endTime);

    /**
     * 集团侧-获取各租户销售合同指标详情
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 信息
     */
    OperationalGroupLeaseOrSaleRespVO getGroupSave(String startTime,String endTime);

    /**
     * 获取招商分析信息
     * @return 信息
     */
    OperationalGroupAreaRespVO getGroupArea();

    /**
     * 获取租金收缴情况(本月)
     * @return 信息
     */
    OperationalGroupRentRespVO getGroupRentMonth();

    /**
     * 获取租金收缴情况(本年截至当前月)
     * @return 信息
     */
    OperationalGroupRentRespVO getGroupRentYear();

    /**
     * 获取应收费用占比
     * @param tenantId 租户id(本平台)
     * @return 信息
     */
    OperationalGroupReceivableRatioRespVO getGroupReceivableRatio(Long tenantId);

    /**
     * 获取租金回收TOP10
     * @return 信息
     */
    List<OperationalRentTopRespVO> getGroupRentTop();

    /**
     * 获取招商总览信息
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 信息
     */
    OperationalParkContractRespVO getParkContract(String startTime, String endTime);

    /**
     * 获取运营总览信息
     * @return 信息
     */
    OperationalParkOverviewRespVO getParkOverview();

    /**
     * 获取收缴分析信息
     * @return 信息
     */
    OperationalParkCollectionRespVO getParkCollection();

    /**
     * 获取转化漏斗信息
     * @return 信息
     */
    OperationalParkFunnelRespVO getParkFunnel();

    /**
     * 获取房源流转信息
     * @return 信息
     */
    OperationalParkTurnoverRespVO getParkTurnover();

}
