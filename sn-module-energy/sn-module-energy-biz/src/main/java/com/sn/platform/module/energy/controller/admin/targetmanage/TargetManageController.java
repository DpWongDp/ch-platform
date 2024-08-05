package com.sn.platform.module.energy.controller.admin.targetmanage;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.*;
import com.sn.platform.module.energy.convert.targetmanage.TargetManageConvert;
import com.sn.platform.module.energy.dal.dataobject.targetmanage.TargetManageDO;
import com.sn.platform.module.energy.service.targetmanage.TargetManageService;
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

@Tag(name = "管理后台 - 能效目标管理")
@RestController
@RequestMapping("/energy/target-manage")
@Validated
public class TargetManageController {

    @Resource
    private TargetManageService targetManageService;

    @PostMapping("/create")
    @Operation(summary = "创建能效目标管理")
    @PreAuthorize("@ss.hasPermission('energy:target-manage:create')")
    public CommonResult<Long> createTargetManage(@Valid @RequestBody TargetManageCreateReqVO createReqVO) {
        return success(targetManageService.createTargetManage(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新能效目标管理")
    @PreAuthorize("@ss.hasPermission('energy:target-manage:update')")
    public CommonResult<Boolean> updateTargetManage(@Valid @RequestBody TargetManageUpdateReqVO updateReqVO) {
        targetManageService.updateTargetManage(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除能效目标管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:target-manage:delete')")
    public CommonResult<Boolean> deleteTargetManage(@RequestParam("id") Long id) {
        targetManageService.deleteTargetManage(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量能效目标管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:target-manage:delete')")
    public CommonResult<Boolean> deleteBatchTargetManage(@RequestParam("ids") Set<Long> ids) {
        targetManageService.deleteBatchTargetManage(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得能效目标管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:target-manage:query')")
    public CommonResult<TargetManageRespVO> getTargetManage(@RequestParam("id") Long id) {
        TargetManageDO targetManage = targetManageService.getTargetManage(id);
        return success(TargetManageConvert.INSTANCE.convert(targetManage));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有能效目标管理")
    @PreAuthorize("@ss.hasPermission('energy:target-manage:query')")
    public CommonResult<List<TargetManageRespVO>> getAllTargetManage() {
        List<TargetManageDO> list = targetManageService.getAllTargetManageList();
        return success(TargetManageConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得能效目标管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:target-manage:query')")
    public CommonResult<List<TargetManageRespVO>> getTargetManageList(@RequestParam("ids") Collection<Long> ids) {
        List<TargetManageDO> list = targetManageService.getTargetManageList(ids);
        return success(TargetManageConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得能效目标管理分页")
    @PreAuthorize("@ss.hasPermission('energy:target-manage:query')")
    public CommonResult<PageResult<TargetManageRespVO>> getTargetManagePage(@Valid TargetManagePageReqVO pageVO) {
        PageResult<TargetManageDO> pageResult = targetManageService.getTargetManagePage(pageVO);
        return success(TargetManageConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出能效目标管理 Excel")
    @PreAuthorize("@ss.hasPermission('energy:target-manage:export')")
    @OperateLog(type = EXPORT)
    public void exportTargetManageExcel(@Valid TargetManageExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TargetManageDO> list = targetManageService.getTargetManageList(exportReqVO);
        // 导出 Excel
        List<TargetManageExcelVO> datas = TargetManageConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "能效目标管理.xls", "数据", TargetManageExcelVO.class, datas);
    }

}
