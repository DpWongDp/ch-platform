package com.sn.platform.module.building.controller.admin.typeconfig;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigRespVO;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigSaveReqVO;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigTreeRespVO;
import com.sn.platform.module.building.convert.TypeConvert;
import com.sn.platform.module.building.dal.dataobject.typeconfig.TypeConfigDO;
import com.sn.platform.module.building.service.typeconfig.TypeConfigService;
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

@Tag(name = "管理后台 - 资产类型信息管理")
@RestController
@RequestMapping("/building/property/type-config")
@Validated
public class TypeConfigController {

    @Resource
    private TypeConfigService typeConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建资产类型信息管理")
    @PreAuthorize("@ss.hasPermission('property:type-config:create')")
    public CommonResult<Long> createTypeConfig(@Valid @RequestBody TypeConfigSaveReqVO createReqVO) {
        return success(typeConfigService.createTypeConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产类型信息管理")
    @PreAuthorize("@ss.hasPermission('property:type-config:update')")
    public CommonResult<Boolean> updateTypeConfig(@Valid @RequestBody TypeConfigSaveReqVO updateReqVO) {
        typeConfigService.updateTypeConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产类型信息管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:type-config:delete')")
    public CommonResult<Boolean> deleteTypeConfig(@RequestParam("id") Long id) {
        typeConfigService.deleteTypeConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产类型信息管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:type-config:query')")
    public CommonResult<TypeConfigRespVO> getTypeConfig(@RequestParam("id") Long id) {
        TypeConfigDO typeConfig = typeConfigService.getTypeConfig(id);
        return success(BeanUtils.toBean(typeConfig, TypeConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产类型信息管理分页")
    @PreAuthorize("@ss.hasPermission('property:type-config:query')")
    public CommonResult<PageResult<TypeConfigRespVO>> getTypeConfigPage(@Valid TypeConfigPageReqVO pageReqVO) {
        PageResult<TypeConfigDO> pageResult = typeConfigService.getTypeConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TypeConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产类型信息管理 Excel")
    @PreAuthorize("@ss.hasPermission('property:type-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportTypeConfigExcel(@Valid TypeConfigPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TypeConfigDO> list = typeConfigService.getTypeConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产类型信息管理.xls", "数据", TypeConfigRespVO.class,
                        BeanUtils.toBean(list, TypeConfigRespVO.class));
    }
    @GetMapping("/tree")
    @Operation(summary = "获得空间树信息")
    @Parameter(name = "id", description = "编号", required = true, example = "0")
    @PreAuthorize("@ss.hasPermission('property:type-config:query')")
    public CommonResult<List<TypeConfigTreeRespVO>> getTypeTree(@RequestParam("id") Long id) {
        List<TypeConfigDO> list = typeConfigService.getTypeConfigList(id);
        return success(TypeConvert.INSTANCE.buildTypeTree(id, list));
    }
}