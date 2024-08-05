package com.sn.platform.module.energy.controller.admin.carbontradingplatform;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.*;
import com.sn.platform.module.energy.convert.carbontradingplatform.CarbonTradingPlatformConvert;
import com.sn.platform.module.energy.dal.dataobject.carbontradingplatform.CarbonTradingPlatformDO;
import com.sn.platform.module.energy.service.carbontradingplatform.CarbonTradingPlatformService;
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

@Tag(name = "管理后台 - 碳交易平台")
@RestController
@RequestMapping("/energy/carbon-trading-platform")
@Validated
public class CarbonTradingPlatformController {

    @Resource
    private CarbonTradingPlatformService carbonTradingPlatformService;

    @PostMapping("/create")
    @Operation(summary = "创建碳交易平台")
    public CommonResult<Long> createCarbonTradingPlatform(@Valid @RequestBody CarbonTradingPlatformCreateReqVO createReqVO) {
        return success(carbonTradingPlatformService.createCarbonTradingPlatform(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳交易平台")
    public CommonResult<Boolean> updateCarbonTradingPlatform(@Valid @RequestBody CarbonTradingPlatformUpdateReqVO updateReqVO) {
        carbonTradingPlatformService.updateCarbonTradingPlatform(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳交易平台")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteCarbonTradingPlatform(@RequestParam("id") Long id) {
        carbonTradingPlatformService.deleteCarbonTradingPlatform(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量碳交易平台")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchCarbonTradingPlatform(@RequestParam("ids") Set<Long> ids) {
        carbonTradingPlatformService.deleteBatchCarbonTradingPlatform(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳交易平台")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<CarbonTradingPlatformRespVO> getCarbonTradingPlatform(@RequestParam("id") Long id) {
        CarbonTradingPlatformDO carbonTradingPlatform = carbonTradingPlatformService.getCarbonTradingPlatform(id);
        return success(CarbonTradingPlatformConvert.INSTANCE.convert(carbonTradingPlatform));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有碳交易平台")
    public CommonResult<List<CarbonTradingPlatformRespVO>> getAllCarbonTradingPlatform() {
        List<CarbonTradingPlatformDO> list = carbonTradingPlatformService.getAllCarbonTradingPlatformList();
        return success(CarbonTradingPlatformConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得碳交易平台列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<CarbonTradingPlatformRespVO>> getCarbonTradingPlatformList(@RequestParam("ids") Collection<Long> ids) {
        List<CarbonTradingPlatformDO> list = carbonTradingPlatformService.getCarbonTradingPlatformList(ids);
        return success(CarbonTradingPlatformConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳交易平台分页")
    public CommonResult<PageResult<CarbonTradingPlatformRespVO>> getCarbonTradingPlatformPage(@Valid CarbonTradingPlatformPageReqVO pageVO) {
        PageResult<CarbonTradingPlatformDO> pageResult = carbonTradingPlatformService.getCarbonTradingPlatformPage(pageVO);
        return success(CarbonTradingPlatformConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳交易平台 Excel")
    @OperateLog(type = EXPORT)
    public void exportCarbonTradingPlatformExcel(@Valid CarbonTradingPlatformExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarbonTradingPlatformDO> list = carbonTradingPlatformService.getCarbonTradingPlatformList(exportReqVO);
        // 导出 Excel
        List<CarbonTradingPlatformExcelVO> datas = CarbonTradingPlatformConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "碳交易平台.xls", "数据", CarbonTradingPlatformExcelVO.class, datas);
    }

}
