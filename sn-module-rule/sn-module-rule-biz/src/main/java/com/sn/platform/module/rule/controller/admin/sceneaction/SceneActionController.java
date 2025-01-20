package com.sn.platform.module.rule.controller.admin.sceneaction;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionPageReqVO;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionRespVO;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import com.sn.platform.module.rule.service.sceneaction.SceneActionService;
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

@Tag(name = "管理后台 - 场景执行器")
@RestController
@RequestMapping("/rule/scene-action")
@Validated
public class SceneActionController {

    @Resource
    private SceneActionService sceneActionService;

    @PostMapping("/create")
    @Operation(summary = "创建场景执行器")
    public CommonResult<String> createSceneAction(@Valid @RequestBody SceneActionSaveReqVO createReqVO) {
        return success(sceneActionService.createSceneAction(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新场景执行器")
    public CommonResult<Boolean> updateSceneAction(@Valid @RequestBody SceneActionSaveReqVO updateReqVO) {
        sceneActionService.updateSceneAction(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除场景执行器")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteSceneAction(@RequestParam("id") String id) {
        sceneActionService.deleteSceneAction(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得场景执行器")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<SceneActionRespVO> getSceneAction(@RequestParam("id") String id) {
        SceneActionDO sceneAction = sceneActionService.getSceneAction(id);
        return success(BeanUtils.toBean(sceneAction, SceneActionRespVO.class));
    }

    @GetMapping("/get-by-scene")
    @Operation(summary = "获得场景执行器(场景)")
    @Parameter(name = "sceneId", description = "场景ID", required = true)
    public CommonResult<SceneActionRespVO> getSceneActionBySceneId(@RequestParam("sceneId") String sceneId) {
        SceneActionDO sceneAction = sceneActionService.getSceneActionBySceneId(sceneId);
        return success(BeanUtils.toBean(sceneAction, SceneActionRespVO.class));
    }

    @GetMapping("/get-by-trigger")
    @Operation(summary = "获得场景执行器(触发器)")
    @Parameter(name = "triggerId", description = "触发器ID", required = true)
    public CommonResult<SceneActionRespVO> getSceneActionByTriggerId(@RequestParam("triggerId") String triggerId) {
        SceneActionDO sceneAction = sceneActionService.getSceneActionByTriggerId(triggerId);
        return success(BeanUtils.toBean(sceneAction, SceneActionRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部场景执行器列表")
    public CommonResult<List<SceneActionRespVO>> getAllSceneActionList(@Valid SceneActionPageReqVO pageReqVO) {
        List<SceneActionDO> result = sceneActionService.getAllSceneActionList(pageReqVO);
        return success(BeanUtils.toBean(result, SceneActionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得场景执行器分页")
    public CommonResult<PageResult<SceneActionRespVO>> getSceneActionPage(@Valid SceneActionPageReqVO pageReqVO) {
        PageResult<SceneActionDO> pageResult = sceneActionService.getSceneActionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SceneActionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出场景执行器 Excel")
    public void exportSceneActionExcel(@Valid SceneActionPageReqVO pageReqVO,
                                       HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SceneActionDO> list = sceneActionService.getSceneActionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "场景执行器.xls", "数据", SceneActionRespVO.class,
                BeanUtils.toBean(list, SceneActionRespVO.class));
    }

}