package com.sn.platform.module.building.controller.admin.depreciationsummary;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.depreciationsummary.vo.DepreciationSummaryPageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationsummary.vo.DepreciationSummaryPageRespVO;
import com.sn.platform.module.building.controller.admin.depreciationsummary.vo.DepreciationSummaryStatisticsRespVO;
import com.sn.platform.module.building.service.depreciationsummary.DepreciationSummaryImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * <h1>资产折旧汇总记录</h1>
 * @author laona
 * @since 2025/1/3
 */
@Tag(name = "管理后台 - 资产折旧汇总记录")
@RestController
@RequestMapping("/building/depreciation-summary")
@Validated
public class DepreciationSummaryController {

    @Resource
    private DepreciationSummaryImpl depreciationSummary;

    @GetMapping("/account/statistics")
    @Operation(summary = "资产相关统计")
    public CommonResult<DepreciationSummaryStatisticsRespVO> statisticsAccount() {
        return success(depreciationSummary.statisticsAccount());
    }

    @GetMapping("/account/valuable/statistics")
    @Operation(summary = "原总值相关统计")
    public CommonResult<DepreciationSummaryStatisticsRespVO> statisticsValuableOfAccount() {
        return success(depreciationSummary.statisticsValuableOfAccount());
    }

    @GetMapping("/account/depreciation/statistics")
    @Operation(summary = "折旧额相关统计")
    public CommonResult<DepreciationSummaryStatisticsRespVO> statisticsDepreciationOfAccount() {
        return success(depreciationSummary.statisticsDepreciationValueOfAccount());
    }

    @GetMapping("/account/residual/statistics")
    @Operation(summary = "残值相关统计")
    public CommonResult<DepreciationSummaryStatisticsRespVO> statisticsResidualOfAccount() {
        return success(depreciationSummary.statisticsResidualOfAccount());
    }

    @GetMapping("/page")
    @Operation(summary = "数据列表")
    public CommonResult<PageResult<DepreciationSummaryPageRespVO>> statisticsPage(DepreciationSummaryPageReqVO pageReqVO) {
        if (pageReqVO == null) {
            pageReqVO = new DepreciationSummaryPageReqVO();
        }
        return success(depreciationSummary.statisticsPage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出折旧汇总 Excel")
    public void exportStatisticsExcel(DepreciationSummaryPageReqVO pageReqVO, HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        pageReqVO.setPageNo(1);
        List<DepreciationSummaryPageRespVO> list = Optional.ofNullable(depreciationSummary.statisticsPage(pageReqVO))
                .map(PageResult::getList)
                .orElse(List.of());
        // 导出 Excel
        ExcelUtils.write(response, "导出折旧汇总.xls", "数据", DepreciationSummaryPageRespVO.class, list);
    }

}
