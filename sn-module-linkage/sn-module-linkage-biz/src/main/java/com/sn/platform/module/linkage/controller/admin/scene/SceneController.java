package com.sn.platform.module.linkage.controller.admin.scene;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

import com.sn.platform.framework.excel.core.util.ExcelUtils;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.*;

import com.sn.platform.module.linkage.controller.admin.scene.vo.*;
import com.sn.platform.module.linkage.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.linkage.service.scene.SceneService;

@Tag(name = "管理后台 - 场景联动")
@RestController
@RequestMapping("/linkage/scene")
@Validated
public class SceneController {

    @Resource
    private SceneService sceneService;

    @PostMapping("/create")
    @Operation(summary = "创建场景联动")
    @PreAuthorize("@ss.hasPermission('linkage:scene:create')")
    public CommonResult<String> createScene(@Valid @RequestBody SceneSaveReqVO createReqVO) {
        return success(sceneService.createScene(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新场景联动")
    @PreAuthorize("@ss.hasPermission('linkage:scene:update')")
    public CommonResult<Boolean> updateScene(@Valid @RequestBody SceneSaveReqVO updateReqVO) {
        sceneService.updateScene(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除场景联动")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('linkage:scene:delete')")
    public CommonResult<Boolean> deleteScene(@RequestParam("id") String id) {
        sceneService.deleteScene(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得场景联动")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('linkage:scene:query')")
    public CommonResult<SceneRespVO> getScene(@RequestParam("id") String id) {
        SceneDO scene = sceneService.getScene(id);
        return success(BeanUtils.toBean(scene, SceneRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部场景联动列表")
    @PreAuthorize("@ss.hasPermission('linkage:scene:query')")
    public CommonResult<List<SceneRespVO>> getAllSceneList(@Valid ScenePageReqVO pageReqVO) {
    List<SceneDO> result = sceneService.getAllSceneList(pageReqVO);
        return success(BeanUtils.toBean(result, SceneRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得场景联动分页")
    @PreAuthorize("@ss.hasPermission('linkage:scene:query')")
    public CommonResult<PageResult<SceneRespVO>> getScenePage(@Valid ScenePageReqVO pageReqVO) {
        PageResult<SceneDO> pageResult = sceneService.getScenePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SceneRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出场景联动 Excel")
    @PreAuthorize("@ss.hasPermission('linkage:scene:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSceneExcel(@Valid ScenePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SceneDO> list = sceneService.getScenePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "场景联动.xls", "数据", SceneRespVO.class,
                        BeanUtils.toBean(list, SceneRespVO.class));
    }

}