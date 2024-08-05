package com.sn.platform.module.risk.controller.admin.riskinfo;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.*;
import com.sn.platform.module.risk.convert.riskinfo.RiskInfoConvert;
import com.sn.platform.module.risk.dal.dataobject.riskinfo.RiskInfoDO;
import com.sn.platform.module.risk.service.riskinfo.RiskInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 安全风险管理-风险清单")
@RestController
@RequestMapping("/risk/info")
@Validated
public class RiskInfoController {

    @Resource
    private RiskInfoService infoService;

    @PostMapping("/create")
    @Operation(summary = "创建安全风险管理-风险清单")
    @PreAuthorize("@ss.hasPermission('risk:info:create')")
    public CommonResult<Long> createInfo(@Valid @RequestBody RiskInfoCreateReqVO createReqVO) {
        return success(infoService.createInfo(createReqVO));
    }

    @PostMapping("/assess-task-create")
    @Operation(summary = "创建安全风险清单绑定评估(业务员新增)")
    @PreAuthorize("@ss.hasPermission('risk:info:create')")
    public CommonResult<Long> createBindAssessTask(@Valid @RequestBody RiskInfoCreateReqVO createReqVO) {
        return success(infoService.createBindAssessTask(createReqVO));
    }

    @PostMapping("/report-task-create")
    @Operation(summary = "创建安全风险清单绑定评估(安全员新增)")
    @PreAuthorize("@ss.hasPermission('risk:info:create')")
    public CommonResult<Long> createBindReportTask(@Valid @RequestBody RiskInfoCreateReqVO createReqVO) {
        return success(infoService.createBindReportTask(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全风险管理-风险清单")
    @PreAuthorize("@ss.hasPermission('risk:info:update')")
    public CommonResult<Boolean> updateInfo(@Valid @RequestBody RiskInfoUpdateReqVO updateReqVO) {
        infoService.updateInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全风险管理-风险清单")
    @Parameter(name = "id", description = "编号", required = true)
    @Parameter(name = "version", description = "版本", required = true)
    @PreAuthorize("@ss.hasPermission('risk:info:delete')")
    public CommonResult<Boolean> deleteInfo(@RequestParam("id") Long id,@RequestParam("version") Integer version) {
        infoService.deleteInfo(id, version);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量安全风险管理-风险清单")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:info:delete')")
    public CommonResult<Boolean> deleteBatchInfo(@RequestParam("ids") Set<Long> ids) {
        infoService.deleteBatchInfo(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全风险管理-风险清单")
    @Parameters({
            @Parameter(name = "id", description = "编号", required = true, example = "1024"),
            @Parameter(name = "version", description = "版本号", required = true, example = "1")
    })
    @PreAuthorize("@ss.hasPermission('risk:info:query')")
    public CommonResult<RiskInfoRespVO> getInfo(@RequestParam("id") Long id,@RequestParam("version") Integer version) {
        RiskInfoDO info = infoService.getInfo(id, version);
        return success(RiskInfoConvert.INSTANCE.convert(info));
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全风险管理-风险清单列表")
    @PreAuthorize("@ss.hasPermission('risk:info:query')")
    public CommonResult<List<RiskInfoRespVO>> getInfoList(@Valid RiskInfoExportReqVO reqVO) {
        List<RiskInfoDO> list = infoService.getInfoList(reqVO);
        return success(RiskInfoConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全风险管理-风险清单分页")
    @PreAuthorize("@ss.hasPermission('risk:info:query')")
    public CommonResult<PageResult<RiskInfoRespVO>> getInfoPage(@Valid RiskInfoPageReqVO pageVO) {
        PageResult<RiskInfoDO> pageResult = infoService.getInfoPage(pageVO);
        return success(RiskInfoConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全风险管理-风险清单 Excel")
    @PreAuthorize("@ss.hasPermission('risk:info:export')")
    @OperateLog(type = EXPORT)
    public void exportInfoExcel(@Valid RiskInfoExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<RiskInfoDO> list = infoService.getInfoList(exportReqVO);
        // 导出 Excel
        List<RiskInfoExcelVO> datas = RiskInfoConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全风险管理-风险清单.xls", "数据", RiskInfoExcelVO.class, datas);
    }

    @GetMapping("/all-range-info")
    @Operation(summary = "获得所有安全风险范围列表")
    @PreAuthorize("@ss.hasPermission('risk:info:query')")
    public CommonResult<List<RiskInfoRespVO>> getAllRangeInfo(){
        return success(infoService.getAllRangeInfo());
    }

    @GetMapping("/report-page")
    @Operation(summary = "获得已发布报告的风险清单分页")
    @PreAuthorize("@ss.hasPermission('risk:info:query')")
    public CommonResult<PageResult<RiskInfoRespVO>> getReportInfoPage(@Valid RiskInfoPageReqVO pageVO) {
        PageResult<RiskInfoDO> pageResult = infoService.getReportInfoPage(pageVO);
        return success(RiskInfoConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/risk-count")
    @Operation(summary = "报表-风险统计数")
    @Parameter(name = "rangeType", description = "范围类型", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('risk:info:query')")
    public CommonResult<RiskInfoCountVO> getRiskInfoCount(@RequestParam("rangeType") Integer rangeType){
        return success(infoService.getRiskInfoCount(rangeType));
    }

    @GetMapping("/risk-level-count")
    @Operation(summary = "报表-风险等级统计数")
    @Parameter(name = "rangeType", description = "范围类型", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('risk:info:query')")
    public CommonResult<RiskLevelCountVO> getRiskLevelCount(@RequestParam("rangeType") Integer rangeType){
        return success(infoService.getRiskLevelCount(rangeType));
    }

    @GetMapping("/risk-range-count")
    @Operation(summary = "报表-风险范围统计数")
    @Parameter(name = "rangeType", description = "范围类型", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('risk:info:query')")
    public CommonResult<List<RiskRangeCountVO>> getRiskRangeCount(@RequestParam("rangeType") Integer rangeType){
        return success(infoService.getRiskRangeCount(rangeType));
    }

    @GetMapping("/refresh-init-data")
    @Operation(summary = "刷新初始数据")
    public CommonResult<String> refreshInitData(){
        infoService.refreshInitData();
        return success("OK");
    }

}
