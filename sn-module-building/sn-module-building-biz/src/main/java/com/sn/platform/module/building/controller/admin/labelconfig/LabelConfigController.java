package com.sn.platform.module.building.controller.admin.labelconfig;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.labelconfig.vo.LabelConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.labelconfig.vo.LabelConfigRespVO;
import com.sn.platform.module.building.controller.admin.labelconfig.vo.LabelConfigSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.labelconfig.LabelConfigDO;
import com.sn.platform.module.building.service.labelconfig.LabelConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产标签管理")
@RestController
@RequestMapping("/building/property/label-config")
@Validated
public class LabelConfigController {

    @Resource
    private LabelConfigService labelConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建资产标签管理")
    @PreAuthorize("@ss.hasPermission('property:label-config:create')")
    public CommonResult<Long> createLabelConfig(@Valid @RequestBody LabelConfigSaveReqVO createReqVO) {
        return success(labelConfigService.createLabelConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产标签管理")
    @PreAuthorize("@ss.hasPermission('property:label-config:update')")
    public CommonResult<Boolean> updateLabelConfig(@Valid @RequestBody LabelConfigSaveReqVO updateReqVO) {
        labelConfigService.updateLabelConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产标签管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:label-config:delete')")
    public CommonResult<Boolean> deleteLabelConfig(@RequestParam("id") Long id) {
        labelConfigService.deleteLabelConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产标签管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:label-config:query')")
    public CommonResult<LabelConfigRespVO> getLabelConfig(@RequestParam("id") Long id) {
        LabelConfigDO labelConfig = labelConfigService.getLabelConfig(id);
        return success(BeanUtils.toBean(labelConfig, LabelConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产标签管理分页")
    @PreAuthorize("@ss.hasPermission('property:label-config:query')")
    public CommonResult<PageResult<LabelConfigRespVO>> getLabelConfigPage(@Valid LabelConfigPageReqVO pageReqVO) {
        PageResult<LabelConfigDO> pageResult = labelConfigService.getLabelConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LabelConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产标签管理 Excel")
    @PreAuthorize("@ss.hasPermission('property:label-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLabelConfigExcel(@Valid LabelConfigPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LabelConfigDO> list = labelConfigService.getLabelConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产标签管理.xls", "数据", LabelConfigRespVO.class,
                        BeanUtils.toBean(list, LabelConfigRespVO.class));
    }

}