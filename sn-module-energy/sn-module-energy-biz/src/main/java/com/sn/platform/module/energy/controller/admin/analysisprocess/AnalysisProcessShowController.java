package com.sn.platform.module.energy.controller.admin.analysisprocess;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.analysisprocess.vo.*;
import com.sn.platform.module.energy.convert.analysisprocess.AnalysisProcessConvert;
import com.sn.platform.module.energy.enums.QuantityTypeConstants;
import com.sn.platform.module.energy.service.analysisprocess.AnalysisProcessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 能效分析")
@RestController
@RequestMapping("/energy/analysis-process-show")
@Validated
public class AnalysisProcessShowController {

    @Resource
    private AnalysisProcessService analysisProcessService;


    @PostMapping("/product-statistics-product")
    @Operation(summary = "产品能耗统计-单位电、水、气图")
    @PreAuthorize("@ss.hasPermission('energy:statistics-product:query')")
    public CommonResult< List<AnalysisProductEnergyStatisticsRespVO>> productEnergyStatistics(@Valid @RequestBody AnalysisProductEnergyStatisticsReqVO productStatisticsReqVO) throws ParseException {
        return success(analysisProcessService.productEnergyStatistics(productStatisticsReqVO));
    }

    @GetMapping("/page-statistics-product")
    @Operation(summary = "产品能耗统计-产品能耗统计分页")
    @PreAuthorize("@ss.hasPermission('energy:statistics-product:query')")
    public CommonResult<PageResult<AnalysisProcessGroupPageVO>> getProductProcessPage(@Valid AnalysisProcessPageReqVO pageVO) throws ParseException {
        PageResult<AnalysisProcessGroupPageVO> pageResult = analysisProcessService.getAnalysisProcessPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-statistics-product")
    @Operation(summary = "产品能耗统计-导出产品能耗统计 Excel")
    @PreAuthorize("@ss.hasPermission('energy:statistics-product:export')")
    @OperateLog(type = EXPORT)
    public void exportProductProcessExcel(@Valid AnalysisProcessExportReqVO exportReqVO,
                                           HttpServletResponse response) throws IOException, ParseException {
        List<AnalysisProcessGroupPageVO> list = analysisProcessService.getAnalysisProcessList(exportReqVO);
        // 导出 Excel
        List<AnalysisProcessExcelVO> datas = AnalysisProcessConvert.INSTANCE.convertList02(list);
        if (datas.size() > 0) {
            for (AnalysisProcessExcelVO data : datas) {
                data.setTotalFee(data.getTotalFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                data.setTotalGasFee(data.getTotalGasFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                data.setTotalElectFee(data.getTotalElectFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                data.setTotalWaterFee(data.getTotalWaterFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
            }
        }
        ExcelUtils.write(response, "产品能耗统计.xls", "数据", AnalysisProcessExcelVO.class, datas);
    }



    @PostMapping("/fx-product-analysis")
    @Operation(summary = "产品能耗分析-单位电、水、气图")
    @PreAuthorize("@ss.hasPermission('energy:analysis-product:query')")
    public CommonResult<List<AnalysisFxProductEnergyRespVO>> fxProductEnergyStatistics(@Valid @RequestBody AnalysisProductEnergyStatisticsReqVO productStatisticsReqVO) throws ParseException {
        return success(analysisProcessService.fxProductEnergyStatistics(productStatisticsReqVO));
    }

    @GetMapping("/page-product-analysis")
    @Operation(summary = "产品能耗分析--获得产品能耗分析分页")
    @PreAuthorize("@ss.hasPermission('energy:analysis-product:query')")
    public CommonResult<PageResult<AnalysisProcessGroupPageVO>> getAnalysisProductPage(@Valid AnalysisProcessPageReqVO pageVO) throws ParseException {
        PageResult<AnalysisProcessGroupPageVO> pageResult = analysisProcessService.getAnalysisProcessPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-product-analysis")
    @Operation(summary = "产品能耗分析-导出产品能耗分析 Excel")
    @PreAuthorize("@ss.hasPermission('energy:analysis-product:export')")
    @OperateLog(type = EXPORT)
    public void exportAnalysisProductExcel(@Valid AnalysisProcessExportReqVO exportReqVO,
                                           HttpServletResponse response) throws IOException, ParseException {
        List<AnalysisProcessGroupPageVO> list = analysisProcessService.getAnalysisProcessList(exportReqVO);
        // 导出 Excel
        List<AnalysisProcessExcelVO> datas = AnalysisProcessConvert.INSTANCE.convertList02(list);
        if (datas.size() > 0) {
            for (AnalysisProcessExcelVO analysisProcessGroupPageVO : datas) {
                QuantityTypeConstants quan = QuantityTypeConstants.of(analysisProcessGroupPageVO.getQuantityType());
                if (quan != null) {
                    analysisProcessGroupPageVO.setActualProduct(analysisProcessGroupPageVO.getActualProduct().concat(quan.getUnit()));
                }
                analysisProcessGroupPageVO.setTotalFee(analysisProcessGroupPageVO.getTotalFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                analysisProcessGroupPageVO.setTotalGasFee(analysisProcessGroupPageVO.getTotalGasFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                analysisProcessGroupPageVO.setTotalElectFee(analysisProcessGroupPageVO.getTotalElectFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                analysisProcessGroupPageVO.setTotalWaterFee(analysisProcessGroupPageVO.getTotalWaterFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
            }
        }
        ExcelUtils.write(response, "产品能耗对比.xls", "数据", AnalysisProcessExcelVO.class, datas);
    }



    @PostMapping("/workmanship-energy-statistics")
    @Operation(summary = "工艺能耗统计-单位电、水、气图")
    @PreAuthorize("@ss.hasPermission('energy:statistics-workmanship:query')")
    public CommonResult<List<AnalysisProductEnergyStatisticsRespVO>> workmanshipEnergyStatistics(@Valid @RequestBody AnalysisWorkmanShipEnergyStatisticsReqVO energyStatisticsReqVO) throws ParseException {
        return success(analysisProcessService.workmanshipEnergyStatistics(energyStatisticsReqVO));
    }

    @GetMapping("/page-workmanship-statistics")
    @Operation(summary = "工艺能耗统计-获得工艺能耗统计分页")
    @PreAuthorize("@ss.hasPermission('energy:statistics-workmanship:query')")
    public CommonResult<PageResult<AnalysisProcessGroupPageVO>> getStatisticsWorkmanShipPage(@Valid AnalysisProcessPageReqVO pageVO) throws ParseException {
        PageResult<AnalysisProcessGroupPageVO> pageResult = analysisProcessService.getAnalysisProcessPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-workmanship-statistics")
    @Operation(summary = "工艺能耗统计-导出工艺能耗统计 Excel")
    @PreAuthorize("@ss.hasPermission('energy:statistics-workmanship:export')")
    @OperateLog(type = EXPORT)
    public void exportStatisticsWorkmanShipExcel(@Valid AnalysisProcessExportReqVO exportReqVO,
                                           HttpServletResponse response) throws IOException, ParseException {
        List<AnalysisProcessGroupPageVO> list = analysisProcessService.getAnalysisProcessList(exportReqVO);
        // 导出 Excel
        List<AnalysisWorkmanShipExcelVO> datas = AnalysisProcessConvert.INSTANCE.convertList03(list);
        if (datas.size() > 0) {
            for (AnalysisWorkmanShipExcelVO data : datas) {
                data.setTotalFee(data.getTotalFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                data.setTotalGasFee(data.getTotalGasFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                data.setTotalElectFee(data.getTotalElectFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                data.setTotalWaterFee(data.getTotalWaterFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
            }
        }
        ExcelUtils.write(response, "工艺能耗统计.xls", "数据", AnalysisWorkmanShipExcelVO.class, datas);
    }



    @PostMapping("/fx-workmanship-analysis")
    @Operation(summary = "工艺能耗分析-单位电、水、气图")
    @PreAuthorize("@ss.hasPermission('energy:analysis-workmanship:query')")
    public CommonResult<List<AnalysisFxProductEnergyRespVO>> fxWorkmanshipEnergyStatistics(@Valid @RequestBody AnalysisWorkmanShipEnergyStatisticsReqVO energyStatisticsReqVO) throws ParseException {
        return success(analysisProcessService.fxWorkmanshipEnergyStatistics(energyStatisticsReqVO));
    }


    @GetMapping("/page-workmanship-analysis")
    @Operation(summary = "工艺能耗分析-获得工艺能耗分析分页")
    @PreAuthorize("@ss.hasPermission('energy:analysis-workmanship:query')")
    public CommonResult<PageResult<AnalysisProcessGroupPageVO>> getAnalysisWorkmanShipPage(@Valid AnalysisProcessPageReqVO pageVO) throws ParseException {
        PageResult<AnalysisProcessGroupPageVO> pageResult = analysisProcessService.getAnalysisProcessPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-workmanship-analysis")
    @Operation(summary = "工艺能耗分析-导出工艺能耗分析 Excel")
    @PreAuthorize("@ss.hasPermission('energy:analysis-workmanship:export')")
    @OperateLog(type = EXPORT)
    public void exportAnalysisWorkmanShipExcel(@Valid AnalysisProcessExportReqVO exportReqVO,
                                           HttpServletResponse response) throws IOException, ParseException {
        List<AnalysisProcessGroupPageVO> list = analysisProcessService.getAnalysisProcessList(exportReqVO);
        // 导出 Excel
        List<AnalysisWorkmanShipFxExcelVO> datas = AnalysisProcessConvert.INSTANCE.convertList04(list);
        if (datas.size() > 0) {
            for (AnalysisWorkmanShipFxExcelVO data : datas) {
                data.setTotalFee(data.getTotalFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                data.setTotalGasFee(data.getTotalGasFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                data.setTotalElectFee(data.getTotalElectFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
                data.setTotalWaterFee(data.getTotalWaterFee().divide(BigDecimal.valueOf(10000),4,BigDecimal.ROUND_HALF_UP));
            }
        }
        ExcelUtils.write(response, "工艺能耗对比.xls", "数据", AnalysisWorkmanShipFxExcelVO.class, datas);
    }

}
