package com.sn.platform.module.energy.controller.admin.carbonletout;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.*;
import com.sn.platform.module.energy.convert.carbonletout.CarbonLetOutConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonletout.CarbonLetOutDO;
import com.sn.platform.module.energy.service.carbonletout.CarbonLetOutService;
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

@Tag(name = "管理后台 - 碳排放管理")
@RestController
@RequestMapping("/energy/carbon-let-out")
@Validated
public class CarbonLetOutController {

    @Resource
    private CarbonLetOutService carbonLetOutService;

    @PostMapping("/create")
    @Operation(summary = "创建碳排放管理")
    public CommonResult<Long> createCarbonLetOut(@Valid @RequestBody CarbonLetOutCreateReqVO createReqVO) {
        return success(carbonLetOutService.createCarbonLetOut(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳排放管理")
    public CommonResult<Boolean> updateCarbonLetOut(@Valid @RequestBody CarbonLetOutUpdateReqVO updateReqVO) {
        carbonLetOutService.updateCarbonLetOut(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳排放管理")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteCarbonLetOut(@RequestParam("id") Long id) {
        carbonLetOutService.deleteCarbonLetOut(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量碳排放管理")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchCarbonLetOut(@RequestParam("ids") Set<Long> ids) {
        carbonLetOutService.deleteBatchCarbonLetOut(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳排放管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<CarbonLetOutRespVO> getCarbonLetOut(@RequestParam("id") Long id) {
        CarbonLetOutDO carbonLetOut = carbonLetOutService.getCarbonLetOut(id);
        return success(CarbonLetOutConvert.INSTANCE.convert(carbonLetOut));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有碳排放管理")
    public CommonResult<List<CarbonLetOutRespVO>> getAllCarbonLetOut() {
        List<CarbonLetOutDO> list = carbonLetOutService.getAllCarbonLetOutList();
        return success(CarbonLetOutConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得碳排放管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<CarbonLetOutRespVO>> getCarbonLetOutList(@RequestParam("ids") Collection<Long> ids) {
        List<CarbonLetOutDO> list = carbonLetOutService.getCarbonLetOutList(ids);
        return success(CarbonLetOutConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳排放管理分页")
    public CommonResult<PageResult<CarbonLetOutRespVO>> getCarbonLetOutPage(@Valid CarbonLetOutPageReqVO pageVO) {
        PageResult<CarbonLetOutDO> pageResult = carbonLetOutService.getCarbonLetOutPage(pageVO);
        return success(CarbonLetOutConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳排放管理 Excel")
    @OperateLog(type = EXPORT)
    public void exportCarbonLetOutExcel(@Valid CarbonLetOutExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarbonLetOutDO> list = carbonLetOutService.getCarbonLetOutList(exportReqVO);
        // 导出 Excel
        List<CarbonLetOutExcelVO> datas = CarbonLetOutConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "碳排放管理.xls", "数据", CarbonLetOutExcelVO.class, datas);
    }

    @GetMapping("/count/energy-type")
    @Operation(summary = "报表-根据能源类型统计饼图")
    public CommonResult<CountToEnergyVO> countToEnergyType(CarbonLetOutCountVO vo){
        return success(carbonLetOutService.countToEnergyType(vo));
    }

    @GetMapping("/count/radius-type")
    @Operation(summary = "报表-根据范围类型统计饼图")
    public CommonResult<CountToRadiusVO> countToRadiusType(CarbonLetOutCountVO vo){
        return success(carbonLetOutService.countToRadiusType(vo));
    }

    @GetMapping("/count/device-distribute")
    @Operation(summary = "报表-设备排放分布条形图")
    public CommonResult<List<CountDeviceTypeVO>> countDeviceDistribute(CarbonLetOutCountVO vo){
        return success(carbonLetOutService.countDeviceDistribute(vo));
    }

    @GetMapping("/count/device-compare")
    @Operation(summary = "报表-设备排放比对条形图")
    public CommonResult<List<CountDeviceTypeCompareVO>> countDeviceCompare(CarbonLetOutCountVO vo){
        return success(carbonLetOutService.countDeviceCompare(vo));
    }

    @GetMapping("/count/energy-compare")
    @Operation(summary = "报表-能源排放比对条形图")
    public CommonResult<List<CountDeviceTypeCompareVO>> countEnergyCompare(CarbonLetOutCountVO vo){
        return success(carbonLetOutService.countEnergyCompare(vo));
    }

}
