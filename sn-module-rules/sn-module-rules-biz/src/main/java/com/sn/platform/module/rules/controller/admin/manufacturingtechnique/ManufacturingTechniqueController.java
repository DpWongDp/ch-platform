package com.sn.platform.module.rules.controller.admin.manufacturingtechnique;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.*;
import com.sn.platform.module.rules.convert.manufacturingtechnique.ManufacturingTechniqueConvert;
import com.sn.platform.module.rules.dal.dataobject.manufacturingtechnique.ManufacturingTechniqueDO;
import com.sn.platform.module.rules.service.manufacturingtechnique.ManufacturingTechniqueService;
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

@Tag(name = "管理后台 - MES生产工艺")
@RestController
@RequestMapping("/rules/manufacturing-technique")
@Validated
public class ManufacturingTechniqueController {

    @Resource
    private ManufacturingTechniqueService manufacturingTechniqueService;

    @PostMapping("/create")
    @Operation(summary = "创建MES生产工艺")
    public CommonResult<String> createManufacturingTechnique(@Valid @RequestBody ManufacturingTechniqueCreateReqVO createReqVO) {
        return success(manufacturingTechniqueService.createManufacturingTechnique(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新MES生产工艺")
    public CommonResult<Boolean> updateManufacturingTechnique(@Valid @RequestBody ManufacturingTechniqueUpdateReqVO updateReqVO) {
        manufacturingTechniqueService.updateManufacturingTechnique(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除MES生产工艺")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteManufacturingTechnique(@RequestParam("id") String id) {
        manufacturingTechniqueService.deleteManufacturingTechnique(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量MES生产工艺")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchManufacturingTechnique(@RequestParam("ids") Set<String> ids) {
        manufacturingTechniqueService.deleteBatchManufacturingTechnique(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得MES生产工艺")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<ManufacturingTechniqueRespVO> getManufacturingTechnique(@RequestParam("id") String id) {
        ManufacturingTechniqueDO manufacturingTechnique = manufacturingTechniqueService.getManufacturingTechnique(id);
        return success(ManufacturingTechniqueConvert.INSTANCE.convert(manufacturingTechnique));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有MES生产工艺")
    public CommonResult<List<ManufacturingTechniqueRespVO>> getAllManufacturingTechnique() {
        List<ManufacturingTechniqueDO> list = manufacturingTechniqueService.getAllManufacturingTechniqueList();
        return success(ManufacturingTechniqueConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得MES生产工艺列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<ManufacturingTechniqueRespVO>> getManufacturingTechniqueList(@RequestParam("ids") Collection<String> ids) {
        List<ManufacturingTechniqueDO> list = manufacturingTechniqueService.getManufacturingTechniqueList(ids);
        return success(ManufacturingTechniqueConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得MES生产工艺分页")
    public CommonResult<PageResult<ManufacturingTechniqueRespVO>> getManufacturingTechniquePage(@Valid ManufacturingTechniquePageReqVO pageVO) {
        PageResult<ManufacturingTechniqueDO> pageResult = manufacturingTechniqueService.getManufacturingTechniquePage(pageVO);
        return success(ManufacturingTechniqueConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出MES生产工艺 Excel")
    public void exportManufacturingTechniqueExcel(@Valid ManufacturingTechniqueExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ManufacturingTechniqueDO> list = manufacturingTechniqueService.getManufacturingTechniqueList(exportReqVO);
        // 导出 Excel
        List<ManufacturingTechniqueExcelVO> datas = ManufacturingTechniqueConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "MES生产工艺.xls", "数据", ManufacturingTechniqueExcelVO.class, datas);
    }

}
