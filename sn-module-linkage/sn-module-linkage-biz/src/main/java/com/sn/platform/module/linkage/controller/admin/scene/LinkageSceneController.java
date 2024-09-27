package com.sn.platform.module.linkage.controller.admin.scene;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageScenePageReqVO;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageSceneRespVO;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageSceneSaveReqVO;
import com.sn.platform.module.linkage.service.scene.LinkageSceneService;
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

@Tag(name = "管理后台 - 场景")
@RestController
@RequestMapping("/linkage/scene")
@Validated
public class LinkageSceneController {

    @Resource
    private LinkageSceneService linkageSceneService;

    @PostMapping("/create")
    @Operation(summary = "创建场景")
    @PreAuthorize("@ss.hasPermission('el:linkage-scene:create')")
    public CommonResult<Long> createLinkageScene(@Valid @RequestBody LinkageSceneSaveReqVO createReqVO) {
        return success(linkageSceneService.createLinkageScene(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新场景")
    @PreAuthorize("@ss.hasPermission('el:linkage-scene:update')")
    public CommonResult<Boolean> updateLinkageScene(@Valid @RequestBody LinkageSceneSaveReqVO updateReqVO) {
        linkageSceneService.updateLinkageScene(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除场景")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('el:linkage-scene:delete')")
    public CommonResult<Boolean> deleteLinkageScene(@RequestParam("id") Long id) {
        linkageSceneService.deleteLinkageScene(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得场景")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('el:linkage-scene:query')")
    public CommonResult<LinkageSceneRespVO> getLinkageScene(@RequestParam("id") Long id) {
        LinkageSceneRespVO linkageScene = linkageSceneService.getLinkageScene(id);
        return success(linkageScene);
    }

    @GetMapping("/page")
    @Operation(summary = "获得场景分页")
    @PreAuthorize("@ss.hasPermission('el:linkage-scene:query')")
    public CommonResult<PageResult<LinkageSceneRespVO>> getLinkageScenePage(@Valid LinkageScenePageReqVO pageReqVO) {
        PageResult<LinkageSceneRespVO> pageResult = linkageSceneService.getLinkageScenePage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/list")
    @Operation(summary = "获得场景列表")
    @PreAuthorize("@ss.hasPermission('el:linkage-scene:query')")
    public CommonResult<List<LinkageSceneRespVO>> getLinkageSceneList(@Valid LinkageScenePageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LinkageSceneRespVO> pageResult = linkageSceneService.getLinkageScenePage(pageReqVO).getList();
        return success(BeanUtils.toBean(pageResult, LinkageSceneRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出场景 Excel")
    @PreAuthorize("@ss.hasPermission('el:linkage-scene:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLinkageSceneExcel(@Valid LinkageScenePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LinkageSceneRespVO> list = linkageSceneService.getLinkageScenePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "场景.xls", "数据", LinkageSceneRespVO.class,
                        BeanUtils.toBean(list, LinkageSceneRespVO.class));
    }

    @GetMapping("/action/{id}/")
    @Operation(summary = "一键全开/全关")
    @PreAuthorize("@ss.hasPermission('el:linkage-scene:control')")
    @Parameter(name = "action", description = "动作true开/false关", required = true, example = "1024")
    public CommonResult<Boolean> actionForRules(@PathVariable("id") Long id, @RequestParam("action") Boolean action) {
        linkageSceneService.actionForRules(id, action);
        return success(true);
    }

}