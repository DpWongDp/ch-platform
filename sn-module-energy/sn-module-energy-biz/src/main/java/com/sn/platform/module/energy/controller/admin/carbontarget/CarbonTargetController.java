package com.sn.platform.module.energy.controller.admin.carbontarget;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.*;
import com.sn.platform.module.energy.convert.carbontarget.CarbonTargetConvert;
import com.sn.platform.module.energy.dal.dataobject.carbontarget.CarbonTargetDO;
import com.sn.platform.module.energy.service.carbontarget.CarbonTargetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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

@Tag(name = "管理后台 - 碳目标管理")
@RestController
@RequestMapping("/energy/carbon-target")
@Validated
public class CarbonTargetController {

    @Resource
    private CarbonTargetService carbonTargetService;

    @PostMapping("/create")
    @Operation(summary = "创建碳目标管理")
    public CommonResult<Long> createCarbonTarget(@Valid @RequestBody CarbonTargetCreateReqVO createReqVO) {
        return success(carbonTargetService.createCarbonTarget(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳目标管理")
    public CommonResult<Boolean> updateCarbonTarget(@Valid @RequestBody CarbonTargetUpdateReqVO updateReqVO) {
        carbonTargetService.updateCarbonTarget(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳目标管理")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteCarbonTarget(@RequestParam("id") Long id) {
        carbonTargetService.deleteCarbonTarget(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量碳目标管理")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchCarbonTarget(@RequestParam("ids") Set<Long> ids) {
        carbonTargetService.deleteBatchCarbonTarget(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳目标管理")
    @Parameters({
            @Parameter(name = "id", description = "编号",example = "1024"),
            @Parameter(name = "year", description = "年份",example = "2024")
    })
    public CommonResult<CarbonTargetRespVO> getCarbonTarget(@RequestParam(value = "id", required = false) Long id,
                                                            @RequestParam(value = "year", required = false) String year) {
        CarbonTargetDO carbonTarget = carbonTargetService.getCarbonTarget(id,year);
        return success(CarbonTargetConvert.INSTANCE.convert(carbonTarget));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有碳目标管理")
    public CommonResult<List<CarbonTargetRespVO>> getAllCarbonTarget() {
        List<CarbonTargetDO> list = carbonTargetService.getAllCarbonTargetList();
        return success(CarbonTargetConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得碳目标管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<CarbonTargetRespVO>> getCarbonTargetList(@RequestParam("ids") Collection<Long> ids) {
        List<CarbonTargetDO> list = carbonTargetService.getCarbonTargetList(ids);
        return success(CarbonTargetConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳目标管理分页")
    public CommonResult<PageResult<CarbonTargetRespVO>> getCarbonTargetPage(@Valid CarbonTargetPageReqVO pageVO) {
        PageResult<CarbonTargetDO> pageResult = carbonTargetService.getCarbonTargetPage(pageVO);
        return success(CarbonTargetConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳目标管理 Excel")
    @OperateLog(type = EXPORT)
    public void exportCarbonTargetExcel(@Valid CarbonTargetExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarbonTargetDO> list = carbonTargetService.getCarbonTargetList(exportReqVO);
        // 导出 Excel
        List<CarbonTargetExcelVO> datas = CarbonTargetConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "碳目标管理.xls", "数据", CarbonTargetExcelVO.class, datas);
    }

}
