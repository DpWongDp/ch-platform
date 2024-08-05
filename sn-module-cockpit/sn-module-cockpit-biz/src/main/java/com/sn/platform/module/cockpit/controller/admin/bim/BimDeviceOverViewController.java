package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.service.bim.BimDeviceOverViewService;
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
 * @author ZHH
 * @description BIM-设备态势
 * @date 2024/5/14 10:12
 */
@Tag(name = "BIM-设备态势")
@RestController
@RequestMapping("/bim/device/overview")
@Validated
public class BimDeviceOverViewController {
    @Resource
    private BimDeviceOverViewService bimDeviceOverViewService;

    @Resource
    private BimMachineDeviceService bimMachineDeviceService;

    @PostMapping("/device/status/num")
    @Operation(summary = "设备数量统计")
    @PermitAll
    public CommonResult<List<JSONObject>> getDeviceStatusCount()  {
        return success(bimMachineDeviceService.getDeviceOperation());
    }


    @PostMapping("/device/type")
    @Operation(summary = "设备分类统计")
    @PermitAll
    public CommonResult<JSONArray> getDeviceTypeCount()  {
        return  success(JSONUtil.parseArray(bimMachineDeviceService.getDeviceCategoryCount()));
    }

    @PostMapping("/device/area")
    @Operation(summary = "设备分区统计")
    @PermitAll
    public CommonResult<List<JSONObject> > getDeviceAreaCount()  {
        return success(bimMachineDeviceService.getDeviceSpaceStatistics());
    }

    @PostMapping("/device/point")
    @Operation(summary = "重点设备作业")
    @PermitAll
    public CommonResult<JSONArray> getDevicePointCount()  {
       return  success(bimMachineDeviceService.getDeviceJobStatistics());
    }

    @PostMapping("/device/alarm")
    @Operation(summary = "设备故障告警")
    @PermitAll
    public CommonResult<JSONArray> getDeviceAlarmCount()  {
        return  success(bimDeviceOverViewService.getDeviceAlarmCount());
    }

    @PostMapping("/device/acu/run")
    @Operation(summary = "设备物联-ACU运行态势")
    @PermitAll
    public CommonResult<List<JSONObject>> getAcuRunCount()  {
        return success(bimDeviceOverViewService.getAcuRunCount());
    }

    @PostMapping("/device/acu/type")
    @Operation(summary = "设备物联-ACU类型分布")
    @PermitAll
    public CommonResult<List<List<Object>>> getAcuRunTypeCount()  {
        return success(bimDeviceOverViewService.getAcuRunTypeCount());
    }

    @PostMapping("/device/acu/space")
    @Operation(summary = "设备物联-ACU空间分布")
    @PermitAll
    public CommonResult<JSONObject> getAcuRunSpaceCount()  {
        return success(bimDeviceOverViewService.getAcuRunSpaceCount());
    }

}
