package com.sn.platform.module.energy.controller.admin.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.convert.metering.MeteringConvert;
import com.sn.platform.module.energy.dal.dataobject.metering.MeteringDO;
import com.sn.platform.module.energy.service.metering.MeteringService;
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

@Tag(name = "管理后台 - 电表,水表,气表用能")
@RestController
@RequestMapping("/energy/metering")
@Validated
public class MeteringController {

    @Resource
    private MeteringService meteringService;

    @PostMapping("/create")
    @Operation(summary = "创建电表,水表,气表用能")
    @PreAuthorize("@ss.hasPermission('energy:metering:create')")
    public CommonResult<Long> createMetering(@Valid @RequestBody MeteringCreateReqVO createReqVO) {
        return success(meteringService.createMetering(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新电表,水表,气表用能")
    @PreAuthorize("@ss.hasPermission('energy:metering:update')")
    public CommonResult<Boolean> updateMetering(@Valid @RequestBody MeteringUpdateReqVO updateReqVO) {
        meteringService.updateMetering(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除电表,水表,气表用能")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:metering:delete')")
    public CommonResult<Boolean> deleteMetering(@RequestParam("id") Long id) {
        meteringService.deleteMetering(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量电表,水表,气表用能")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:metering:delete')")
    public CommonResult<Boolean> deleteBatchMetering(@RequestParam("ids") Set<Long> ids) {
        meteringService.deleteBatchMetering(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得电表,水表,气表用能")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:metering:query')")
    public CommonResult<MeteringRespVO> getMetering(@RequestParam("id") Long id) {
        MeteringDO metering = meteringService.getMetering(id);
        return success(MeteringConvert.INSTANCE.convert(metering));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有电表,水表,气表用能")
    @PreAuthorize("@ss.hasPermission('energy:metering:query')")
    public CommonResult<List<MeteringRespVO>> getAllMetering() {
        List<MeteringDO> list = meteringService.getAllMeteringList();
        return success(MeteringConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得电表,水表,气表用能列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:metering:query')")
    public CommonResult<List<MeteringRespVO>> getMeteringList(@RequestParam("ids") Collection<Long> ids) {
        List<MeteringDO> list = meteringService.getMeteringList(ids);
        return success(MeteringConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得电表,水表,气表用能分页")
    @PreAuthorize("@ss.hasPermission('energy:metering:query')")
    public CommonResult<PageResult<MeteringRespVO>> getMeteringPage(@Valid MeteringPageReqVO pageVO) {
        PageResult<MeteringDO> pageResult = meteringService.getMeteringPage(pageVO);
        return success(MeteringConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出电表,水表,气表用能 Excel")
    @PreAuthorize("@ss.hasPermission('energy:metering:export')")
    @OperateLog(type = EXPORT)
    public void exportMeteringExcel(@Valid MeteringExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<MeteringDO> list = meteringService.getMeteringList(exportReqVO);
        // 导出 Excel
        List<MeteringExcelVO> datas = MeteringConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "电表,水表,气表用能.xls", "数据", MeteringExcelVO.class, datas);
    }
    
    @PutMapping("/update-batch")
    @Operation(summary = "更新电表,水表,气表用能")
    @PreAuthorize("@ss.hasPermission('energy:metering:update')")
    public CommonResult<Boolean> updateMetering(@Valid @RequestBody List<MeteringUpdateReqVO> updateReqVO) {
        meteringService.updateBatchMetering(updateReqVO);
        return success(true);
    }
    
    @GetMapping("/history/page")
    @Operation(summary = "获取电表,水表,气表历史记录", description = "最多不超过1w条")
    public CommonResult<PageResult<MeteringHistoryRespVO>> getEnergyMeteringHistoryPage(
            @Valid @RequestBody MeteringHistoryReqVO historyReqVO) {
        return success(meteringService.getEnergyMeteringHistoryPage(historyReqVO));
    }
}
