package com.sn.platform.module.knowl.controller.admin.risk;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.knowl.controller.admin.risk.vo.*;
import com.sn.platform.module.knowl.convert.risk.RiskConvert;
import com.sn.platform.module.knowl.dal.dataobject.risk.RiskDO;
import com.sn.platform.module.knowl.enums.DictTypeConstants;
import com.sn.platform.module.knowl.service.risk.RiskService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 安全知识行业风险库")
@RestController
@RequestMapping("/knowl/risk")
@Validated
public class RiskController {

    @Resource
    private RiskService riskService;
    @Resource
    private DictDataApi dictDataApi;

    @PostMapping("/upload-risk-file")
    @Operation(summary = "上传行业风险库文件")
    public CommonResult<String> uploadRiskFile(@NotNull(message = "文件附件不能为空") MultipartFile file) throws IOException {
        return success(riskService.uploadRiskFile(file));
    }

    @PostMapping("/create")
    @Operation(summary = "创建安全知识行业风险库")
    @PreAuthorize("@ss.hasPermission('knowl:risk:create')")
    public CommonResult<Long> createRisk(@Valid @RequestBody RiskCreateReqVO createReqVO) {
        return success(riskService.createRisk(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全知识行业风险库")
    @PreAuthorize("@ss.hasPermission('knowl:risk:update')")
    public CommonResult<Boolean> updateRisk(@Valid @RequestBody RiskUpdateReqVO updateReqVO) {
        riskService.updateRisk(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全知识行业风险库")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:risk:delete')")
    public CommonResult<Boolean> deleteRisk(@RequestParam("id") Long id) {
        riskService.deleteRisk(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量删除安全知识行业风险库")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:risk:delete')")
    public CommonResult<Boolean> deleteBatchRisk(@RequestParam("ids") Set<Long> ids) {
        riskService.deleteBatchRisk(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全知识行业风险库")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('knowl:risk:query')")
    public CommonResult<RiskRespVO> getRisk(@RequestParam("id") Long id) {
        RiskDO risk = riskService.getRisk(id);
        return success(RiskConvert.INSTANCE.convert(risk));
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全知识行业风险库列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('knowl:risk:query')")
    public CommonResult<List<RiskRespVO>> getRiskList(@RequestParam("ids") Collection<Long> ids) {
        List<RiskDO> list = riskService.getRiskList(ids);
        return success(RiskConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全知识行业风险库分页")
    @PreAuthorize("@ss.hasPermission('knowl:risk:query')")
    public CommonResult<PageResult<RiskRespVO>> getRiskPage(@Valid RiskPageReqVO pageVO) {
        PageResult<RiskDO> pageResult = riskService.getRiskPage(pageVO);
        return success(RiskConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全知识行业风险库 Excel")
    @PreAuthorize("@ss.hasPermission('knowl:risk:export')")
    @OperateLog(type = EXPORT)
    public void exportRiskExcel(@Valid RiskExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<RiskDO> list = riskService.getRiskList(exportReqVO);
        // 导出 Excel
        List<RiskExcelVO> datas = RiskConvert.INSTANCE.convertList02(list);
        for(RiskExcelVO data: datas){
            CommonResult<DictDataRespDTO> dictData = dictDataApi.getDictData(DictTypeConstants.KNOWL_RISK_TYPE, data.getRiskType());
            dictData.checkError();
            data.setRiskType(dictData.getData().getLabel());
        }
        ExcelUtils.write(response, "安全知识行业风险库.xls", "数据", RiskExcelVO.class, datas);
    }

}
