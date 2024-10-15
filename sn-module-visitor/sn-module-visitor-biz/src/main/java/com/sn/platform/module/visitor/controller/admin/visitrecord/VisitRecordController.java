package com.sn.platform.module.visitor.controller.admin.visitrecord;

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

import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.*;
import com.sn.platform.module.visitor.dal.dataobject.visitrecord.VisitRecordDO;
import com.sn.platform.module.visitor.service.visitrecord.VisitRecordService;

@Tag(name = "管理后台 - 访客到访记录")
@RestController
@RequestMapping("/visitor/visit-record")
@Validated
public class VisitRecordController {

    @Resource
    private VisitRecordService visitRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建访客到访记录")
    @PreAuthorize("@ss.hasPermission('visitor:visit-record:create')")
    public CommonResult<String> createVisitRecord(@Valid @RequestBody VisitRecordSaveReqVO createReqVO) {
        return success(visitRecordService.createVisitRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新访客到访记录")
    @PreAuthorize("@ss.hasPermission('visitor:visit-record:update')")
    public CommonResult<Boolean> updateVisitRecord(@Valid @RequestBody VisitRecordSaveReqVO updateReqVO) {
        visitRecordService.updateVisitRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除访客到访记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('visitor:visit-record:delete')")
    public CommonResult<Boolean> deleteVisitRecord(@RequestParam("id") String id) {
        visitRecordService.deleteVisitRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得访客到访记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('visitor:visit-record:query')")
    public CommonResult<VisitRecordRespVO> getVisitRecord(@RequestParam("id") String id) {
        VisitRecordDO visitRecord = visitRecordService.getVisitRecord(id);
        return success(BeanUtils.toBean(visitRecord, VisitRecordRespVO.class));
    }

    @GetMapping("/all-list")
    @Operation(summary = "获得全部访客到访记录列表")
    @PreAuthorize("@ss.hasPermission('visitor:visit-record:query')")
    public CommonResult<List<VisitRecordRespVO>> getAllVisitRecordList(@Valid VisitRecordPageReqVO pageReqVO) {
    List<VisitRecordDO> result = visitRecordService.getAllVisitRecordList(pageReqVO);
        return success(BeanUtils.toBean(result, VisitRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得访客到访记录分页")
    @PreAuthorize("@ss.hasPermission('visitor:visit-record:query')")
    public CommonResult<PageResult<VisitRecordRespVO>> getVisitRecordPage(@Valid VisitRecordPageReqVO pageReqVO) {
        PageResult<VisitRecordDO> pageResult = visitRecordService.getVisitRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, VisitRecordRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出访客到访记录 Excel")
    @PreAuthorize("@ss.hasPermission('visitor:visit-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportVisitRecordExcel(@Valid VisitRecordPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<VisitRecordDO> list = visitRecordService.getVisitRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "访客到访记录.xls", "数据", VisitRecordRespVO.class,
                        BeanUtils.toBean(list, VisitRecordRespVO.class));
    }

}