package com.sn.platform.module.rule.controller.admin.scenetrigger;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerPageReqVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerRespVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.scenetrigger.SceneTriggerDO;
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

@Tag(name = "管理后台 - 场景触发器")
@RestController
@RequestMapping("/rule/scene-trigger")
@Validated
public class SceneTriggerController {

    @Resource
    private SceneTriggerService sceneTriggerService;

    @PostMapping("/create")
    @Operation(summary = "创建场景触发器")
    public CommonResult<String> createSceneTrigger(@Valid @RequestBody SceneTriggerSaveReqVO createReqVO) {
        return success(sceneTriggerService.createSceneTrigger(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新场景触发器")
    public CommonResult<Boolean> updateSceneTrigger(@Valid @RequestBody SceneTriggerSaveReqVO updateReqVO) {
        sceneTriggerService.updateSceneTrigger(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除场景触发器")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteSceneTrigger(@RequestParam("id") String id) {
        sceneTriggerService.deleteSceneTrigger(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得场景触发器")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<SceneTriggerRespVO> getSceneTrigger(@RequestParam("id") String id) {
        SceneTriggerDO sceneTrigger = sceneTriggerService.getSceneTrigger(id);
        return success(BeanUtils.toBean(sceneTrigger, SceneTriggerRespVO.class));
    }

    @GetMapping("/get-by-scene")
    @Operation(summary = "获得场景触发器(场景)")
    @Parameter(name = "sceneId", description = "编号", required = true)
    public CommonResult<SceneTriggerRespVO> getSceneTriggerBySceneId(@RequestParam("sceneId") String sceneId) {
        SceneTriggerDO sceneTrigger = sceneTriggerService.getSceneTriggerBySceneId(sceneId);
        return success(BeanUtils.toBean(sceneTrigger, SceneTriggerRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部场景触发器列表")
    public CommonResult<List<SceneTriggerRespVO>> getAllSceneTriggerList(@Valid SceneTriggerPageReqVO pageReqVO) {
        List<SceneTriggerDO> result = sceneTriggerService.getAllSceneTriggerList(pageReqVO);
        return success(BeanUtils.toBean(result, SceneTriggerRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得场景触发器分页")
    public CommonResult<PageResult<SceneTriggerRespVO>> getSceneTriggerPage(@Valid SceneTriggerPageReqVO pageReqVO) {
        PageResult<SceneTriggerDO> pageResult = sceneTriggerService.getSceneTriggerPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SceneTriggerRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出场景触发器 Excel")
    public void exportSceneTriggerExcel(@Valid SceneTriggerPageReqVO pageReqVO,
                                        HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SceneTriggerDO> list = sceneTriggerService.getSceneTriggerPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "场景触发器.xls", "数据", SceneTriggerRespVO.class,
                BeanUtils.toBean(list, SceneTriggerRespVO.class));
    }

}