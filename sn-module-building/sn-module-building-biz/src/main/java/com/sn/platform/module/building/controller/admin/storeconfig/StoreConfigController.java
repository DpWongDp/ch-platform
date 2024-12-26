package com.sn.platform.module.building.controller.admin.storeconfig;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigRespVO;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigSaveReqVO;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigTreeRespVO;
import com.sn.platform.module.building.convert.StoreConvert;
import com.sn.platform.module.building.dal.dataobject.storeconfig.StoreConfigDO;
import com.sn.platform.module.building.service.storeconfig.StoreConfigService;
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

@Tag(name = "管理后台 - 仓库信息管理")
@RestController
@RequestMapping("/building/property/store-config")
@Validated
public class StoreConfigController {

    @Resource
    private StoreConfigService storeConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建仓库信息管理")
    @PreAuthorize("@ss.hasPermission('property:store-config:create')")
    public CommonResult<Long> createStoreConfig(@Valid @RequestBody StoreConfigSaveReqVO createReqVO) {
        return success(storeConfigService.createStoreConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新仓库信息管理")
    @PreAuthorize("@ss.hasPermission('property:store-config:update')")
    public CommonResult<Boolean> updateStoreConfig(@Valid @RequestBody StoreConfigSaveReqVO updateReqVO) {
        storeConfigService.updateStoreConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除仓库信息管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:store-config:delete')")
    public CommonResult<Boolean> deleteStoreConfig(@RequestParam("id") Long id) {
        storeConfigService.deleteStoreConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得仓库信息管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:store-config:query')")
    public CommonResult<StoreConfigRespVO> getStoreConfig(@RequestParam("id") Long id) {
        StoreConfigDO storeConfig = storeConfigService.getStoreConfig(id);
        return success(BeanUtils.toBean(storeConfig, StoreConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得仓库信息管理分页")
    @PreAuthorize("@ss.hasPermission('property:store-config:query')")
    public CommonResult<PageResult<StoreConfigRespVO>> getStoreConfigPage(@Valid StoreConfigPageReqVO pageReqVO) {
        PageResult<StoreConfigDO> pageResult = storeConfigService.getStoreConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StoreConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出仓库信息管理 Excel")
    @PreAuthorize("@ss.hasPermission('property:store-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStoreConfigExcel(@Valid StoreConfigPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StoreConfigDO> list = storeConfigService.getStoreConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "仓库信息管理.xls", "数据", StoreConfigRespVO.class,
                        BeanUtils.toBean(list, StoreConfigRespVO.class));
    }
    @GetMapping("/tree")
    @Operation(summary = "获得空间树信息")
    @Parameter(name = "id", description = "编号", required = true, example = "0")
    @PreAuthorize("@ss.hasPermission('assets:space:query')")
    public CommonResult<List<StoreConfigTreeRespVO>> getStoreTree(@RequestParam("id") Long id) {
        List<StoreConfigDO> list = storeConfigService.getStoreList(id);
        return success(StoreConvert.INSTANCE.buildSpaceTree(id, list));
    }
}