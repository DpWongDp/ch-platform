package com.sn.platform.module.energy.controller.admin.unitprice;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.*;
import com.sn.platform.module.energy.convert.unitprice.UnitPriceConvert;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import com.sn.platform.module.energy.service.unitprice.UnitPriceService;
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

@Tag(name = "管理后台 - 能源单价配置")
@RestController
@RequestMapping("/energy/unit-price")
@Validated
public class UnitPriceController {

    @Resource
    private UnitPriceService unitPriceService;

    @PostMapping("/create")
    @Operation(summary = "创建能源单价配置")
    public CommonResult<Long> createUnitPrice(@Valid @RequestBody UnitPriceCreateReqVO createReqVO) {
        return success(unitPriceService.createUnitPrice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新能源单价配置")
    public CommonResult<Boolean> updateUnitPrice(@Valid @RequestBody UnitPriceUpdateReqVO updateReqVO) {
        unitPriceService.updateUnitPrice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除能源单价配置")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteUnitPrice(@RequestParam("id") Long id) {
        unitPriceService.deleteUnitPrice(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量能源单价配置")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchUnitPrice(@RequestParam("ids") Set<Long> ids) {
        unitPriceService.deleteBatchUnitPrice(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得能源单价配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<UnitPriceRespVO> getUnitPrice(@RequestParam("id") Long id) {
        UnitPriceDO unitPrice = unitPriceService.getUnitPrice(id);
        return success(UnitPriceConvert.INSTANCE.convert(unitPrice));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有能源单价配置")
    public CommonResult<List<UnitPriceRespVO>> getAllUnitPrice() {
        List<UnitPriceDO> list = unitPriceService.getAllUnitPriceList();
        return success(UnitPriceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得能源单价配置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<UnitPriceRespVO>> getUnitPriceList(@RequestParam("ids") Collection<Long> ids) {
        List<UnitPriceDO> list = unitPriceService.getUnitPriceList(ids);
        return success(UnitPriceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得能源单价配置分页")
    public CommonResult<PageResult<UnitPriceRespVO>> getUnitPricePage(@Valid UnitPricePageReqVO pageVO) {
        PageResult<UnitPriceDO> pageResult = unitPriceService.getUnitPricePage(pageVO);
        return success(UnitPriceConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出能源单价配置 Excel")
    public void exportUnitPriceExcel(@Valid UnitPriceExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<UnitPriceDO> list = unitPriceService.getUnitPriceList(exportReqVO);
        // 导出 Excel
        List<UnitPriceExcelVO> datas = UnitPriceConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "能源单价配置.xls", "数据", UnitPriceExcelVO.class, datas);
    }

}
