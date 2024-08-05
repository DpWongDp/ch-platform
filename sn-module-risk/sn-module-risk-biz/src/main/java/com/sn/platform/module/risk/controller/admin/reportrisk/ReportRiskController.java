package com.sn.platform.module.risk.controller.admin.reportrisk;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.UpdateSortReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.*;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.convert.reportrisk.ReportRiskConvert;
import com.sn.platform.module.risk.dal.dataobject.reportrisk.ReportRiskDO;
import com.sn.platform.module.risk.enums.DictTypeConstants;
import com.sn.platform.module.risk.service.reportrisk.ReportRiskService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.apache.commons.lang.StringUtils;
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

@Tag(name = "管理后台 - 评估报告与清单绑定")
@RestController
@RequestMapping("/risk/report-risk")
@Validated
public class ReportRiskController {

    @Resource
    private ReportRiskService reportRiskService;
    @Resource
    private DictDataApi dictDataApi;

    @PostMapping("/create")
    @Operation(summary = "创建评估报告与清单绑定")
    public CommonResult<Long> createReportRisk(@Valid @RequestBody ReportRiskCreateReqVO createReqVO) {
        return success(reportRiskService.createReportRisk(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新评估报告与清单绑定")
    public CommonResult<Boolean> updateReportRisk(@Valid @RequestBody ReportRiskUpdateReqVO updateReqVO) {
        reportRiskService.updateReportRisk(updateReqVO);
        return success(true);
    }

    @PutMapping("/batch-update")
    @Operation(summary = "批量更新风险评估报告")
    public CommonResult<Boolean> batchUpdate(@Valid @RequestBody List<UpdateSortReqVO> vos) {
        reportRiskService.batchUpdate(vos);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除评估报告与清单绑定")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteReportRisk(@RequestParam("id") Long id) {
        reportRiskService.deleteReportRisk(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量评估报告与清单绑定")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:report:delete')")
    public CommonResult<Boolean> deleteBatchReportRisk(@RequestParam("ids") Set<Long> ids) {
        reportRiskService.deleteBatchReportRisk(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得评估报告与清单绑定")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<ReportRiskRespVO> getReportRisk(@RequestParam("id") Long id) {
        ReportRiskDO reportRisk = reportRiskService.getReportRisk(id);
        return success(ReportRiskConvert.INSTANCE.convert(reportRisk));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有评估报告与清单绑定")
    public CommonResult<List<ReportRiskRespVO>> getAllReportRisk() {
        List<ReportRiskDO> list = reportRiskService.getAllReportRiskList();
        return success(ReportRiskConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得评估报告与清单绑定列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<ReportRiskRespVO>> getReportRiskList(@RequestParam("ids") Collection<Long> ids) {
        List<ReportRiskDO> list = reportRiskService.getReportRiskList(ids);
        return success(ReportRiskConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得评估报告与清单绑定分页")
    public CommonResult<PageResult<ReportRiskRespVO>> getReportRiskPage(@Valid ReportRiskPageReqVO pageVO) {
        PageResult<ReportRiskDO> pageResult = reportRiskService.getReportRiskPage(pageVO);
        return success(ReportRiskConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/risk-info-page")
    @Operation(summary = "根据报告id获取风险清单(分页)")
    public CommonResult<PageResult<RiskInfoRespVO>> getRiskInfoPage(@Valid ReportRiskPageReqVO pageVO) {
        PageResult<RiskInfoRespVO> pageResult = reportRiskService.getRiskInfoPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/risk-info-list")
    @Operation(summary = "根据报告id获取风险清单(不分页)")
    public CommonResult<List<RiskInfoRespVO>> getRiskInfoList(@Valid ReportRiskPageReqVO pageVO) {
        return success(reportRiskService.getReportRiskList(pageVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出评估报告的风险清单 Excel")
    @OperateLog(type = EXPORT)
    public void exportReportRiskExcel(@Valid ReportRiskPageReqVO pageVO,
              HttpServletResponse response) throws IOException {
        List<RiskInfoRespVO> list = reportRiskService.getReportRiskList(pageVO);
        // 导出 Excel
        List<ReportRiskExcelVO> datas = ReportRiskConvert.INSTANCE.convertRiskInfoList(list);
        for(ReportRiskExcelVO data: datas){
            //填充安全风险因素
            if(StringUtils.isNotEmpty(data.getFactorType())){
                StringBuilder typeStr = new StringBuilder();
                String[] types = data.getFactorType().split(",");
                for(String t: types){
                    DictDataRespDTO checkedData = dictDataApi.getDictData(DictTypeConstants.RISK_SECURITY_FACTOR, t).getCheckedData();
                    if(null != checkedData){
                        typeStr.append(checkedData.getLabel()).append(",");
                    }
                }
                if(StringUtils.isNotEmpty(typeStr.toString())){
                    data.setFactorType(typeStr.substring(0, typeStr.toString().length() - 1));
                }
            }
            //填充事故导致危害
            if(StringUtils.isNotEmpty(data.getDetailHarm())){
                StringBuilder harmsStr = new StringBuilder();
                String[] harms = data.getDetailHarm().split(",");
                for(String h: harms){
                    DictDataRespDTO checkedData = dictDataApi.getDictData(DictTypeConstants.KNOWL_INCIDENT_TYPE, h).getCheckedData();
                    if(null != checkedData){
                        harmsStr.append(checkedData.getLabel()).append(",");
                    }
                }
                if(StringUtils.isNotEmpty(harmsStr.toString())){
                    data.setDetailHarm(harmsStr.substring(0, harmsStr.toString().length() - 1));
                }
            }
        }
        ExcelUtils.write(response, "评估报告-风险清单.xls", "数据", ReportRiskExcelVO.class, datas);
    }

}
