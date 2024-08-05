package com.sn.platform.module.security.controller.admin.defaultvideobind;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.defaultvideobind.vo.*;
import com.sn.platform.module.security.convert.defaultvideobind.DefaultVideoBindConvert;
import com.sn.platform.module.security.dal.dataobject.defaultvideobind.DefaultVideoBindDO;
import com.sn.platform.module.security.service.defaultvideobind.DefaultVideoBindService;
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

@Tag(name = "安全管理 - 安全管理默认摄像选择")
@RestController
@RequestMapping("/security/default-video-bind")
@Validated
public class DefaultVideoBindController {

    @Resource
    private DefaultVideoBindService defaultVideoBindService;

    @PostMapping("/create")
    @Operation(summary = "创建安全管理默认摄像选择")
    @PreAuthorize("@ss.hasPermission('security:default-video-bind:create')")
    public CommonResult<String> createDefaultVideoBind(@Valid @RequestBody DefaultVideoBindCreateReqVO createReqVO) {
        return success(defaultVideoBindService.createDefaultVideoBind(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全管理默认摄像选择")
    @PreAuthorize("@ss.hasPermission('security:default-video-bind:update')")
    public CommonResult<Boolean> updateDefaultVideoBind(@Valid @RequestBody DefaultVideoBindUpdateReqVO updateReqVO) {
        defaultVideoBindService.updateDefaultVideoBind(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全管理默认摄像选择")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:default-video-bind:delete')")
    public CommonResult<Boolean> deleteDefaultVideoBind(@RequestParam("id") String id) {
        defaultVideoBindService.deleteDefaultVideoBind(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量安全管理默认摄像选择")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:default-video-bind:delete')")
    public CommonResult<Boolean> deleteBatchDefaultVideoBind(@RequestParam("ids") Set<String> ids) {
        defaultVideoBindService.deleteBatchDefaultVideoBind(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全管理默认摄像选择")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:default-video-bind:query')")
    public CommonResult<DefaultVideoBindRespVO> getDefaultVideoBind(@RequestParam("id") String id) {
        DefaultVideoBindDO defaultVideoBind = defaultVideoBindService.getDefaultVideoBind(id);
        return success(DefaultVideoBindConvert.INSTANCE.convert(defaultVideoBind));
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全管理默认摄像选择列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:default-video-bind:query')")
    public CommonResult<List<DefaultVideoBindRespVO>> getDefaultVideoBindList(@RequestParam("ids") Collection<String> ids) {
        List<DefaultVideoBindDO> list = defaultVideoBindService.getDefaultVideoBindList(ids);
        return success(DefaultVideoBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全管理默认摄像选择分页")
    @PreAuthorize("@ss.hasPermission('security:default-video-bind:query')")
    public CommonResult<PageResult<DefaultVideoBindRespVO>> getDefaultVideoBindPage(@Valid DefaultVideoBindPageReqVO pageVO) {
        PageResult<DefaultVideoBindDO> pageResult = defaultVideoBindService.getDefaultVideoBindPage(pageVO);
        return success(DefaultVideoBindConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全管理默认摄像选择 Excel")
    @PreAuthorize("@ss.hasPermission('security:default-video-bind:export')")
    @OperateLog(type = EXPORT)
    public void exportDefaultVideoBindExcel(@Valid DefaultVideoBindExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DefaultVideoBindDO> list = defaultVideoBindService.getDefaultVideoBindList(exportReqVO);
        // 导出 Excel
        List<DefaultVideoBindExcelVO> datas = DefaultVideoBindConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全管理默认摄像选择.xls", "数据", DefaultVideoBindExcelVO.class, datas);
    }


    @PutMapping("/config")
    @Operation(summary = "设备列表-安全管理默认摄像(配置)")
    @PreAuthorize("@ss.hasPermission('security:default-video-bind:config')")
    public CommonResult<Boolean> updateDefaultVideoBindConfig(@Valid @RequestBody DefaultVideoBindConfigReqVO updateReqVO) {
        defaultVideoBindService.updateDefaultVideoBindConfig(updateReqVO);
        return success(true);
    }

}
