package com.sn.platform.module.cockpit.controller.admin.bim;

import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.service.bim.BimSecurityPostureService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
/**
 * 对BIM系统提供免登录报表接口控制器类
 * 安全态势
 * @author LLD
 * @date 2024/1/11
 */
@Tag(name = "BIM-安全态势")
@RestController
@RequestMapping("/bim/security-posture")
@Validated
public class BimSecurityPostureController {

    @Resource
    private BimSecurityPostureService bimSecurityPostureService;

    // 通行记录(左3)
    @PostMapping("/traffic-record")
    @Operation(summary = "报表-通行记录-左侧")
    @PermitAll
    public JSONObject getTrafficRecord(){
        return bimSecurityPostureService.getTrafficRecord();
    }


    @PostMapping("/duty-data")
    @Operation(summary = "报表-值班信息")
    @PermitAll
    public CommonResult<List<List<String>>> getDutyData(){
        return success(bimSecurityPostureService.getDutyData());
    }

}
