package com.sn.platform.module.energy.controller.admin.carbonpricedata;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.*;
import com.sn.platform.module.energy.convert.carbonpricedata.CarbonPriceDataConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonpricedata.CarbonPriceDataDO;
import com.sn.platform.module.energy.service.carbonpricedata.CarbonPriceDataService;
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
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 碳定价数据")
@RestController
@RequestMapping("/energy/carbon-price-data")
@Validated
public class CarbonPriceDataController {

    @Resource
    private CarbonPriceDataService carbonPriceDataService;

    @PostMapping("/create")
    @Operation(summary = "创建碳定价数据")
    public CommonResult<Long> createCarbonPriceData(@Valid @RequestBody CarbonPriceDataCreateReqVO createReqVO) {
        return success(carbonPriceDataService.createCarbonPriceData(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳定价数据")
    public CommonResult<Boolean> updateCarbonPriceData(@Valid @RequestBody CarbonPriceDataUpdateReqVO updateReqVO) {
        carbonPriceDataService.updateCarbonPriceData(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳定价数据")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteCarbonPriceData(@RequestParam("id") Long id) {
        carbonPriceDataService.deleteCarbonPriceData(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量碳定价数据")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchCarbonPriceData(@RequestParam("ids") Set<Long> ids) {
        carbonPriceDataService.deleteBatchCarbonPriceData(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳定价数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<CarbonPriceDataRespVO> getCarbonPriceData(@RequestParam("id") Long id) {
        CarbonPriceDataDO carbonPriceData = carbonPriceDataService.getCarbonPriceData(id);
        return success(CarbonPriceDataConvert.INSTANCE.convert(carbonPriceData));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有碳定价数据")
    public CommonResult<List<CarbonPriceDataRespVO>> getAllCarbonPriceData() {
        List<CarbonPriceDataDO> list = carbonPriceDataService.getAllCarbonPriceDataList();
        return success(CarbonPriceDataConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得碳定价数据列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<CarbonPriceDataRespVO>> getCarbonPriceDataList(@RequestParam("ids") Collection<Long> ids) {
        List<CarbonPriceDataDO> list = carbonPriceDataService.getCarbonPriceDataList(ids);
        return success(CarbonPriceDataConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳定价数据分页")
    public CommonResult<PageResult<CarbonPriceDataRespVO>> getCarbonPriceDataPage(@Valid CarbonPriceDataPageReqVO pageVO) {
        PageResult<CarbonPriceDataDO> pageResult = carbonPriceDataService.getCarbonPriceDataPage(pageVO);
        return success(CarbonPriceDataConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳定价数据 Excel")
    @OperateLog(type = EXPORT)
    public void exportCarbonPriceDataExcel(@Valid CarbonPriceDataExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarbonPriceDataDO> list = carbonPriceDataService.getCarbonPriceDataList(exportReqVO);
        // 导出 Excel
        List<CarbonPriceDataExcelVO> datas = CarbonPriceDataConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "碳定价数据.xls", "数据", CarbonPriceDataExcelVO.class, datas);
    }

}
