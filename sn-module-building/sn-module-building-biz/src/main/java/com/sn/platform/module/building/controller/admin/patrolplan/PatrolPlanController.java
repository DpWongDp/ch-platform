package com.sn.platform.module.building.controller.admin.patrolplan;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.patrolplan.vo.PatrolPlanPageReqVO;
import com.sn.platform.module.building.controller.admin.patrolplan.vo.PatrolPlanRespVO;
import com.sn.platform.module.building.controller.admin.patrolplan.vo.PatrolPlanSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.patrolplan.PatrolPlanDO;
import com.sn.platform.module.building.service.patrolplan.PatrolPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产巡更计划")
@RestController
@RequestMapping("/building/property/patrol-plan")
@Validated
public class PatrolPlanController {

    @Resource
    private PatrolPlanService patrolPlanService;

    @PostMapping("/create")
    @Operation(summary = "创建资产巡更计划")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan:create')")
    public CommonResult<Long> createPatrolPlan(@Valid @RequestBody PatrolPlanSaveReqVO createReqVO) {
        return success(patrolPlanService.createPatrolPlanAndProperty(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产巡更计划")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan:update')")
    public CommonResult<Boolean> updatePatrolPlan(@Valid @RequestBody PatrolPlanSaveReqVO updateReqVO) {
        patrolPlanService.updatePatrolPlan(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产巡更计划")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:patrol-plan:delete')")
    public CommonResult<Boolean> deletePatrolPlan(@RequestParam("id") Long id) {
        patrolPlanService.deletePatrolPlan(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产巡更计划")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan:query')")
    public CommonResult<PatrolPlanRespVO> getPatrolPlan(@RequestParam("id") Long id) {
        PatrolPlanDO patrolPlan = patrolPlanService.getPatrolPlan(id);
        return success(BeanUtils.toBean(patrolPlan, PatrolPlanRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产巡更计划分页")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan:query')")
    public CommonResult<PageResult<PatrolPlanRespVO>> getPatrolPlanPage(@Valid PatrolPlanPageReqVO pageReqVO) {
        PageResult<PatrolPlanDO> pageResult = patrolPlanService.getPatrolPlanPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PatrolPlanRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产巡更计划 Excel")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPatrolPlanExcel(@Valid PatrolPlanPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PatrolPlanDO> list = patrolPlanService.getPatrolPlanPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产巡更计划.xls", "数据", PatrolPlanRespVO.class,
                        BeanUtils.toBean(list, PatrolPlanRespVO.class));
    }
    @GetMapping("/update-status")
    @Operation(summary = "修改资产巡更计划-状态")
    @Parameter(name = "id", description = "状态", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan:query')")
    public CommonResult<Boolean> updatePatrolPlanStatus(@RequestParam("id") Long id,@RequestParam("status") Long status) {
        patrolPlanService.updatePatrolPlanStatus(id,status);
        return success(true);
    }
    @GetMapping("/test")
    @Operation(summary = "test资产巡更计划-生成工单")
    public CommonResult<Boolean> updatePatrolPlanTest() {
        patrolPlanService.createPatrolOrder();
        return success(true);
    }
    @GetMapping("/test-pend")
    @Operation(summary = "test资产巡更计划-生成待处理工单")
    public CommonResult<Boolean> updatePatrolPendPlanTest() {
        patrolPlanService.updatePatrolOrderStatus();
        return success(true);
    }
    @GetMapping("/test-no")
    @Operation(summary = "test资产巡更计划-生成取消工单")
    public CommonResult<Boolean> updatePatrolNoPlanTest() {
        patrolPlanService.updatePatrolNoPlanTest();
        return success(true);
    }
    @GetMapping("/test-timeout")
    @Operation(summary = "test资产巡更计划-超时已失效")
    public CommonResult<Boolean> timeoutTest() {
        patrolPlanService.timeoutTest();
        return success(true);
    }
}