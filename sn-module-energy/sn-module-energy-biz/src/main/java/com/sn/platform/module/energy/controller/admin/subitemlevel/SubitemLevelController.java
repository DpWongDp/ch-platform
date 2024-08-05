package com.sn.platform.module.energy.controller.admin.subitemlevel;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.idempotent.core.annotation.Idempotent;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.*;
import com.sn.platform.module.energy.convert.subitemlevel.SubitemLevelConvert;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import com.sn.platform.module.energy.service.subitemlevel.SubitemLevelService;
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

@Tag(name = "管理后台 - 分项层级配置")
@RestController
@RequestMapping("/energy/subitem-level")
@Validated
public class SubitemLevelController {

    @Resource
    private SubitemLevelService subitemLevelService;

    @Idempotent(timeout = 3)
    @PostMapping("/create")
    @Operation(summary = "创建分项层级配置")
    public CommonResult<Long> createSubitemLevel(@Valid @RequestBody SubitemLevelCreateReqVO createReqVO) {
        return success(subitemLevelService.createSubitemLevel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新分项层级配置")
    public CommonResult<Boolean> updateSubitemLevel(@Valid @RequestBody SubitemLevelUpdateReqVO updateReqVO) {
        subitemLevelService.updateSubitemLevel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除分项层级配置")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteSubitemLevel(@RequestParam("id") Long id) {
        subitemLevelService.deleteSubitemLevel(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量分项层级配置")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchSubitemLevel(@RequestParam("ids") Set<Long> ids) {
        subitemLevelService.deleteBatchSubitemLevel(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得分项层级配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<SubitemLevelRespVO> getSubitemLevel(@RequestParam("id") Long id) {
        SubitemLevelDO subitemLevel = subitemLevelService.getSubitemLevel(id);
        return success(SubitemLevelConvert.INSTANCE.convert(subitemLevel));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有分项层级配置")
    public CommonResult<List<SubitemLevelRespVO>> getAllSubitemLevel() {
        List<SubitemLevelDO> list = subitemLevelService.getAllSubitemLevelList();
        return success(SubitemLevelConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/tree")
    @Operation(summary = "获得分项层级配置列表(树)")
    public CommonResult<List<SubitemLevelRespVO>> getSubitemLevelTree() {
        List<SubitemLevelDO> list = subitemLevelService.getAllSubitemLevelList();
        List<SubitemLevelRespVO> subitemLevelRespVOS = SubitemLevelConvert.INSTANCE.convertList(list);
        return success(SubitemLevelConvert.INSTANCE.convertTree(subitemLevelRespVOS));
    }
    
    @GetMapping("/list")
    @Operation(summary = "获得分项层级配置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<SubitemLevelRespVO>> getSubitemLevelList(@RequestParam("ids") Collection<Long> ids) {
        List<SubitemLevelDO> list = subitemLevelService.getSubitemLevelList(ids);
        return success(SubitemLevelConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得分项层级配置分页")
    public CommonResult<PageResult<SubitemLevelRespVO>> getSubitemLevelPage(@Valid SubitemLevelPageReqVO pageVO) {
        PageResult<SubitemLevelDO> pageResult = subitemLevelService.getSubitemLevelPage(pageVO);
        return success(SubitemLevelConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出分项层级配置 Excel")
    public void exportSubitemLevelExcel(@Valid SubitemLevelExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<SubitemLevelDO> list = subitemLevelService.getSubitemLevelList(exportReqVO);
        // 导出 Excel
        List<SubitemLevelExcelVO> datas = SubitemLevelConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "分项层级配置.xls", "数据", SubitemLevelExcelVO.class, datas);
    }

}
