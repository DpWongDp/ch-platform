package com.sn.platform.module.assets.controller.admin.space;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.space.vo.*;
import com.sn.platform.module.assets.convert.space.SpaceConvert;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDeviceDO;
import com.sn.platform.module.assets.service.space.SpaceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.io.IOException;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 空间信息")
@RestController
@RequestMapping("/assets/space")
@Validated
public class SpaceController {

    @Resource
    private SpaceService spaceService;

    @PostMapping("/create")
    @Operation(summary = "创建空间信息")
    @PreAuthorize("@ss.hasPermission('assets:space:create')")
    public CommonResult<String> createSpace(@Valid @RequestBody SpaceCreateReqVO createReqVO) {
        return success(spaceService.createSpace(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新空间信息")
    @PreAuthorize("@ss.hasPermission('assets:space:update')")
    public CommonResult<Boolean> updateSpace(@Valid @RequestBody SpaceUpdateReqVO updateReqVO) {
        spaceService.updateSpace(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除空间信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:space:delete')")
    public CommonResult<Boolean> deleteSpace(@RequestParam("id") String id) {
        spaceService.deleteSpace(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量空间信息")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:space:delete')")
    public CommonResult<Boolean> deleteBatchSpace(@RequestParam("ids") Set<String> ids) {
        spaceService.deleteBatchSpace(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得空间信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<SpaceRespVO> getSpace(@RequestParam("id") String id) {
        SpaceDO space = spaceService.getSpace(id);
        return success(SpaceConvert.INSTANCE.convert(space));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有空间信息")
    @PermitAll
    public CommonResult<List<SpaceRespVO>> getAllSpace(SpaceExportReqVO reqVO) {
        List<SpaceDO> list = spaceService.getAllSpaceList(reqVO);
        return success(SpaceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/tree")
    @Operation(summary = "获得空间树信息")
    @Parameter(name = "id", description = "编号", required = true, example = "0")
    @Parameter(name = "productCategory", description = "产品品类", required = false, example = "0")
    @PreAuthorize("@ss.hasPermission('assets:space:query')")
    public CommonResult<List<SpaceTreeRespVO>> getSpaceTree(
            @RequestParam("id") String id,
            @RequestParam(value = "productCategory",required = false) String productCategory) {
        List<SpaceDO> list = StrUtil.isBlank(productCategory)? spaceService.getSpaceList(id) : spaceService.getSpaceList(id, productCategory);
        list.sort(Comparator.comparing(SpaceDO::getSort));
        return success(SpaceConvert.INSTANCE.buildSpaceTree(id, list));
    }

    @GetMapping("/tree-with-device")
    @Operation(summary = "获得只含设备的空间树信息")
    @Parameter(name = "id", description = "编号", required = true, example = "0")
    @PreAuthorize("@ss.hasPermission('assets:space:query')")
    public CommonResult<List<SpaceTreeRespVO>> getSpaceTree(@RequestParam(name = "id", required = false) String id,
                                                            @RequestParam(name = "productCode", required = false) String productCode,
                                                            @RequestParam(name = "categoryCode") String categoryCode) {
        List<SpaceDO> list = spaceService.getSpaceListWithDevice(id, productCode, categoryCode);
        list.sort(Comparator.comparing(SpaceDO::getSort));
        return success(SpaceConvert.INSTANCE.buildSpaceTree(id, list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得空间信息列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:space:query')")
    public CommonResult<List<SpaceRespVO>> getSpaceList(@RequestParam("ids") Collection<Long> ids) {
        List<SpaceDO> list = spaceService.getSpaceList(ids);
        return success(SpaceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list-all-simple")
    @Operation(summary = "获取空间精简信息列表", description = "只包含被开启的空间，主要用于前端的下拉选项")
    @PreAuthorize("@ss.hasPermission('assets:space:query')")
    public CommonResult<List<SpaceSimpleTreeRespVO>> getSimpleSpaceList(@RequestParam("id") String id) {
        // 获得空间列表，只要开启状态的
        List<SpaceDO> list = spaceService.getSpaceList(id);
        // 排序后，返回给前端
        list.sort(Comparator.comparing(SpaceDO::getSort));
        return success(
                SpaceConvert.INSTANCE.
                        treeRespVO2SimpleRespVOList(
                                SpaceConvert.INSTANCE.buildSpaceTree(id, list)
                        )
        );
    }

    @GetMapping("/page")
    @Operation(summary = "获得空间信息分页")
    @PreAuthorize("@ss.hasPermission('assets:space:query')")
    public CommonResult<PageResult<SpaceRespVO>> getSpacePage(@Valid SpacePageReqVO pageVO) {
        PageResult<SpaceDO> pageResult = spaceService.getSpacePage(pageVO);
        return success(SpaceConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出空间信息 Excel")
    @PreAuthorize("@ss.hasPermission('assets:space:export')")
    @OperateLog(type = EXPORT)
    public void exportSpaceExcel(@Valid SpaceExportReqVO exportReqVO,
                                 HttpServletResponse response) throws IOException {
        List<SpaceDO> list = spaceService.getSpaceList(exportReqVO);
        // 导出 Excel
        List<SpaceExcelVO> datas = SpaceConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "空间信息.xls", "数据", SpaceExcelVO.class, datas);
    }

    @GetMapping("/tree-device")
    @Operation(summary = "获得空间设备树信息")
    @Parameter(name = "id", description = "编号", required = true, example = "0")
    @Parameter(name = "productCategory", description = "产品类别编码", required = true, example = "0")
    @PreAuthorize("@ss.hasPermission('assets:space:query')")
    public CommonResult<List<SpaceTreeRespVO>> getSpaceTreeDevice(@RequestParam("id") String id, @RequestParam("productCategory") String productCategory) {
        List<SpaceDeviceDO> spaceList = spaceService.getSpaceDeviceTree(id, productCategory);
        spaceList.sort(Comparator.comparing(SpaceDeviceDO::getId));
        return success(SpaceConvert.INSTANCE.buildSpaceDeviceTree(id, spaceList));
    }

    @GetMapping("/tree-full-device")
    @Operation(summary = "获得空间设备树信息(拥有设备)")
    @Parameter(name = "id", description = "编号", required = true, example = "0")
    @Parameter(name = "productCategory", description = "产品类别编码", required = true, example = "0")
    @PreAuthorize("@ss.hasPermission('assets:space:query')")
    public CommonResult<List<SpaceTreeRespVO>> getSpaceFullTreeDevice(
            @RequestParam("id") Long id, @RequestParam("productCategory") String productCategory) {
        return success(spaceService.getFullTreeDevice(id, productCategory));
    }

}
