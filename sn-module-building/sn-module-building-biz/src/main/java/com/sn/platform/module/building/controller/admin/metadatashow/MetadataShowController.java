package com.sn.platform.module.building.controller.admin.metadatashow;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowPageReqVO;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowRespVO;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.metadatashow.MetadataShowDO;
import com.sn.platform.module.building.service.metadatashow.MetadataShowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 信息发布节目")
@RestController
@RequestMapping("/building/metadata-show")
@Validated
public class MetadataShowController {

    @Resource
    private MetadataShowService metadataShowService;

    @PostMapping("/create")
    @Operation(summary = "创建信息发布节目")
    @PreAuthorize("@ss.hasPermission('building:metadata-show:create')")
    public CommonResult<String> createMetadataShow(@Valid @RequestBody MetadataShowSaveReqVO createReqVO) {
        return success(metadataShowService.createMetadataShow(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新信息发布节目")
    @PreAuthorize("@ss.hasPermission('building:metadata-show:update')")
    public CommonResult<Boolean> updateMetadataShow(@Valid @RequestBody MetadataShowSaveReqVO updateReqVO) {
        metadataShowService.updateMetadataShow(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除信息发布节目")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('building:metadata-show:delete')")
    public CommonResult<Boolean> deleteMetadataShow(@RequestParam("id") String id) {
        metadataShowService.deleteMetadataShow(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得信息发布节目")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('building:metadata-show:query')")
    public CommonResult<MetadataShowRespVO> getMetadataShow(@RequestParam("id") String id) {
        MetadataShowDO metadataShow = metadataShowService.getMetadataShow(id);
        return success(BeanUtils.toBean(metadataShow, MetadataShowRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部信息发布节目列表")
    @PreAuthorize("@ss.hasPermission('building:metadata-show:query')")
    public CommonResult<List<MetadataShowRespVO>> getAllMetadataShowList(@Valid MetadataShowPageReqVO pageReqVO) {
    List<MetadataShowDO> result = metadataShowService.getAllMetadataShowList(pageReqVO);
        return success(BeanUtils.toBean(result, MetadataShowRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得信息发布节目分页")
    @PreAuthorize("@ss.hasPermission('building:metadata-show:query')")
    public CommonResult<PageResult<MetadataShowRespVO>> getMetadataShowPage(@Valid MetadataShowPageReqVO pageReqVO) {
        PageResult<MetadataShowDO> pageResult = metadataShowService.getMetadataShowPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MetadataShowRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出信息发布节目 Excel")
    @PreAuthorize("@ss.hasPermission('building:metadata-show:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMetadataShowExcel(@Valid MetadataShowPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MetadataShowDO> list = metadataShowService.getMetadataShowPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "信息发布节目.xls", "数据", MetadataShowRespVO.class,
                        BeanUtils.toBean(list, MetadataShowRespVO.class));
    }

    @PostMapping("/create/batch")
    @Operation(summary = "批量创建信息发布节目")
    @PermitAll
    @TenantIgnore
    public CommonResult<Boolean> createBatchMetadataShow(
            @Valid @RequestBody List<MetadataShowSaveReqVO> createReqVOList) {
        return success(metadataShowService.createBatchMetadataShow(createReqVOList));
    }
}