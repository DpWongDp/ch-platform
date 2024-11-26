package com.sn.platform.module.cockpit.controller.admin.integrative;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp.*;
import com.sn.platform.module.cockpit.service.Integrative.IntegrativeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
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
    public CommonResult<IntegrativeGroupSigningRespVO> getGroupSigning(){
        return success(integrativeService.getSigningContract());
    }

    @GetMapping("/get/group/lease")
    @Operation(summary = "集团侧-获取租赁合同指标")
    public CommonResult<IntegrativeGroupLeaseAndSaleRespVO> getGroupLease(){
        return success(integrativeService.getLeaseContract());
    }

    @GetMapping("/get/group/sale")
    @Operation(summary = "集团侧-获取销售合同指标")
    public CommonResult<IntegrativeGroupLeaseAndSaleRespVO> getGroupSale(){
        return success(integrativeService.getSaleContract());
    }

    @GetMapping("/get/group/property")
    @Operation(summary = "集团侧-获取物业经营租赁信息")
    public CommonResult<IntegrativeGroupPropertyRespVO> getGroupProperty(){
        return success((integrativeService.getPropertyInformation()));
    }

    @GetMapping("/get/group/engineer")
    @Operation(summary = "集团侧-获取工程项目信息")
    public CommonResult<IntegrativeGroupEngineeringRespVO> getGroupEngineer(Long tenantId){
        if (ObjectUtil.isNull(tenantId)){
            //如果没传，默认查全部
            return success(integrativeService.getGroupEngineer());
        }else{
            //传了就查单一园区
            return success(integrativeService.getParkEngineer(tenantId));
        }
    }

    @GetMapping("/get/group/land")
    @Operation(summary = "集团侧-获取土地空间信息")
    public CommonResult<List<IntegrativeGroupLandRespVO>> getGroupLand(Long tenantId){
        return success(integrativeService.getGroupLand(tenantId));
    }

    @GetMapping("/get/park/land")
    @Operation(summary = "园区侧-获取土地空间信息")
    public CommonResult<List<IntegrativeGroupLandRespVO>> getParkLand(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("园区侧-获取土地空间信息-请求头未携带租户信息！");
        }
        return success(integrativeService.getGroupLand(TenantContextHolder.getTenantId()));
    }

    @GetMapping("/get/park/engineer")
    @Operation(summary = "园区侧-获取工程项目管理信息")
    public CommonResult<IntegrativeGroupEngineeringRespVO> getParkEngineer(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("园区侧-获取工程项目管理信息-请求头未携带租户信息！");
        }
        return success(integrativeService.getParkEngineer(TenantContextHolder.getTenantId()));
    }

    @GetMapping("/get/park/contract")
    @Operation(summary = "园区侧-获取智慧招商信息")
    public CommonResult<IntegrativeParkContractRespVO> getParkContract(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("园区侧-获取智慧招商信息-请求头未携带租户信息！");
        }
        return success(integrativeService.getParkContract());
    }

    @GetMapping("/get/park/property")
    @Operation(summary = "园区侧-获取物业运营信息")
    public CommonResult<IntegrativeParkPropertyRespVO> getParkProperty(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("园区侧-获取物业运营信息-请求头未携带租户信息！");
        }
        return success(integrativeService.getParkProperty());
    }

    @GetMapping("/get/park/operational")
    @Operation(summary = "园区侧-获取运营分析信息")
    public CommonResult<IntegrativeParkOperationalRespVO> getParkOperational(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("园区侧-获取运营分析信息-请求头未携带租户信息！");
        }
        return success(integrativeService.getParkOperational());
    }

}
