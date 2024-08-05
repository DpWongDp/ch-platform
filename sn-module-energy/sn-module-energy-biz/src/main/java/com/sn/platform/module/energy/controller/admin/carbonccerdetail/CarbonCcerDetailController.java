package com.sn.platform.module.energy.controller.admin.carbonccerdetail;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.*;
import com.sn.platform.module.energy.convert.carbonccerdetail.CarbonCcerDetailConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonccerdetail.CarbonCcerDetailDO;
import com.sn.platform.module.energy.service.carbonccerdetail.CarbonCcerDetailService;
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

@Tag(name = "管理后台 - 碳中和CCER明细")
@RestController
@RequestMapping("/energy/carbon-ccer-detail")
@Validated
public class CarbonCcerDetailController {

    @Resource
    private CarbonCcerDetailService carbonCcerDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建碳中和CCER明细")
    public CommonResult<Long> createCarbonCcerDetail(@Valid @RequestBody CarbonCcerDetailCreateReqVO createReqVO) {
        return success(carbonCcerDetailService.createCarbonCcerDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳中和CCER明细")
    public CommonResult<Boolean> updateCarbonCcerDetail(@Valid @RequestBody CarbonCcerDetailUpdateReqVO updateReqVO) {
        carbonCcerDetailService.updateCarbonCcerDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳中和CCER明细")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteCarbonCcerDetail(@RequestParam("id") Long id) {
        carbonCcerDetailService.deleteCarbonCcerDetail(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量碳中和CCER明细")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchCarbonCcerDetail(@RequestParam("ids") Set<Long> ids) {
        carbonCcerDetailService.deleteBatchCarbonCcerDetail(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳中和CCER明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<CarbonCcerDetailRespVO> getCarbonCcerDetail(@RequestParam("id") Long id) {
        CarbonCcerDetailDO carbonCcerDetail = carbonCcerDetailService.getCarbonCcerDetail(id);
        return success(CarbonCcerDetailConvert.INSTANCE.convert(carbonCcerDetail));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有碳中和CCER明细")
    public CommonResult<List<CarbonCcerDetailRespVO>> getAllCarbonCcerDetail() {
        List<CarbonCcerDetailDO> list = carbonCcerDetailService.getAllCarbonCcerDetailList();
        return success(CarbonCcerDetailConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得碳中和CCER明细列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<CarbonCcerDetailRespVO>> getCarbonCcerDetailList(@RequestParam("ids") Collection<Long> ids) {
        List<CarbonCcerDetailDO> list = carbonCcerDetailService.getCarbonCcerDetailList(ids);
        return success(CarbonCcerDetailConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳中和CCER明细分页")
    public CommonResult<PageResult<CarbonCcerDetailRespVO>> getCarbonCcerDetailPage(@Valid CarbonCcerDetailPageReqVO pageVO) {
        PageResult<CarbonCcerDetailDO> pageResult = carbonCcerDetailService.getCarbonCcerDetailPage(pageVO);
        return success(CarbonCcerDetailConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳中和CCER明细 Excel")
    @OperateLog(type = EXPORT)
    public void exportCarbonCcerDetailExcel(@Valid CarbonCcerDetailExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarbonCcerDetailDO> list = carbonCcerDetailService.getCarbonCcerDetailList(exportReqVO);
        // 导出 Excel
        List<CarbonCcerDetailExcelVO> datas = CarbonCcerDetailConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "碳中和CCER明细.xls", "数据", CarbonCcerDetailExcelVO.class, datas);
    }

}
