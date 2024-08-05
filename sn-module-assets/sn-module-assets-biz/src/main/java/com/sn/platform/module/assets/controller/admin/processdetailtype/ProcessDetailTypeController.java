package com.sn.platform.module.assets.controller.admin.processdetailtype;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.*;
import com.sn.platform.module.assets.convert.processdetailtype.ProcessDetailTypeConvert;
import com.sn.platform.module.assets.dal.dataobject.processdetailtype.ProcessDetailTypeDO;
import com.sn.platform.module.assets.service.processdetailtype.ProcessDetailTypeService;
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
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 生产工艺详细工艺")
@RestController
@RequestMapping("/assets/process-detail-type")
@Validated
public class ProcessDetailTypeController {

    @Resource
    private ProcessDetailTypeService processDetailTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建生产工艺详细工艺")
    @PreAuthorize("@ss.hasPermission('assets:process-detail-type:create')")
    public CommonResult<Long> createProcessDetailType(@Valid @RequestBody ProcessDetailTypeCreateReqVO createReqVO) {
        return success(processDetailTypeService.createProcessDetailType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产工艺详细工艺")
    @PreAuthorize("@ss.hasPermission('assets:process-detail-type:update')")
    public CommonResult<Boolean> updateProcessDetailType(@Valid @RequestBody ProcessDetailTypeUpdateReqVO updateReqVO) {
        processDetailTypeService.updateProcessDetailType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产工艺详细工艺")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:process-detail-type:delete')")
    public CommonResult<Boolean> deleteProcessDetailType(@RequestParam("id") Long id) {
        processDetailTypeService.deleteProcessDetailType(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量生产工艺详细工艺")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:process-detail-type:delete')")
    public CommonResult<Boolean> deleteBatchProcessDetailType(@RequestParam("ids") Set<Long> ids) {
        processDetailTypeService.deleteBatchProcessDetailType(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产工艺详细工艺")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:process-detail-type:query')")
    public CommonResult<ProcessDetailTypeRespVO> getProcessDetailType(@RequestParam("id") Long id) {
        ProcessDetailTypeDO processDetailType = processDetailTypeService.getProcessDetailType(id);
        return success(ProcessDetailTypeConvert.INSTANCE.convert(processDetailType));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有生产工艺详细工艺")
    @PreAuthorize("@ss.hasPermission('assets:process-detail-type:query')")
    public CommonResult<List<ProcessDetailTypeRespVO>> getAllProcessDetailType() {
        List<ProcessDetailTypeDO> list = processDetailTypeService.getAllProcessDetailTypeList();
        return success(ProcessDetailTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得生产工艺详细工艺列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:process-detail-type:query')")
    public CommonResult<List<ProcessDetailTypeRespVO>> getProcessDetailTypeList(@RequestParam("ids") Collection<Long> ids) {
        List<ProcessDetailTypeDO> list = processDetailTypeService.getProcessDetailTypeList(ids);
        return success(ProcessDetailTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产工艺详细工艺分页")
    @PreAuthorize("@ss.hasPermission('assets:process-detail-type:query')")
    public CommonResult<PageResult<ProcessDetailTypeRespVO>> getProcessDetailTypePage(@Valid ProcessDetailTypePageReqVO pageVO) {
        PageResult<ProcessDetailTypeDO> pageResult = processDetailTypeService.getProcessDetailTypePage(pageVO);
        return success(ProcessDetailTypeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产工艺详细工艺 Excel")
    @PreAuthorize("@ss.hasPermission('assets:process-detail-type:export')")
    @OperateLog(type = EXPORT)
    public void exportProcessDetailTypeExcel(@Valid ProcessDetailTypeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ProcessDetailTypeDO> list = processDetailTypeService.getProcessDetailTypeList(exportReqVO);
        // 导出 Excel
        List<ProcessDetailTypeExcelVO> datas = ProcessDetailTypeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "生产工艺详细工艺.xls", "数据", ProcessDetailTypeExcelVO.class, datas);
    }

}
