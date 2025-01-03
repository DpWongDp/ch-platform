package com.sn.platform.module.building.controller.admin.depreciationdetail;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

import com.sn.platform.framework.excel.core.util.ExcelUtils;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.*;

import com.sn.platform.module.building.controller.admin.depreciationdetail.vo.*;
import com.sn.platform.module.building.dal.dataobject.depreciationdetail.DepreciationDetailDO;
import com.sn.platform.module.building.service.depreciationdetail.DepreciationDetailService;

@Tag(name = "管理后台 - 资产折旧明细记录")
@RestController
@RequestMapping("/building/depreciation-detail")
@Validated
public class DepreciationDetailController {

    @Resource
    private DepreciationDetailService depreciationDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建资产折旧明细记录")
    @PreAuthorize("@ss.hasPermission('building:depreciation-detail:create')")
    public CommonResult<String> createDepreciationDetail(@Valid @RequestBody DepreciationDetailSaveReqVO createReqVO) {
        return success(depreciationDetailService.createDepreciationDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产折旧明细记录")
    @PreAuthorize("@ss.hasPermission('building:depreciation-detail:update')")
    public CommonResult<Boolean> updateDepreciationDetail(@Valid @RequestBody DepreciationDetailSaveReqVO updateReqVO) {
        depreciationDetailService.updateDepreciationDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产折旧明细记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('building:depreciation-detail:delete')")
    public CommonResult<Boolean> deleteDepreciationDetail(@RequestParam("id") String id) {
        depreciationDetailService.deleteDepreciationDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产折旧明细记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('building:depreciation-detail:query')")
    public CommonResult<DepreciationDetailRespVO> getDepreciationDetail(@RequestParam("id") String id) {
        DepreciationDetailDO depreciationDetail = depreciationDetailService.getDepreciationDetail(id);
        return success(BeanUtils.toBean(depreciationDetail, DepreciationDetailRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产折旧明细记录列表")
    @PreAuthorize("@ss.hasPermission('building:depreciation-detail:query')")
    public CommonResult<List<DepreciationDetailRespVO>> getAllDepreciationDetailList(@Valid DepreciationDetailPageReqVO pageReqVO) {
    List<DepreciationDetailDO> result = depreciationDetailService.getAllDepreciationDetailList(pageReqVO);
        return success(BeanUtils.toBean(result, DepreciationDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产折旧明细记录分页")
    @PreAuthorize("@ss.hasPermission('building:depreciation-detail:query')")
    public CommonResult<PageResult<DepreciationDetailRespVO>> getDepreciationDetailPage(@Valid DepreciationDetailPageReqVO pageReqVO) {
        PageResult<DepreciationDetailDO> pageResult = depreciationDetailService.getDepreciationDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DepreciationDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产折旧明细记录 Excel")
    @PreAuthorize("@ss.hasPermission('building:depreciation-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDepreciationDetailExcel(@Valid DepreciationDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DepreciationDetailDO> list = depreciationDetailService.getDepreciationDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产折旧明细记录.xls", "数据", DepreciationDetailRespVO.class,
                        BeanUtils.toBean(list, DepreciationDetailRespVO.class));
    }

}