package com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.*;
import com.sn.platform.module.energy.convert.carbonneutralizeelectricity.CarbonNeutralizeElectricityConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeelectricity.CarbonNeutralizeElectricityDO;
import com.sn.platform.module.energy.service.carbonneutralizeelectricity.CarbonNeutralizeElectricityService;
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

@Tag(name = "管理后台 - 碳中和-充电/光伏")
@RestController
@RequestMapping("/energy/carbon-neutralize-electricity")
@Validated
public class CarbonNeutralizeElectricityController {

    @Resource
    private CarbonNeutralizeElectricityService carbonNeutralizeElectricityService;

    @PostMapping("/create")
    @Operation(summary = "创建碳中和-充电/光伏")
    public CommonResult<Long> createCarbonNeutralizeElectricity(@Valid @RequestBody CarbonNeutralizeElectricityCreateReqVO createReqVO) {
        return success(carbonNeutralizeElectricityService.createCarbonNeutralizeElectricity(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳中和-充电/光伏")
    public CommonResult<Boolean> updateCarbonNeutralizeElectricity(@Valid @RequestBody CarbonNeutralizeElectricityUpdateReqVO updateReqVO) {
        carbonNeutralizeElectricityService.updateCarbonNeutralizeElectricity(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳中和-充电/光伏")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteCarbonNeutralizeElectricity(@RequestParam("id") Long id) {
        carbonNeutralizeElectricityService.deleteCarbonNeutralizeElectricity(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量碳中和-充电/光伏")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchCarbonNeutralizeElectricity(@RequestParam("ids") Set<Long> ids) {
        carbonNeutralizeElectricityService.deleteBatchCarbonNeutralizeElectricity(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳中和-充电/光伏")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<CarbonNeutralizeElectricityRespVO> getCarbonNeutralizeElectricity(@RequestParam("id") Long id) {
        CarbonNeutralizeElectricityDO carbonNeutralizeElectricity = carbonNeutralizeElectricityService.getCarbonNeutralizeElectricity(id);
        return success(CarbonNeutralizeElectricityConvert.INSTANCE.convert(carbonNeutralizeElectricity));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有碳中和-充电/光伏")
    public CommonResult<List<CarbonNeutralizeElectricityRespVO>> getAllCarbonNeutralizeElectricity() {
        List<CarbonNeutralizeElectricityDO> list = carbonNeutralizeElectricityService.getAllCarbonNeutralizeElectricityList();
        return success(CarbonNeutralizeElectricityConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得碳中和-充电/光伏列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<CarbonNeutralizeElectricityRespVO>> getCarbonNeutralizeElectricityList(@RequestParam("ids") Collection<Long> ids) {
        List<CarbonNeutralizeElectricityDO> list = carbonNeutralizeElectricityService.getCarbonNeutralizeElectricityList(ids);
        return success(CarbonNeutralizeElectricityConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳中和-充电/光伏分页")
    public CommonResult<PageResult<CarbonNeutralizeElectricityRespVO>> getCarbonNeutralizeElectricityPage(@Valid CarbonNeutralizeElectricityPageReqVO pageVO) {
        PageResult<CarbonNeutralizeElectricityDO> pageResult = carbonNeutralizeElectricityService.getCarbonNeutralizeElectricityPage(pageVO);
        return success(CarbonNeutralizeElectricityConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳中和-充电/光伏 Excel")
    @OperateLog(type = EXPORT)
    public void exportCarbonNeutralizeElectricityExcel(@Valid CarbonNeutralizeElectricityExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarbonNeutralizeElectricityDO> list = carbonNeutralizeElectricityService.getCarbonNeutralizeElectricityList(exportReqVO);
        // 导出 Excel
        List<CarbonNeutralizeElectricityExcelVO> datas = CarbonNeutralizeElectricityConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "碳中和-充电/光伏.xls", "数据", CarbonNeutralizeElectricityExcelVO.class, datas);
    }

}
