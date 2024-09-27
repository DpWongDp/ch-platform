package com.sn.platform.module.security.controller.admin.gtpspatrolling;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingPlanPageReqVO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingPlanDO;
import com.sn.platform.module.security.service.gtpspatrolling.GtpsPatrollingPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name = "/安防管理/电子巡更/巡更计划")
@Slf4j
@Validated
@RestController
@RequestMapping(value = "/security/gtpsPatrol/plan")
public class GtpsPatrollingPlanController {


    @Autowired
    private GtpsPatrollingPlanService gtpsPatrollingPlanService;

    @Operation(summary = "分页查询所有巡更计划")
    @GetMapping(value = "/findListByPage")
    @Parameters({
            @Parameter(name = "name", description = "巡更计划名称"),
            @Parameter(name = "beginDate", description = "巡更开始时间"),
            @Parameter(name = "endDate.id", description = "巡更结束时间"),
            @Parameter(name = "routeId", description = "路线id"),
            @Parameter(name = "routeName", description = "路线名称"),
            @Parameter(name = "cycle", description = "巡更周期"),
            @Parameter(name = "cycleContent", description = "巡更周期内容"),
            @Parameter(name = "isPermanent", description = "巡更计划有效期"),
    })
    public CommonResult<PageResult<GtpsPatrollingPlanDO>> findListByPage(GtpsPatrollingPlanPageReqVO gtpsPatrollingPlan) {
        PageResult<GtpsPatrollingPlanDO> result = gtpsPatrollingPlanService.findListByPage(gtpsPatrollingPlan);
        return CommonResult.success(result);
    }


    @Operation(summary = "查询所有巡更计划")
    @GetMapping(value = "/findList")
    @Parameters({
            @Parameter(name = "name", description = "巡更计划名称"),
            @Parameter(name = "beginDate", description = "巡更开始时间"),
            @Parameter(name = "endDate.id", description = "巡更结束时间"),
            @Parameter(name = "routeId", description = "路线id"),
            @Parameter(name = "routeName", description = "路线名称"),
            @Parameter(name = "cycle", description = "巡更周期"),
            @Parameter(name = "cycleContent", description = "巡更周期内容"),
            @Parameter(name = "isPermanent", description = "巡更计划有效期"),
    })
    public CommonResult<List<GtpsPatrollingPlanDO>> findList(GtpsPatrollingPlanPageReqVO gtpsPatrollingPlan) {
        gtpsPatrollingPlan.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GtpsPatrollingPlanDO> list = gtpsPatrollingPlanService.findList(gtpsPatrollingPlan);
        return CommonResult.success(list);
    }

    @Operation(summary = "新增巡更计划")
    @PostMapping(value = "/insert")
    @Parameters({
            @Parameter(name = "name", description = "巡更计划名称"),
            @Parameter(name = "beginDate", description = "巡更开始时间"),
            @Parameter(name = "endDate.id", description = "巡更结束时间"),
            @Parameter(name = "routeId", description = "路线id"),
            @Parameter(name = "routeName", description = "路线名称"),
            @Parameter(name = "cycle", description = "巡更周期"),
            @Parameter(name = "cycleContent", description = "巡更周期内容"),
            @Parameter(name = "isPermanent", description = "巡更计划有效期"),
    })
    public CommonResult insertPatrollingPlan(@RequestBody GtpsPatrollingPlanDO plan, HttpServletRequest request) {
//            setUserInfo(plan,request);
        gtpsPatrollingPlanService.insert(plan);
        return CommonResult.success("新增成功");
    }


    @Operation(summary = "删除巡更计划")
    @DeleteMapping(value = "/delete")
    @Parameters({
            @Parameter(name = "ids", description = "ids", required = true),
    })
    public CommonResult deletePatrollingPlan(String ids) {
        gtpsPatrollingPlanService.delete(ids);
        return CommonResult.success("删除成功");
    }

    @Operation(summary = "更新巡更计划")
    @PutMapping(value = "/update")
    @Parameters({
            @Parameter(name = "name", description = "巡更计划名称"),
            @Parameter(name = "beginDate", description = "巡更开始时间"),
            @Parameter(name = "endDate.id", description = "巡更结束时间"),
            @Parameter(name = "routeId", description = "路线id"),
            @Parameter(name = "routeName", description = "路线名称"),
            @Parameter(name = "cycle", description = "巡更周期"),
            @Parameter(name = "cycleContent", description = "巡更周期内容"),
            @Parameter(name = "isPermanent", description = "巡更计划有效期"),
    })
    public CommonResult<String> updatePatrollingPlan(GtpsPatrollingPlanDO patrollingPlan, HttpServletRequest request) {
//            setUserInfo(patrollingPlan, request);
        gtpsPatrollingPlanService.update(patrollingPlan);
        return CommonResult.success("修改成功");
    }

    @GetMapping(value = "/save")
    @Operation(description = "电子巡更数据同步")
    public CommonResult saveGtpsPatrolling() {
        gtpsPatrollingPlanService.saveResult();
        return CommonResult.success("同步成功");
    }
}
