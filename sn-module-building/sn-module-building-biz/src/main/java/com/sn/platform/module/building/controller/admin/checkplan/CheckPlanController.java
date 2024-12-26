package com.sn.platform.module.building.controller.admin.checkplan;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.checkplan.vo.CheckPlanPageReqVO;
import com.sn.platform.module.building.controller.admin.checkplan.vo.CheckPlanRespVO;
import com.sn.platform.module.building.controller.admin.checkplan.vo.CheckPlanSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkplan.CheckPlanDO;
import com.sn.platform.module.building.service.checkplan.CheckPlanService;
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

@Tag(name = "管理后台 - 盘点计划")
@RestController
@RequestMapping("/building/property/check-plan")
@Validated
public class CheckPlanController {

    @Resource
    private CheckPlanService checkPlanService;

    @PostMapping("/create")
    @Operation(summary = "创建盘点计划")
    @PreAuthorize("@ss.hasPermission('property:check-plan:create')")
    public CommonResult<Long> createCheckPlan(@Valid @RequestBody CheckPlanSaveReqVO createReqVO) {
        return success(checkPlanService.createCheckPlanAndProperty(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新盘点计划")
    @PreAuthorize("@ss.hasPermission('property:check-plan:update')")
    public CommonResult<Boolean> updateCheckPlan(@Valid @RequestBody CheckPlanSaveReqVO updateReqVO) {
        checkPlanService.updateCheckPlan(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除盘点计划")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:check-plan:delete')")
    public CommonResult<Boolean> deleteCheckPlan(@RequestParam("id") Long id) {
        checkPlanService.deleteCheckPlan(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得盘点计划")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:check-plan:query')")
    public CommonResult<CheckPlanRespVO> getCheckPlan(@RequestParam("id") Long id) {
        CheckPlanDO checkPlan = checkPlanService.getCheckPlan(id);
        return success(BeanUtils.toBean(checkPlan, CheckPlanRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得盘点计划分页")
    @PreAuthorize("@ss.hasPermission('property:check-plan:query')")
    public CommonResult<PageResult<CheckPlanRespVO>> getCheckPlanPage(@Valid CheckPlanPageReqVO pageReqVO) {
        PageResult<CheckPlanDO> pageResult = checkPlanService.getCheckPlanPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CheckPlanRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出盘点计划 Excel")
    @PreAuthorize("@ss.hasPermission('property:check-plan:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCheckPlanExcel(@Valid CheckPlanPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CheckPlanDO> list = checkPlanService.getCheckPlanPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "盘点计划.xls", "数据", CheckPlanRespVO.class,
                        BeanUtils.toBean(list, CheckPlanRespVO.class));
    }
    @GetMapping("/update-status")
    @Operation(summary = "修改资产巡更计划-状态")
    @Parameter(name = "id", description = "状态", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:check-plan:query')")
    public CommonResult<Boolean> updatePatrolPlanStatus(@RequestParam("id") Long id,@RequestParam("status") Long status) {
        checkPlanService.updatePatrolPlanStatus(id,status);
        return success(true);
    }
    @GetMapping("/test")
    @Operation(summary = "test资产巡更计划-生成工单")
    public CommonResult<Boolean> updatePatrolPlanTest() {
        checkPlanService.createPatrolOrder();
        return success(true);
    }
    @GetMapping("/test-timeout")
    @Operation(summary = "test资产巡更计划-超时已失效")
    public CommonResult<Boolean> timeoutTest() {
        checkPlanService.timeoutTest();
        return success(true);
    }
}