package com.sn.platform.module.cockpit.service.Integrative;

import com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp.*;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱Service接口
 * @date 2024/11/21
 */
public interface IntegrativeService {

    /**
     * 集团侧-获取集团概况
     * @return 集团信息
     */
    IntegrativeGroupOverviewRespVO getGroupOverview();

    /**
     * 集团侧-获取签约指标信息
     * @return 签约指标信息
     */
    IntegrativeGroupSigningRespVO getSigningContract();

    /**
     * 集团侧-获取租赁合同指标
     * @return 租赁指标信息
     */
    IntegrativeGroupLeaseAndSaleRespVO getLeaseContract();

    /**
     * 集团侧-获取销售合同指标
     * @return 销售指标信息
     */
    IntegrativeGroupLeaseAndSaleRespVO getSaleContract();

    /**
     * 集团侧-获取物业经营租赁信息
     * @return 租赁指标信息
     */
    IntegrativeGroupPropertyRespVO getPropertyInformation();

    /**
     * 集团侧-获取工程项目信息(所有园区)
     * @return 工程项目信息
     */
    IntegrativeGroupEngineeringRespVO getGroupEngineer();

    /**
     * 获取单一园区工程项目信息
     * @param tenantId 租户id
     * @return 工程项目信息
     */
    IntegrativeGroupEngineeringRespVO getParkEngineer(Long tenantId);

    /**
     * 集团侧-获取土地空间信息
     * @param tenantId 租户id
     * @return 土地空间信息
     */
    List<IntegrativeGroupLandRespVO> getGroupLand(Long tenantId);

    /**
     * 园区侧-获取智慧招商信息
     * @return 信息
     */
    IntegrativeParkContractRespVO getParkContract();

    /**
     * 园区侧-获取物业运营信息
     * @return 信息
     */
    IntegrativeParkPropertyRespVO getParkProperty();

    /**
     * 园区侧-获取运营分析信息
     * @return 信息
     */
    IntegrativeParkOperationalRespVO getParkOperational();

}
