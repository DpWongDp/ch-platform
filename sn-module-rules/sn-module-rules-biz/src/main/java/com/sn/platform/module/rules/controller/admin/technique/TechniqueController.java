package com.sn.platform.module.rules.controller.admin.technique;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.rules.controller.admin.technique.vo.*;
import com.sn.platform.module.rules.convert.technique.TechniqueConvert;
import com.sn.platform.module.rules.dal.dataobject.technique.TechniqueDO;
import com.sn.platform.module.rules.service.technique.TechniqueService;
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

@Tag(name = "管理后台 - 生产工艺")
@RestController
@RequestMapping("/rules/technique")
@Validated
public class TechniqueController {

    @Resource
    private TechniqueService techniqueService;

    @PostMapping("/create")
    @Operation(summary = "创建生产工艺")
    @PreAuthorize("@ss.hasPermission('rules:technique:create')")
    public CommonResult<String> createTechnique(@Valid @RequestBody TechniqueCreateReqVO createReqVO) {
        return success(techniqueService.createTechnique(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产工艺")
    @PreAuthorize("@ss.hasPermission('rules:technique:update')")
    public CommonResult<Boolean> updateTechnique(@Valid @RequestBody TechniqueUpdateReqVO updateReqVO) {
        techniqueService.updateTechnique(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产工艺")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rules:technique:delete')")
    public CommonResult<Boolean> deleteTechnique(@RequestParam("id") String id) {
        techniqueService.deleteTechnique(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量生产工艺")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rules:technique:delete')")
    public CommonResult<Boolean> deleteBatchTechnique(@RequestParam("ids") Set<String> ids) {
        techniqueService.deleteBatchTechnique(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产工艺")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('rules:technique:query')")
    public CommonResult<TechniqueRespVO> getTechnique(@RequestParam("id") String id) {
        TechniqueDO technique = techniqueService.getTechnique(id);
        return success(TechniqueConvert.INSTANCE.convert(technique));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有生产工艺")
    @PreAuthorize("@ss.hasPermission('rules:technique:query')")
    public CommonResult<List<TechniqueRespVO>> getAllTechnique() {
        List<TechniqueDO> list = techniqueService.getAllTechniqueList();
        return success(TechniqueConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得生产工艺列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('rules:technique:query')")
    public CommonResult<List<TechniqueRespVO>> getTechniqueList(@RequestParam("ids") Collection<String> ids) {
        List<TechniqueDO> list = techniqueService.getTechniqueList(ids);
        return success(TechniqueConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产工艺分页")
    @PreAuthorize("@ss.hasPermission('rules:technique:query')")
    public CommonResult<PageResult<TechniqueRespVO>> getTechniquePage(@Valid TechniquePageReqVO pageVO) {
        PageResult<TechniqueDO> pageResult = techniqueService.getTechniquePage(pageVO);
        return success(TechniqueConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产工艺 Excel")
    @PreAuthorize("@ss.hasPermission('rules:technique:export')")
    @OperateLog(type = EXPORT)
    public void exportTechniqueExcel(@Valid TechniqueExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TechniqueDO> list = techniqueService.getTechniqueList(exportReqVO);
        // 导出 Excel
        List<TechniqueExcelVO> datas = TechniqueConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "生产工艺.xls", "数据", TechniqueExcelVO.class, datas);
    }

}
