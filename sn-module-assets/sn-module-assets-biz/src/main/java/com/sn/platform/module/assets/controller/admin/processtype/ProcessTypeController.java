package com.sn.platform.module.assets.controller.admin.processtype;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.processtype.vo.*;
import com.sn.platform.module.assets.convert.processtype.ProcessTypeConvert;
import com.sn.platform.module.assets.dal.dataobject.processtype.ProcessTypeDO;
import com.sn.platform.module.assets.service.processtype.ProcessTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.*;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 生产工艺类型宏观")
@RestController
@RequestMapping("/assets/process-type")
@Validated
public class ProcessTypeController {

    @Resource
    private ProcessTypeService processTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建生产工艺类型宏观")
    @PreAuthorize("@ss.hasPermission('assets:process-type:create')")
    public CommonResult<Long> createProcessType(@Valid @RequestBody ProcessTypeCreateReqVO createReqVO) {
        return success(processTypeService.createProcessType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产工艺类型宏观")
    @PreAuthorize("@ss.hasPermission('assets:process-type:update')")
    public CommonResult<Boolean> updateProcessType(@Valid @RequestBody ProcessTypeUpdateReqVO updateReqVO) {
        processTypeService.updateProcessType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产工艺类型宏观")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:process-type:delete')")
    public CommonResult<Boolean> deleteProcessType(@RequestParam("id") Long id) {
        processTypeService.deleteProcessType(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量生产工艺类型宏观")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:process-type:delete')")
    public CommonResult<Boolean> deleteBatchProcessType(@RequestParam("ids") Set<Long> ids) {
        processTypeService.deleteBatchProcessType(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产工艺类型宏观")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:process-type:query')")
    public CommonResult<ProcessTypeRespVO> getProcessType(@RequestParam("id") Long id) {
        ProcessTypeDO processType = processTypeService.getProcessType(id);
        return success(ProcessTypeConvert.INSTANCE.convert(processType));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有生产工艺类型宏观")
    @PreAuthorize("@ss.hasPermission('assets:process-type:query')")
    public CommonResult<List<ProcessTypeRespVO>> getAllProcessType() {
        List<ProcessTypeDO> list = processTypeService.getAllProcessTypeList();
        return success(ProcessTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得生产工艺类型宏观列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:process-type:query')")
    public CommonResult<List<ProcessTypeRespVO>> getProcessTypeList(@RequestParam("ids") Collection<Long> ids) {
        List<ProcessTypeDO> list = processTypeService.getProcessTypeList(ids);
        return success(ProcessTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产工艺类型宏观分页")
    @PreAuthorize("@ss.hasPermission('assets:process-type:query')")
    public CommonResult<PageResult<ProcessTypeRespVO>> getProcessTypePage(@Valid ProcessTypePageReqVO pageVO) {
        PageResult<ProcessTypeDO> pageResult = processTypeService.getProcessTypePage(pageVO);
        return success(ProcessTypeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产工艺类型宏观 Excel")
    @PreAuthorize("@ss.hasPermission('assets:process-type:export')")
    @OperateLog(type = EXPORT)
    public void exportProcessTypeExcel(@Valid ProcessTypeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ProcessTypeDO> list = processTypeService.getProcessTypeList(exportReqVO);
        // 导出 Excel
        List<ProcessTypeExcelVO> datas = ProcessTypeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "生产工艺类型宏观.xls", "数据", ProcessTypeExcelVO.class, datas);
    }

    @GetMapping("/list-all")
    @Operation(summary = "获得生产工艺类型宏观列表")
    @PreAuthorize("@ss.hasPermission('assets:process-type:query')")
    public CommonResult<Map<String, List<ProcessTypeRespVO>>> getProcessTypeListAll(ProcessTypeCreateReqVO createReqVO) {
        Map<String, List<ProcessTypeRespVO>> result = new HashMap<>();
        List<ProcessTypeRespVO> list = processTypeService.getProcessTypeListAll(createReqVO);
        result.put("list", list);
        return success(result);
    }

}
