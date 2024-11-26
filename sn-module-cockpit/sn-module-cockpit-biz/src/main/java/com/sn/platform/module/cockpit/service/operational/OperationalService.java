package com.sn.platform.module.cockpit.service.operational;

import com.sn.platform.module.cockpit.controller.admin.operational.vo.resp.OperationalGroupLeaseOrSaleRespVO;
import com.sn.platform.module.cockpit.controller.admin.operational.vo.resp.OperationalGroupSigningRespVO;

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

}
