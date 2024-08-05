package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.service.bim.BimMachineDeviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * 机械设备
 * @author LLD
 * @date 2024/1/12
 */
@Tag(name = "BIM-机械设备")
@RestController
@RequestMapping("/bim/machine-device")
@Validated
public class BimMachineDeviceController {

    @Resource
    private BimMachineDeviceService bimMachineDeviceService;

    @PostMapping("/device-operation")
    @Operation(summary = "报表-设备运行状态")
    @PermitAll
    public CommonResult<List<JSONObject>> getDeviceOperation(){
        return success(bimMachineDeviceService.getDeviceOperation());
    }

    @PostMapping("/device-category-count")
    @Operation(summary = "报表-设备分类统计")
    @PermitAll
    public CommonResult<List<List<Object>>> getDeviceCategoryCount(){
        return success(bimMachineDeviceService.getDeviceCategoryCount());
    }
    @PostMapping("/device-job-statistics")
    @Operation(summary = "报表-重点设备作业")
    @PermitAll
    public CommonResult<JSONArray> getDeviceJobStatistics(){
        return success(bimMachineDeviceService.getDeviceJobStatistics());
    }
    @PostMapping("/device-space-statistics")
    @Operation(summary = "报表-设备分区统计")
    @PermitAll
    public CommonResult<List<JSONObject> > getDeviceSpaceStatistics(){
        return success(bimMachineDeviceService.getDeviceSpaceStatistics());
    }

}
