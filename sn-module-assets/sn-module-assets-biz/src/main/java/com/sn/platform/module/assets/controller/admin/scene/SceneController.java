package com.sn.platform.module.assets.controller.admin.scene;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.scene.vo.*;
import com.sn.platform.module.assets.convert.scene.SceneConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.assets.service.scene.SceneService;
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

@Tag(name = "管理后台 - 生产设备场景管理")
@RestController
@RequestMapping("/assets/scene")
@Validated
public class SceneController {

    @Resource
    private SceneService sceneService;

    @PostMapping("/create")
    @Operation(summary = "创建生产设备场景管理")
    @PreAuthorize("@ss.hasPermission('assets:scene:create')")
    public CommonResult<Long> createScene(@Valid @RequestBody SceneCreateReqVO createReqVO) {
        return success(sceneService.createScene(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产设备场景管理")
    @PreAuthorize("@ss.hasPermission('assets:scene:update')")
    public CommonResult<Boolean> updateScene(@Valid @RequestBody SceneUpdateReqVO updateReqVO) {
        sceneService.updateScene(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产设备场景管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:scene:delete')")
    public CommonResult<Boolean> deleteScene(@RequestParam("id") Long id) {
        sceneService.deleteScene(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量生产设备场景管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:scene:delete')")
    public CommonResult<Boolean> deleteBatchScene(@RequestParam("ids") Set<Long> ids) {
        sceneService.deleteBatchScene(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产设备场景管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:scene:query')")
    public CommonResult<SceneRespVO> getScene(@RequestParam("id") Long id) {
        SceneDO scene = sceneService.getScene(id);
        return success(SceneConvert.INSTANCE.convert(scene));
    }

    @PostMapping("/get-all")
    @Operation(summary = "获得所有生产设备场景管理")
    @PreAuthorize("@ss.hasPermission('assets:scene:query')")
    public CommonResult<List<SceneRespVO>> getAllScene(@Valid @RequestBody SceneExportReqVO exportReqVO) {
        List<SceneDO> list = sceneService.getSceneList(exportReqVO);
        return success(SceneConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得生产设备场景管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:scene:query')")
    public CommonResult<List<SceneRespVO>> getSceneList(@RequestParam("ids") Collection<Long> ids) {
        List<SceneDO> list = sceneService.getSceneList(ids);
        return success(SceneConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产设备场景管理分页")
    @PreAuthorize("@ss.hasPermission('assets:scene:query')")
    public CommonResult<PageResult<SceneRespVO>> getScenePage(@Valid ScenePageReqVO pageVO) {
        PageResult<SceneDO> pageResult = sceneService.getScenePage(pageVO);
        return success(SceneConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产设备场景管理 Excel")
    @PreAuthorize("@ss.hasPermission('assets:scene:export')")
    @OperateLog(type = EXPORT)
    public void exportSceneExcel(@Valid SceneExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<SceneDO> list = sceneService.getSceneList(exportReqVO);
        // 导出 Excel
        List<SceneExcelVO> datas = SceneConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "生产设备场景管理.xls", "数据", SceneExcelVO.class, datas);
    }
    @GetMapping("/get-scene-device-list")
    @Operation(summary = "获得生产设备场景管理关联的设备列表")
    @Parameter(name = "id", description = "编号", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:scene:query')")
    public CommonResult<List<DeviceDO>> getSceneDeviceList(@RequestParam("id") Long id) {
        List<DeviceDO> list = sceneService.getSceneDeviceList(id);
        return success(list);
    }
    @PostMapping("/create-device")
    @Operation(summary = "绑定生产设备场景设备管理")
    @PreAuthorize("@ss.hasPermission('assets:scene:create')")
    public CommonResult<Boolean> createSceneDevice(@Valid @RequestBody CreateSceneDeviceReqVO createReqVO) {
        return success(sceneService.createSceneDevice(createReqVO));
    }

}
