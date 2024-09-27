package com.sn.platform.module.security.controller.admin.gtpspatrolling;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingRouteReqVO;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.PageModel;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingRouteDO;
import com.sn.platform.module.security.service.gtpspatrolling.GtpsPatrollingRouteService;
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


@Tag(name = "/安防管理/电子巡更/巡更路线")
@Slf4j
@Validated
@RestController
@RequestMapping(value = "/security/gtpsPatrol/route")
public class GtpsPatrollingRouteController {


    @Autowired
    private GtpsPatrollingRouteService gtpsPatrollingRouteService;

    @Operation(summary = "分页查询所有巡更路线")
    @GetMapping(value = "/findListByPage")
    @Parameters({
            @Parameter(name = "id", description = "巡更路线id"),
            @Parameter(name = "routeName", description = "巡更路线名称"),
            @Parameter(name = "modeStr", description = "巡更方式名称"),
            @Parameter(name = "duration", description = "巡更时长(分钟)"),
            @Parameter(name = "routePoints", description = "巡更点列表"),
    })
    public CommonResult<PageResult<GtpsPatrollingRouteDO>> findListByPage(GtpsPatrollingRouteReqVO gtpsPatrollingRoute) {
        PageResult<GtpsPatrollingRouteDO> pageModel = gtpsPatrollingRouteService.findListByPage(gtpsPatrollingRoute);
        return CommonResult.success(pageModel);
    }

    @Operation(summary = "查询所有巡更路线")
    @GetMapping(value = "/findList")
    @Parameters({
            @Parameter(name = "id", description = "巡更路线id"),
            @Parameter(name = "routeName", description = "巡更路线名称"),
            @Parameter(name = "modeStr", description = "巡更方式名称"),
            @Parameter(name = "duration", description = "巡更时长(分钟)"),
            @Parameter(name = "routePoints", description = "巡更点列表"),
    })
    public CommonResult<List<GtpsPatrollingRouteDO>> findList(GtpsPatrollingRouteReqVO gtpsPatrollingRoute) {
        gtpsPatrollingRoute.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GtpsPatrollingRouteDO> list = gtpsPatrollingRouteService.findList(gtpsPatrollingRoute);
        return CommonResult.success(list);
    }

    @Operation(summary = "新增巡更路线")
    @PostMapping(value = "/insert")
    @Parameters({
            @Parameter(name = "id", description = "巡更路线id"),
            @Parameter(name = "routeName", description = "巡更路线名称"),
            @Parameter(name = "modeStr", description = "巡更方式名称"),
            @Parameter(name = "duration", description = "巡更时长(分钟)"),
            @Parameter(name = "routePoints", description = "巡更点列表"),
    })
    public CommonResult insertPatrollingPlan(@RequestBody GtpsPatrollingRouteDO plan, HttpServletRequest request) {
        //            setUserInfo(plan,request);
        gtpsPatrollingRouteService.insertPatrollingRoute(plan);
        return CommonResult.success("新增成功");
    }


    @Operation(summary = "删除巡更路线")
    @DeleteMapping(value = "/delete")
    @Parameters({
            @Parameter(name = "ids", description = "ids", required = true),
    })
    public CommonResult deletePatrollingPlan(String ids) {
        gtpsPatrollingRouteService.deletePatrollingRoute(ids);
        return CommonResult.success("删除成功");
    }


    @Operation(summary = "更新巡更路线")
    @PutMapping(value = "/update")
    @Parameters({
            @Parameter(name = "id", description = "巡更路线id"),
            @Parameter(name = "routeName", description = "巡更路线名称"),
            @Parameter(name = "modeStr", description = "巡更方式名称"),
            @Parameter(name = "duration", description = "巡更时长(分钟)"),
            @Parameter(name = "routePoints", description = "巡更点列表"),
    })
    public CommonResult<String> updatePatrollingPlan(GtpsPatrollingRouteDO patrollingPlan, HttpServletRequest request) {
        //            setUserInfo(patrollingPlan, request);
        gtpsPatrollingRouteService.updatePatrollingRoute(patrollingPlan);
        return CommonResult.success("修改成功");
    }


}
