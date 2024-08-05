package com.sn.platform.module.maintenance.controller.admin.rotatype;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.*;
import com.sn.platform.module.maintenance.convert.rotatype.RotaTypeConvert;
import com.sn.platform.module.maintenance.dal.dataobject.rotatype.RotaTypeDO;
import com.sn.platform.module.maintenance.service.rotatype.RotaTypeService;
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

@Tag(name = "管理后台 -值班人员 -班次类型管理")
@RestController
@RequestMapping("/maintenance/rota-type")
@Validated
public class RotaTypeController {

    @Resource
    private RotaTypeService rotaTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建班次类型管理")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-type:create')")
    public CommonResult<Long> createRotaType(@Valid @RequestBody RotaTypeCreateReqVO createReqVO) {
        return success(rotaTypeService.createRotaType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新班次类型管理")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-type:update')")
    public CommonResult<Boolean> updateRotaType(@Valid @RequestBody RotaTypeUpdateReqVO updateReqVO) {
        rotaTypeService.updateRotaType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除班次类型管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:rota-type:delete')")
    public CommonResult<Boolean> deleteRotaType(@RequestParam("id") Long id) {
        rotaTypeService.deleteRotaType(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量班次类型管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:rota-type:delete')")
    public CommonResult<Boolean> deleteBatchRotaType(@RequestParam("ids") Set<Long> ids) {
        rotaTypeService.deleteBatchRotaType(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得班次类型管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-type:query')")
    public CommonResult<RotaTypeRespVO> getRotaType(@RequestParam("id") Long id) {
        RotaTypeDO rotaType = rotaTypeService.getRotaType(id);
        return success(RotaTypeConvert.INSTANCE.convert(rotaType));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有班次类型管理")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-type:query')")
    public CommonResult<List<RotaTypeRespVO>> getAllRotaType() {
        List<RotaTypeDO> list = rotaTypeService.getAllRotaTypeList();
        return success(RotaTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得班次类型管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-type:query')")
    public CommonResult<List<RotaTypeRespVO>> getRotaTypeList(@RequestParam("ids") Collection<Long> ids) {
        List<RotaTypeDO> list = rotaTypeService.getRotaTypeList(ids);
        return success(RotaTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得班次类型管理分页")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-type:query')")
    public CommonResult<PageResult<RotaTypeRespVO>> getRotaTypePage(@Valid RotaTypePageReqVO pageVO) {
        PageResult<RotaTypeDO> pageResult = rotaTypeService.getRotaTypePage(pageVO);
        return success(RotaTypeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出班次类型管理 Excel")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-type:export')")
    @OperateLog(type = EXPORT)
    public void exportRotaTypeExcel(@Valid RotaTypeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<RotaTypeDO> list = rotaTypeService.getRotaTypeList(exportReqVO);
        // 导出 Excel
        List<RotaTypeExcelVO> datas = RotaTypeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "班次类型管理.xls", "数据", RotaTypeExcelVO.class, datas);
    }

}
