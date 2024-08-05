package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONObject;
import com.sn.platform.module.cockpit.api.cockpit.BimParamCommonResult;
import com.sn.platform.module.cockpit.service.bim.BimFactoryOverViewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;

/**
 * @author ZHH
 * @description BIM-厂区概览
 * @date 2024/5/13 10:12
 */
@Tag(name = "BIM-厂区概览")
@RestController
@RequestMapping("/bim/factory/overview")
@Validated
public class BimFactoryOverViewController {
    @Resource
    private BimFactoryOverViewService bimFactoryOverViewService;

    @PostMapping("/device/data")
    @Operation(summary = "设备信息")
    @PermitAll
    @Parameters({
            @Parameter(name = "type", description = "类型（ 1、基础参数 2、运行状态 3、生产计划  4、能耗分析 5、告警信息 6、启停记录）", required = true, example = "1"),
            @Parameter(name = "deviceCode", description = "孪生体id", required = true, example = "1024"),
    })
    public BimParamCommonResult<JSONObject> getDeviceData(@RequestBody String id, Integer type) throws IllegalAccessException {
        BimParamCommonResult<JSONObject> result = new BimParamCommonResult<>();
        result.setCode(200);
        result.setData(bimFactoryOverViewService.getDeviceData(type, id));
        result.setStatus("success");
        return  result;
    }


}
