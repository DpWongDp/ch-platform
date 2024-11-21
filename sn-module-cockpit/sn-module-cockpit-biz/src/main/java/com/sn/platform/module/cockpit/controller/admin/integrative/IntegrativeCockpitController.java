package com.sn.platform.module.cockpit.controller.admin.integrative;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp.IntegrativeGroupContractRespVO;
import com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp.IntegrativeGroupOverviewRespVO;
import com.sn.platform.module.cockpit.service.Integrative.IntegrativeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱Controller类
 * @date 2024/11/21
 */
@Tag(name = "驾驶舱-综合驾驶舱报表")
@RestController
@RequestMapping("/cockpit/integrative")
public class IntegrativeCockpitController {

    @Resource
    private IntegrativeService integrativeService;

    @GetMapping("/get/group/overview")
    @Operation(summary = "集团侧-获取集团概况")
    public CommonResult<IntegrativeGroupOverviewRespVO> getGroupOverview(){
        return success(integrativeService.getGroupOverview());
    }

    @GetMapping("/get/group/signing")
    @Operation(summary = "集团侧-获取签约指标信息")
    public CommonResult<IntegrativeGroupContractRespVO> getSigningContract(){
        return success(integrativeService.getSigningContract());
    }

    @GetMapping("/get/group/lease")
    @Operation(summary = "集团侧-获取租赁合同指标")
    public CommonResult<IntegrativeGroupContractRespVO> getLeaseContract(){
        return success(integrativeService.getLeaseContract());
    }

    @GetMapping("/get/group/sale")
    @Operation(summary = "集团侧-获取销售合同指标")
    public CommonResult<IntegrativeGroupContractRespVO> getSaleContract(){
        return success(integrativeService.getSaleContract());
    }


}
