package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONObject;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimMultiDimensionVO;
import com.sn.platform.module.cockpit.service.bim.BimTrafficService;
import com.sn.platform.module.security.api.security.dto.SecurityTrafficRecordDataRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.util.List;
import java.util.Map;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author ZHH
 * @description BIM-通行态势
 * @date 2024/1/16 14:00
 */
@Tag(name = "BIM-通行态势")
@RestController
@RequestMapping("/bim/traffic")
@Validated
public class BimTrafficController {
    @Resource
    private BimTrafficService bimTrafficService;

    @PostMapping("/person-num-count")
    @Operation(summary = "报表-人流统计-左侧-上")
    @PermitAll
    public CommonResult<List<JSONObject>> getPersonNumCount(){
        return success(bimTrafficService.getPersonNumCount());
    }

    @PostMapping("/person-num-count-day")
    @Operation(summary = "报表-24小时人流趋势-左侧-中")
    @PermitAll
    public CommonResult<Map<String, Object>> getPersonNumCountDay(){
        BimMultiDimensionVO result = bimTrafficService.getPersonNumCountDay();
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("chartdata", result.getChartdata());
        return success(resultMap);
    }

    @PostMapping("/person-across-record")
    @Operation(summary = "报表-人员通行记录-左侧-下")
    @PermitAll
    public CommonResult<List<SecurityTrafficRecordDataRespDTO>> getPersonAcrossRecord(){
        return success(bimTrafficService.getPersonAcrossRecord());
    }


    @PostMapping("/parking-manager")
    @Operation(summary = "报表-停车场管理-右侧-上")
    @PermitAll
    public CommonResult<List<JSONObject>> getParkingManager(){
        return success(bimTrafficService.getParkingManager());
    }

    @PostMapping("/car-num-count-day")
    @Operation(summary = "报表-24小时车流趋势-右侧-中")
    @PermitAll
    public CommonResult<Map<String, Object>> getCarNumCountDay(){
        BimMultiDimensionVO result = bimTrafficService.getCarNumCountDay();
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("chartdata", result.getChartdata());
        return success(resultMap);
    }

    @PostMapping("/car-across-record")
    @Operation(summary = "报表-车辆通行记录-左侧")
    @PermitAll
    public CommonResult<List<SecurityTrafficRecordDataRespDTO>> getCarAcrossRecord(){
        return success(bimTrafficService.getCarAcrossRecord());
    }

}
