package com.sn.platform.module.risk.controller.admin.accident;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.accident.vo.*;
import com.sn.platform.module.risk.convert.accident.AccidentTypeConvert;
import com.sn.platform.module.risk.dal.dataobject.accident.AccidentTypeDO;
import com.sn.platform.module.risk.service.accident.AccidentTypeService;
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

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 安全风险管理-事故类型")
@RestController
@RequestMapping("/risk/accident-type")
@Validated
public class AccidentTypeController {

    @Resource
    private AccidentTypeService accidentTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建安全风险管理-事故类型")
    @PreAuthorize("@ss.hasPermission('risk:accident-type:create')")
    public CommonResult<Long> createAccidentType(@Valid @RequestBody AccidentTypeCreateReqVO createReqVO) {
        return success(accidentTypeService.createAccidentType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全风险管理-事故类型")
    @PreAuthorize("@ss.hasPermission('risk:accident-type:update')")
    public CommonResult<Boolean> updateAccidentType(@Valid @RequestBody AccidentTypeUpdateReqVO updateReqVO) {
        accidentTypeService.updateAccidentType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全风险管理-事故类型")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:accident-type:delete')")
    public CommonResult<Boolean> deleteAccidentType(@RequestParam("id") Long id) {
        accidentTypeService.deleteAccidentType(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全风险管理-事故类型")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:accident-type:query')")
    public CommonResult<AccidentTypeRespVO> getAccidentType(@RequestParam("id") Long id) {
        AccidentTypeDO accidentType = accidentTypeService.getAccidentType(id);
        return success(AccidentTypeConvert.INSTANCE.convert(accidentType));
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全风险管理-事故类型列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:accident-type:query')")
    public CommonResult<List<AccidentTypeRespVO>> getAccidentTypeList(@RequestParam("ids") Collection<Long> ids) {
        List<AccidentTypeDO> list = accidentTypeService.getAccidentTypeList(ids);
        return success(AccidentTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全风险管理-事故类型分页")
    @PreAuthorize("@ss.hasPermission('risk:accident-type:query')")
    public CommonResult<PageResult<AccidentTypeRespVO>> getAccidentTypePage(@Valid AccidentTypePageReqVO pageVO) {
        PageResult<AccidentTypeDO> pageResult = accidentTypeService.getAccidentTypePage(pageVO);
        return success(AccidentTypeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全风险管理-事故类型 Excel")
    @PreAuthorize("@ss.hasPermission('risk:accident-type:export')")
    @OperateLog(type = EXPORT)
    public void exportAccidentTypeExcel(@Valid AccidentTypeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<AccidentTypeDO> list = accidentTypeService.getAccidentTypeList(exportReqVO);
        // 导出 Excel
        List<AccidentTypeExcelVO> datas = AccidentTypeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全风险管理-事故类型.xls", "数据", AccidentTypeExcelVO.class, datas);
    }

}
