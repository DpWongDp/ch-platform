package com.sn.platform.module.cockpit.service.Integrative;

import com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp.IntegrativeGroupContractRespVO;
import com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp.IntegrativeGroupOverviewRespVO;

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
    IntegrativeGroupContractRespVO getSigningContract();

    /**
     * 集团侧-获取租赁合同指标
     * @return 租赁指标信息
     */
    IntegrativeGroupContractRespVO getLeaseContract();

    /**
     * 集团侧-获取销售合同指标
     * @return 销售指标信息
     */
    IntegrativeGroupContractRespVO getSaleContract();

}
