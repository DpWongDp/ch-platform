package com.sn.platform.module.rule.controller.admin.scene;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rule.controller.admin.scene.vo.ScenePageReqVO;
import com.sn.platform.module.rule.controller.admin.scene.vo.SceneRespVO;
import com.sn.platform.module.rule.controller.admin.scene.vo.SceneSaveReqVO;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionRespVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerRespVO;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.rule.service.scene.SceneService;
import com.sn.platform.module.rule.service.sceneaction.SceneActionService;
import com.sn.platform.module.rule.service.scenetrigger.SceneTriggerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 场景信息")
@RestController
@RequestMapping("/rule/scene")
@Validated
public class SceneController {

    @Resource
    private SceneService sceneService;
    @Resource
    private SceneActionService sceneActionService;
    @Resource
    private SceneTriggerService sceneTriggerService;

    @PostMapping("/create")
    @Operation(summary = "创建场景信息")
    public CommonResult<String> createScene(@Valid @RequestBody SceneSaveReqVO createReqVO) {
        return success(sceneService.createScene(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新场景信息")
    public CommonResult<Boolean> updateScene(@Valid @RequestBody SceneSaveReqVO updateReqVO) {
        sceneService.updateScene(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除场景信息")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteScene(@RequestParam("id") String id) {
        sceneService.deleteScene(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得场景信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<SceneRespVO> getScene(@RequestParam("id") String id) {
        SceneDO scene = sceneService.getScene(id);
        SceneRespVO sceneRespVO = BeanUtils.toBean(scene, SceneRespVO.class);
        sceneRespVO.setTriggerRespVO(
                BeanUtils.toBean(sceneTriggerService.getSceneTriggerBySceneId(id), SceneTriggerRespVO.class));
        sceneRespVO.setActionRespVO(
                BeanUtils.toBean(sceneActionService.getSceneActionBySceneId(id), SceneActionRespVO.class));
        return success(sceneRespVO);
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部场景信息列表")
    public CommonResult<List<SceneRespVO>> getAllSceneList(@Valid ScenePageReqVO pageReqVO) {
        List<SceneDO> result = sceneService.getAllSceneList(pageReqVO);
        return success(BeanUtils.toBean(result, SceneRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得场景信息分页")
    public CommonResult<PageResult<SceneRespVO>> getScenePage(@Valid ScenePageReqVO pageReqVO) {
        PageResult<SceneDO> pageResult = sceneService.getScenePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SceneRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出场景信息 Excel")
    public void exportSceneExcel(@Valid ScenePageReqVO pageReqVO,
                                 HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SceneDO> list = sceneService.getScenePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "场景信息.xls", "数据", SceneRespVO.class,
                BeanUtils.toBean(list, SceneRespVO.class));
    }

}