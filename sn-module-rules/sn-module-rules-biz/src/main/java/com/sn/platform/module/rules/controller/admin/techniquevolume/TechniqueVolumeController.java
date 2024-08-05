package com.sn.platform.module.rules.controller.admin.techniquevolume;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.*;
import com.sn.platform.module.rules.convert.techniquevolume.TechniqueVolumeConvert;
import com.sn.platform.module.rules.dal.dataobject.techniquevolume.TechniqueVolumeDO;
import com.sn.platform.module.rules.service.techniquevolume.TechniqueVolumeService;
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

@Tag(name = "管理后台 - 生产工艺物量")
@RestController
@RequestMapping("/rules/technique-volume")
@Validated
public class TechniqueVolumeController {

    @Resource
    private TechniqueVolumeService techniqueVolumeService;

    @PostMapping("/create")
    @Operation(summary = "创建生产工艺物量")
    @PreAuthorize("@ss.hasPermission('rules:technique-volume:create')")
    public CommonResult<String> createTechniqueVolume(@Valid @RequestBody TechniqueVolumeCreateReqVO createReqVO) {
        return success(techniqueVolumeService.createTechniqueVolume(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产工艺物量")
    @PreAuthorize("@ss.hasPermission('rules:technique-volume:update')")
    public CommonResult<Boolean> updateTechniqueVolume(@Valid @RequestBody TechniqueVolumeUpdateReqVO updateReqVO) {
        techniqueVolumeService.updateTechniqueVolume(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产工艺物量")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rules:technique-volume:delete')")
    public CommonResult<Boolean> deleteTechniqueVolume(@RequestParam("id") String id) {
        techniqueVolumeService.deleteTechniqueVolume(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量生产工艺物量")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rules:technique-volume:delete')")
    public CommonResult<Boolean> deleteBatchTechniqueVolume(@RequestParam("ids") Set<String> ids) {
        techniqueVolumeService.deleteBatchTechniqueVolume(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产工艺物量")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('rules:technique-volume:query')")
    public CommonResult<TechniqueVolumeRespVO> getTechniqueVolume(@RequestParam("id") String id) {
        TechniqueVolumeDO techniqueVolume = techniqueVolumeService.getTechniqueVolume(id);
        return success(TechniqueVolumeConvert.INSTANCE.convert(techniqueVolume));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有生产工艺物量")
    @PreAuthorize("@ss.hasPermission('rules:technique-volume:query')")
    public CommonResult<List<TechniqueVolumeRespVO>> getAllTechniqueVolume() {
        List<TechniqueVolumeDO> list = techniqueVolumeService.getAllTechniqueVolumeList();
        return success(TechniqueVolumeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得生产工艺物量列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('rules:technique-volume:query')")
    public CommonResult<List<TechniqueVolumeRespVO>> getTechniqueVolumeList(@RequestParam("ids") Collection<String> ids) {
        List<TechniqueVolumeDO> list = techniqueVolumeService.getTechniqueVolumeList(ids);
        return success(TechniqueVolumeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产工艺物量分页")
    @PreAuthorize("@ss.hasPermission('rules:technique-volume:query')")
    public CommonResult<PageResult<TechniqueVolumeRespVO>> getTechniqueVolumePage(@Valid TechniqueVolumePageReqVO pageVO) {
        PageResult<TechniqueVolumeDO> pageResult = techniqueVolumeService.getTechniqueVolumePage(pageVO);
        return success(TechniqueVolumeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产工艺物量 Excel")
    @PreAuthorize("@ss.hasPermission('rules:technique-volume:export')")
    @OperateLog(type = EXPORT)
    public void exportTechniqueVolumeExcel(@Valid TechniqueVolumeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TechniqueVolumeDO> list = techniqueVolumeService.getTechniqueVolumeList(exportReqVO);
        // 导出 Excel
        List<TechniqueVolumeExcelVO> datas = TechniqueVolumeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "生产工艺物量.xls", "数据", TechniqueVolumeExcelVO.class, datas);
    }

}
