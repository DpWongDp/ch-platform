package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimMultiDimensionVO;
import com.sn.platform.module.cockpit.service.bim.BimProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author ZHH
 * @description BIM-生产态势
 * @date 2024/1/16 14:00
 */
@Tag(name = "BIM-生产态势")
@RestController
@RequestMapping("/bim/product")
@Validated
public class BimProductController {
    @Resource
    private BimProductService bimProductService;

    @PostMapping("/process-progress-overview")
    @Operation(summary = "报表-生产进度总览-左侧-上")
    @PermitAll
    public CommonResult<List<BigDecimal>> getProcessProgressOverview(@RequestBody String param){
        Object processTypeObject = JSONUtil.parseObj(param).get("processType");
        Integer processType = null;
        if (!Objects.isNull(processTypeObject)) {
            processType = Integer.valueOf(JSONUtil.parseObj(param).get("processType").toString());
        }
        return success(bimProductService.getProcessProgressOverview(processType));
    }

    @PostMapping("/process-plan")
    @Operation(summary = "报表-本月工艺物量完成值-左侧-中")
    @PermitAll
    public CommonResult<JSONArray> getProcessPlan(@RequestBody String param){
        Object processTypeObject = JSONUtil.parseObj(param).get("processType");
        Integer processType = null;
        if (!Objects.isNull(processTypeObject)) {
            processType = Integer.valueOf(JSONUtil.parseObj(param).get("processType").toString());
        }
        return success(JSONUtil.parseArray(bimProductService.getProcessPlan(processType)));
    }

    @PostMapping("/six-month-process-plan")
    @Operation(summary = "报表-近六月生产计划-左侧-下")
    @PermitAll
    public CommonResult<Map<String, Object>> getSixMonthProcessPlan(@RequestBody String param){
        Object processTypeObject = JSONUtil.parseObj(param).get("processType");
        Integer processType = null;
        if (!Objects.isNull(processTypeObject)) {
            processType = Integer.valueOf(JSONUtil.parseObj(param).get("processType").toString());
        }
        BimMultiDimensionVO result = bimProductService.getSixMonthProcessPlan(processType);
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("chartdata", result.getChartdata());
        return success(resultMap);
    }


    @PostMapping("/this-week-process-progress")
    @Operation(summary = "报表-本周生产进度-右侧-上")
    @PermitAll
    public CommonResult<List<JSONObject>> getThisWeekProcessProgress(@RequestBody String param){
        Object processTypeObject = JSONUtil.parseObj(param).get("processType");
        Integer processType = null;
        if (!Objects.isNull(processTypeObject)) {
            processType = Integer.valueOf(JSONUtil.parseObj(param).get("processType").toString());
        }
        return success(bimProductService.getThisWeekProcessProgress(processType));
    }

    @PostMapping("/this-week-volume-finish")
    @Operation(summary = "报表-本周物量完成率-右侧-中")
    @PermitAll
    public CommonResult<List<JSONObject>> getWeekVolumeRate(@RequestBody String param){
        Object processTypeObject = JSONUtil.parseObj(param).get("processType");
        Integer processType = null;
        if (!Objects.isNull(processTypeObject)) {
            processType = Integer.valueOf(JSONUtil.parseObj(param).get("processType").toString());
        }
        List<JSONObject> result = bimProductService.getWeekVolumeRate(processType);
        return success(result);
    }

    @PostMapping("/this-week-product-plan")
    @Operation(summary = "报表-本周生产计划-右侧-下")
    @PermitAll
    public CommonResult<List<JSONObject>> getThisWeekProductPlan(@RequestBody String param){
        Object processTypeObject = JSONUtil.parseObj(param).get("processType");
        Integer processType = null;
        if (!Objects.isNull(processTypeObject)) {
            processType = Integer.valueOf(JSONUtil.parseObj(param).get("processType").toString());
        }
        return success(bimProductService.getThisWeekProductPlan(processType));
    }


    @PostMapping("/process-progress-device")
    @Operation(summary = "报表-具体生产工艺-设备运行态势-右侧-上")
    @PermitAll
    public CommonResult<List<JSONObject>> getDetailProcessProgress(@RequestBody String param){
        Object processTypeObject = JSONUtil.parseObj(param).get("processType");
        Integer processType = null;
        if (!Objects.isNull(processTypeObject)) {
            processType = Integer.valueOf(JSONUtil.parseObj(param).get("processType").toString());
        }
        return success(bimProductService.getDetailProcessProgress(processType));
    }

    @PostMapping("/this-week-product-plan-detail")
    @Operation(summary = "报表-本周生产计划-左侧")
    @PermitAll
    public CommonResult<List<JSONObject>> getThisWeekProductPlanDetail(@RequestBody String param){
        Object processTypeObject = JSONUtil.parseObj(param).get("processType");
        Integer processType = null;
        if (!Objects.isNull(processTypeObject)) {
            processType = Integer.valueOf(JSONUtil.parseObj(param).get("processType").toString());
        }
        return success(bimProductService.getThisWeekProductPlanDetail(processType));
    }


}
