package com.sn.platform.module.building.controller.admin.storeresource;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.storeresource.vo.StoreResourcePageReqVO;
import com.sn.platform.module.building.controller.admin.storeresource.vo.StoreResourceRespVO;
import com.sn.platform.module.building.controller.admin.storeresource.vo.StoreResourceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.service.storeresource.StoreResourceService;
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

@Tag(name = "管理后台 - 资产仓库台账信息中间")
@RestController
@RequestMapping("/building/property/store-resource")
@Validated
public class StoreResourceController {

    @Resource
    private StoreResourceService storeResourceService;

    @PostMapping("/create")
    @Operation(summary = "创建资产仓库台账信息中间")
    @PreAuthorize("@ss.hasPermission('property:store-resource:create')")
    public CommonResult<Long> createStoreResource(@Valid @RequestBody StoreResourceSaveReqVO createReqVO) {
        return success(storeResourceService.createStoreResource(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产仓库台账信息中间")
    @PreAuthorize("@ss.hasPermission('property:store-resource:update')")
    public CommonResult<Boolean> updateStoreResource(@Valid @RequestBody StoreResourceSaveReqVO updateReqVO) {
        storeResourceService.updateStoreResource(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产仓库台账信息中间")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:store-resource:delete')")
    public CommonResult<Boolean> deleteStoreResource(@RequestParam("id") Long id) {
        storeResourceService.deleteStoreResource(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产仓库台账信息中间")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:store-resource:query')")
    public CommonResult<StoreResourceRespVO> getStoreResource(@RequestParam("id") Long id) {
        StoreResourceDO storeResource = storeResourceService.getStoreResource(id);
        return success(BeanUtils.toBean(storeResource, StoreResourceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产仓库台账信息中间分页")
    @PreAuthorize("@ss.hasPermission('property:store-resource:query')")
    public CommonResult<PageResult<StoreResourceRespVO>> getStoreResourcePage(@Valid StoreResourcePageReqVO pageReqVO) {
        PageResult<StoreResourceDO> pageResult = storeResourceService.getStoreResourcePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StoreResourceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产仓库台账信息中间 Excel")
    @PreAuthorize("@ss.hasPermission('property:store-resource:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStoreResourceExcel(@Valid StoreResourcePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StoreResourceDO> list = storeResourceService.getStoreResourcePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产仓库台账信息中间.xls", "数据", StoreResourceRespVO.class,
                        BeanUtils.toBean(list, StoreResourceRespVO.class));
    }

}