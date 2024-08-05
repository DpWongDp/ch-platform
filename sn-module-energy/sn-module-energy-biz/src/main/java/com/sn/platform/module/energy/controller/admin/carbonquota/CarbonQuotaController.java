package com.sn.platform.module.energy.controller.admin.carbonquota;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.*;
import com.sn.platform.module.energy.convert.carbonquota.CarbonQuotaConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonquota.CarbonQuotaDO;
import com.sn.platform.module.energy.service.carbonquota.CarbonQuotaService;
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

@Tag(name = "管理后台 - 碳配额")
@RestController
@RequestMapping("/energy/carbon-quota")
@Validated
public class CarbonQuotaController {

    @Resource
    private CarbonQuotaService carbonQuotaService;

    @PostMapping("/create")
    @Operation(summary = "创建碳配额")
    public CommonResult<Long> createCarbonQuota(@Valid @RequestBody CarbonQuotaCreateReqVO createReqVO) {
        return success(carbonQuotaService.createCarbonQuota(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳配额")
    public CommonResult<Boolean> updateCarbonQuota(@Valid @RequestBody CarbonQuotaUpdateReqVO updateReqVO) {
        carbonQuotaService.updateCarbonQuota(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳配额")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteCarbonQuota(@RequestParam("id") Long id) {
        carbonQuotaService.deleteCarbonQuota(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量碳配额")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchCarbonQuota(@RequestParam("ids") Set<Long> ids) {
        carbonQuotaService.deleteBatchCarbonQuota(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳配额")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<CarbonQuotaRespVO> getCarbonQuota(@RequestParam("id") Long id) {
        CarbonQuotaDO carbonQuota = carbonQuotaService.getCarbonQuota(id);
        return success(CarbonQuotaConvert.INSTANCE.convert(carbonQuota));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有碳配额")
    public CommonResult<List<CarbonQuotaRespVO>> getAllCarbonQuota() {
        List<CarbonQuotaDO> list = carbonQuotaService.getAllCarbonQuotaList();
        return success(CarbonQuotaConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得碳配额列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<CarbonQuotaRespVO>> getCarbonQuotaList(@RequestParam("ids") Collection<Long> ids) {
        List<CarbonQuotaDO> list = carbonQuotaService.getCarbonQuotaList(ids);
        return success(CarbonQuotaConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳配额分页")
    public CommonResult<PageResult<CarbonQuotaRespVO>> getCarbonQuotaPage(@Valid CarbonQuotaPageReqVO pageVO) {
        PageResult<CarbonQuotaDO> pageResult = carbonQuotaService.getCarbonQuotaPage(pageVO);
        return success(CarbonQuotaConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳配额 Excel")
    @OperateLog(type = EXPORT)
    public void exportCarbonQuotaExcel(@Valid CarbonQuotaExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarbonQuotaDO> list = carbonQuotaService.getCarbonQuotaList(exportReqVO);
        // 导出 Excel
        List<CarbonQuotaExcelVO> datas = CarbonQuotaConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "碳配额.xls", "数据", CarbonQuotaExcelVO.class, datas);
    }

}
