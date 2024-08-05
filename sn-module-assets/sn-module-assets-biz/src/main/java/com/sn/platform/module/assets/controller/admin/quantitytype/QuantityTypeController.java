package com.sn.platform.module.assets.controller.admin.quantitytype;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.*;
import com.sn.platform.module.assets.convert.quantitytype.QuantityTypeConvert;
import com.sn.platform.module.assets.dal.dataobject.quantitytype.QuantityTypeDO;
import com.sn.platform.module.assets.service.quantitytype.QuantityTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 物量类型宏观")
@RestController
@RequestMapping("/assets/quantity-type")
@Validated
public class QuantityTypeController {

    @Resource
    private QuantityTypeService quantityTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建物量类型宏观")
    @PermitAll
    public CommonResult<Long> createQuantityType(@Valid @RequestBody QuantityTypeCreateReqVO createReqVO) {
        return success(quantityTypeService.createQuantityType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新物量类型宏观")
    @PermitAll
    public CommonResult<Boolean> updateQuantityType(@Valid @RequestBody QuantityTypeUpdateReqVO updateReqVO) {
        quantityTypeService.updateQuantityType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除物量类型宏观")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteQuantityType(@RequestParam("id") Long id) {
        quantityTypeService.deleteQuantityType(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量物量类型宏观")
    @Parameter(name = "ids", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteBatchQuantityType(@RequestParam("ids") Set<Long> ids) {
        quantityTypeService.deleteBatchQuantityType(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物量类型宏观")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<QuantityTypeRespVO> getQuantityType(@RequestParam("id") Long id) {
        QuantityTypeDO quantityType = quantityTypeService.getQuantityType(id);
        return success(QuantityTypeConvert.INSTANCE.convert(quantityType));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有物量类型宏观")
    @PermitAll
    public CommonResult<List<QuantityTypeRespVO>> getAllQuantityType() {
        List<QuantityTypeDO> list = quantityTypeService.getAllQuantityTypeList();
        return success(QuantityTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得物量类型宏观列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PermitAll
    public CommonResult<List<QuantityTypeRespVO>> getQuantityTypeList(@RequestParam("ids") Collection<Long> ids) {
        List<QuantityTypeDO> list = quantityTypeService.getQuantityTypeList(ids);
        return success(QuantityTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得物量类型宏观分页")
    @PermitAll
    public CommonResult<PageResult<QuantityTypeRespVO>> getQuantityTypePage(@Valid QuantityTypePageReqVO pageVO) {
        PageResult<QuantityTypeDO> pageResult = quantityTypeService.getQuantityTypePage(pageVO);
        return success(QuantityTypeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物量类型宏观 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportQuantityTypeExcel(@Valid QuantityTypeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<QuantityTypeDO> list = quantityTypeService.getQuantityTypeList(exportReqVO);
        // 导出 Excel
        List<QuantityTypeExcelVO> datas = QuantityTypeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "物量类型宏观.xls", "数据", QuantityTypeExcelVO.class, datas);
    }

}
