package com.sn.platform.module.cockpit.controller.admin.operational;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.controller.admin.operational.vo.resp.*;
import com.sn.platform.module.cockpit.service.operational.OperationalService;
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
 * @description: 运营驾驶舱Controller类
 * @date 2024/11/21
 */
@Tag(name = "驾驶舱-运营驾驶舱报表")
@RestController
@RequestMapping("/cockpit/operational")
public class OperationalCockpitController {

    @Resource
    private OperationalService operationalService;

    @GetMapping("/get/group/signing")
    @Operation(summary = "运营驾驶舱(集团侧)-获取各租户招商签约指标详情")
    public CommonResult<OperationalGroupSigningRespVO> getGroupSigning(String startTime,String endTime){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取各租户招商签约指标详情-请求头未携带租户信息！");
        }
        return success(operationalService.getGroupSigning(startTime,endTime));
    }

    @GetMapping("/get/group/lease")
    @Operation(summary = "运营驾驶舱(集团侧)-获取各租户租赁合同指标详情")
    public CommonResult<OperationalGroupLeaseOrSaleRespVO> getGroupLease(String startTime,String endTime){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取各租户租赁合同指标详情-请求头未携带租户信息！");
        }
        return success(operationalService.getGroupLease(startTime,endTime));
    }

    @GetMapping("/get/group/save")
    @Operation(summary = "运营驾驶舱(集团侧)-获取各租户销售合同指标详情")
    public CommonResult<OperationalGroupLeaseOrSaleRespVO> getGroupSave(String startTime,String endTime){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取各租户租赁合同指标详情-请求头未携带租户信息！");
        }
        return success(operationalService.getGroupSave(startTime,endTime));
    }

    @GetMapping("/get/group/area")
    @Operation(summary = "运营驾驶舱(集团侧)-获取招商分析详情")
    public CommonResult<OperationalGroupAreaRespVO> getGroupArea(){
        return success(operationalService.getGroupArea());
    }

    @GetMapping("/get/group/month")
    @Operation(summary = "运营驾驶舱(集团侧)-获取租金收缴情况(本月)")
    public CommonResult<OperationalGroupRentRespVO> getGroupRentMonth(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取租金收缴情况(本月)-请求头未携带租户信息！");
        }
        return success(operationalService.getGroupRentMonth());
    }

    @GetMapping("/get/group/year")
    @Operation(summary = "运营驾驶舱(集团侧)-获取租金收缴情况(本年截至当前月)")
    public CommonResult<OperationalGroupRentRespVO> getGroupRentYear(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取租金收缴情况(本年截至当前月)-请求头未携带租户信息！");
        }
        return success(operationalService.getGroupRentYear());
    }

    @GetMapping("/get/group/ratio")
    @Operation(summary = "运营驾驶舱(集团侧)-获取应收费用占比")
    public CommonResult<OperationalGroupReceivableRatioRespVO> getGroupReceivableRatio(Long tenantId){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取应收费用占比-请求头未携带租户信息！");
        }
        return success(operationalService.getGroupReceivableRatio(tenantId));
    }

    @GetMapping("/get/group/top/rent")
    @Operation(summary = "运营驾驶舱(集团侧)-租金回收TOP10")
    public CommonResult<List<OperationalRentTopRespVO>> getGroupRentTop(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-租金回收TOP10-请求头未携带租户信息！");
        }
        return success(operationalService.getGroupRentTop());
    }

    @GetMapping("/get/park/contract")
    @Operation(summary = "运营驾驶舱(园区侧)-获取招商总览信息")
    public CommonResult<OperationalParkContractRespVO> getParkContract(String startTime, String endTime){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取招商总览信息-请求头未携带租户信息！");
        }
        return success(operationalService.getParkContract(startTime,endTime));
    }

    @GetMapping("/get/park/overview")
    @Operation(summary = "运营驾驶舱(园区侧)-获取运营总览信息")
    public CommonResult<OperationalParkOverviewRespVO> getParkOverview(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取运营总览信息-请求头未携带租户信息！");
        }
        return success(operationalService.getParkOverview());
    }

    @GetMapping("/get/park/collection")
    @Operation(summary = "运营驾驶舱(园区侧)-获取租金考核信息")
    public CommonResult<OperationalParkCollectionRespVO> getParkCollection(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取租金考核信息-请求头未携带租户信息！");
        }
        return success(operationalService.getParkCollection());
    }

    @GetMapping("/get/park/funnel")
    @Operation(summary = "运营驾驶舱(园区侧)-获取转化漏斗信息")
    public CommonResult<OperationalParkFunnelRespVO> getParkFunnel(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取转化漏斗信息-请求头未携带租户信息！");
        }
        return success(operationalService.getParkFunnel());
    }

    @GetMapping("/get/park/turnover")
    @Operation(summary = "运营驾驶舱(园区侧)-获取房源流转信息")
    public CommonResult<OperationalParkTurnoverRespVO> getParkTurnover(){
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception("运营驾驶舱(集团侧)-获取房源流转信息-请求头未携带租户信息！");
        }
        return success(operationalService.getParkTurnover());
    }

}
