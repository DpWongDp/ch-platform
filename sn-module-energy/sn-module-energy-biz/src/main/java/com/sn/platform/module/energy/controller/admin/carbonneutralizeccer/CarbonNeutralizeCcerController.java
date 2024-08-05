package com.sn.platform.module.energy.controller.admin.carbonneutralizeccer;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.*;
import com.sn.platform.module.energy.convert.carbonneutralizeccer.CarbonNeutralizeCcerConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeccer.CarbonNeutralizeCcerDO;
import com.sn.platform.module.energy.service.carbonneutralizeccer.CarbonNeutralizeCcerService;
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

@Tag(name = "管理后台 - 碳中和CCER")
@RestController
@RequestMapping("/energy/carbon-neutralize-ccer")
@Validated
public class CarbonNeutralizeCcerController {

    @Resource
    private CarbonNeutralizeCcerService carbonNeutralizeCcerService;

    @PostMapping("/create")
    @Operation(summary = "创建碳中和CCER")
    public CommonResult<Long> createCarbonNeutralizeCcer(@Valid @RequestBody CarbonNeutralizeCcerCreateReqVO createReqVO) {
        return success(carbonNeutralizeCcerService.createCarbonNeutralizeCcer(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳中和CCER")
    public CommonResult<Boolean> updateCarbonNeutralizeCcer(@Valid @RequestBody CarbonNeutralizeCcerUpdateReqVO updateReqVO) {
        carbonNeutralizeCcerService.updateCarbonNeutralizeCcer(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳中和CCER")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteCarbonNeutralizeCcer(@RequestParam("id") Long id) {
        carbonNeutralizeCcerService.deleteCarbonNeutralizeCcer(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量碳中和CCER")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchCarbonNeutralizeCcer(@RequestParam("ids") Set<Long> ids) {
        carbonNeutralizeCcerService.deleteBatchCarbonNeutralizeCcer(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳中和CCER")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<CarbonNeutralizeCcerRespVO> getCarbonNeutralizeCcer(@RequestParam("id") Long id) {
        CarbonNeutralizeCcerDO carbonNeutralizeCcer = carbonNeutralizeCcerService.getCarbonNeutralizeCcer(id);
        return success(CarbonNeutralizeCcerConvert.INSTANCE.convert(carbonNeutralizeCcer));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有碳中和CCER")
    public CommonResult<List<CarbonNeutralizeCcerRespVO>> getAllCarbonNeutralizeCcer() {
        List<CarbonNeutralizeCcerDO> list = carbonNeutralizeCcerService.getAllCarbonNeutralizeCcerList();
        return success(CarbonNeutralizeCcerConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得碳中和CCER列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<CarbonNeutralizeCcerRespVO>> getCarbonNeutralizeCcerList(@RequestParam("ids") Collection<Long> ids) {
        List<CarbonNeutralizeCcerDO> list = carbonNeutralizeCcerService.getCarbonNeutralizeCcerList(ids);
        return success(CarbonNeutralizeCcerConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳中和CCER分页")
    public CommonResult<PageResult<CarbonNeutralizeCcerRespVO>> getCarbonNeutralizeCcerPage(@Valid CarbonNeutralizeCcerPageReqVO pageVO) {
        PageResult<CarbonNeutralizeCcerDO> pageResult = carbonNeutralizeCcerService.getCarbonNeutralizeCcerPage(pageVO);
        return success(CarbonNeutralizeCcerConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳中和CCER Excel")
    @OperateLog(type = EXPORT)
    public void exportCarbonNeutralizeCcerExcel(@Valid CarbonNeutralizeCcerExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarbonNeutralizeCcerDO> list = carbonNeutralizeCcerService.getCarbonNeutralizeCcerList(exportReqVO);
        // 导出 Excel
        List<CarbonNeutralizeCcerExcelVO> datas = CarbonNeutralizeCcerConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "碳中和CCER.xls", "数据", CarbonNeutralizeCcerExcelVO.class, datas);
    }

}
