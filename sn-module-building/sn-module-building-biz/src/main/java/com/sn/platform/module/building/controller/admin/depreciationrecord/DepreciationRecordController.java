package com.sn.platform.module.building.controller.admin.depreciationrecord;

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

import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.*;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import com.sn.platform.module.building.service.depreciationrecord.DepreciationRecordService;

@Tag(name = "管理后台 - 资产折旧处置记录")
@RestController
@RequestMapping("/building/depreciation-record")
@Validated
public class DepreciationRecordController {

    @Resource
    private DepreciationRecordService depreciationRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建资产折旧处置记录")
    @PreAuthorize("@ss.hasPermission('building:depreciation-record:create')")
    public CommonResult<String> createDepreciationRecord(@Valid @RequestBody DepreciationRecordSaveReqVO createReqVO) {
        return success(depreciationRecordService.createDepreciationRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产折旧处置记录")
    @PreAuthorize("@ss.hasPermission('building:depreciation-record:update')")
    public CommonResult<Boolean> updateDepreciationRecord(@Valid @RequestBody DepreciationRecordSaveReqVO updateReqVO) {
        depreciationRecordService.updateDepreciationRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产折旧处置记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('building:depreciation-record:delete')")
    public CommonResult<Boolean> deleteDepreciationRecord(@RequestParam("id") String id) {
        depreciationRecordService.deleteDepreciationRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产折旧处置记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('building:depreciation-record:query')")
    public CommonResult<DepreciationRecordRespVO> getDepreciationRecord(@RequestParam("id") String id) {
        DepreciationRecordDO depreciationRecord = depreciationRecordService.getDepreciationRecord(id);
        return success(BeanUtils.toBean(depreciationRecord, DepreciationRecordRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产折旧处置记录列表")
    @PreAuthorize("@ss.hasPermission('building:depreciation-record:query')")
    public CommonResult<List<DepreciationRecordRespVO>> getAllDepreciationRecordList(@Valid DepreciationRecordPageReqVO pageReqVO) {
    List<DepreciationRecordDO> result = depreciationRecordService.getAllDepreciationRecordList(pageReqVO);
        return success(BeanUtils.toBean(result, DepreciationRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产折旧处置记录分页")
    @PreAuthorize("@ss.hasPermission('building:depreciation-record:query')")
    public CommonResult<PageResult<DepreciationRecordRespVO>> getDepreciationRecordPage(@Valid DepreciationRecordPageReqVO pageReqVO) {
        PageResult<DepreciationRecordDO> pageResult = depreciationRecordService.getDepreciationRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DepreciationRecordRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产折旧处置记录 Excel")
    @PreAuthorize("@ss.hasPermission('building:depreciation-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDepreciationRecordExcel(@Valid DepreciationRecordPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DepreciationRecordDO> list = depreciationRecordService.getDepreciationRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产折旧处置记录.xls", "数据", DepreciationRecordRespVO.class,
                        BeanUtils.toBean(list, DepreciationRecordRespVO.class));
    }

}