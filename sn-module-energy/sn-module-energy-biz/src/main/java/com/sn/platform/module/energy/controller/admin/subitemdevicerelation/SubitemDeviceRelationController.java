package com.sn.platform.module.energy.controller.admin.subitemdevicerelation;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.*;
import com.sn.platform.module.energy.convert.subitemdevicerelation.SubitemDeviceRelationConvert;
import com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation.SubitemDeviceRelationDO;
import com.sn.platform.module.energy.service.subitemdevicerelation.SubitemDeviceRelationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 分项用能配置")
@RestController
@RequestMapping("/energy/subitem-device-relation")
@Validated
public class SubitemDeviceRelationController {
    
    @Resource
    private SubitemDeviceRelationService subitemDeviceRelationService;
    
    @PostMapping("/create-batch")
    @Operation(summary = "批量创建分项用能配置")
    public CommonResult<Boolean> createBatchSubitemDeviceRelation(
            @Valid @RequestBody SubitemDeviceRelationCreateBatchReqVO batchReqVO) {
        return success(subitemDeviceRelationService.createBatchSubitemDeviceRelation(batchReqVO));
    }
    
    @PostMapping("/create")
    @Operation(summary = "创建分项用能配置")
    public CommonResult<Long> createSubitemDeviceRelation(@Valid @RequestBody SubitemDeviceRelationCreateReqVO createReqVO) {
        return success(subitemDeviceRelationService.createSubitemDeviceRelation(createReqVO));
    }
    
    @PutMapping("/update")
    @Operation(summary = "更新分项用能配置")
    public CommonResult<Boolean> updateSubitemDeviceRelation(@Valid @RequestBody SubitemDeviceRelationUpdateReqVO updateReqVO) {
        subitemDeviceRelationService.updateSubitemDeviceRelation(updateReqVO);
        return success(true);
    }
    
    @DeleteMapping("/delete")
    @Operation(summary = "删除分项用能配置")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteSubitemDeviceRelation(@RequestParam("id") Long id) {
        subitemDeviceRelationService.deleteSubitemDeviceRelation(id);
        return success(true);
    }
    
    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量分项用能配置")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchSubitemDeviceRelation(@RequestParam("ids") Set<Long> ids) {
        subitemDeviceRelationService.deleteBatchSubitemDeviceRelation(ids);
        return success(true);
    }
    
    @GetMapping("/get")
    @Operation(summary = "获得分项用能配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<SubitemDeviceRelationRespVO> getSubitemDeviceRelation(@RequestParam("id") Long id) {
        SubitemDeviceRelationDO subitemDeviceRelation = subitemDeviceRelationService.getSubitemDeviceRelation(id);
        return success(SubitemDeviceRelationConvert.INSTANCE.convert(subitemDeviceRelation));
    }
    
    @GetMapping("/get-all")
    @Operation(summary = "获得所有分项用能配置")
    public CommonResult<List<SubitemDeviceRelationRespVO>> getAllSubitemDeviceRelation(SubitemDeviceRelationExportReqVO reqVO) {
        List<SubitemDeviceRelationDO> list = subitemDeviceRelationService.getAllSubitemDeviceRelationList(reqVO);
        return success(SubitemDeviceRelationConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/list")
    @Operation(summary = "获得分项用能配置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<SubitemDeviceRelationRespVO>> getSubitemDeviceRelationList(@RequestParam("ids") Collection<Long> ids) {
        List<SubitemDeviceRelationDO> list = subitemDeviceRelationService.getSubitemDeviceRelationList(ids);
        return success(SubitemDeviceRelationConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/page")
    @Operation(summary = "获得分项用能配置分页")
    public CommonResult<PageResult<SubitemDeviceRelationRespVO>> getSubitemDeviceRelationPage(@Valid SubitemDeviceRelationPageReqVO pageVO) {
        PageResult<SubitemDeviceRelationDO> pageResult = subitemDeviceRelationService.getSubitemDeviceRelationPage(pageVO);
        return success(SubitemDeviceRelationConvert.INSTANCE.convertPage(pageResult));
    }
    
    @GetMapping("/page/with-device")
    @Operation(summary = "获得分项用能配置分页(带数量)")
    public CommonResult<PageResult<SubitemDeviceRelationWithDeviceRespVO>> getSubitemDeviceRelationWithDevicePage(
            @Valid SubitemDeviceRelationPageReqVO pageVO) {
        PageResult<SubitemDeviceRelationWithDeviceRespVO> pageResult
                = subitemDeviceRelationService.getSubitemDeviceRelationWithDevicePage(pageVO);
        return success(pageResult);
    }
    
    @GetMapping("/export-excel")
    @Operation(summary = "导出分项用能配置 Excel")
    public void exportSubitemDeviceRelationExcel(@Valid SubitemDeviceRelationExportReqVO exportReqVO,
                                                 HttpServletResponse response) throws IOException {
        List<SubitemDeviceRelationDO> list = subitemDeviceRelationService.getSubitemDeviceRelationList(exportReqVO);
        // 导出 Excel
        List<SubitemDeviceRelationExcelVO> datas = SubitemDeviceRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "分项用能配置.xls", "数据", SubitemDeviceRelationExcelVO.class, datas);
    }
    
    
}
