package com.sn.platform.module.assets.controller.admin.processtypelink;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.*;
import com.sn.platform.module.assets.convert.processtypelink.ProcessTypeLinkConvert;
import com.sn.platform.module.assets.dal.dataobject.processtypelink.ProcessTypeLinkDO;
import com.sn.platform.module.assets.service.processtypelink.ProcessTypeLinkService;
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

@Tag(name = "管理后台 - 生产工艺映射")
@RestController
@RequestMapping("/assets/process-type-link")
@Validated
public class ProcessTypeLinkController {

    @Resource
    private ProcessTypeLinkService processTypeLinkService;

    @PostMapping("/create")
    @Operation(summary = "创建生产工艺映射")
    @PreAuthorize("@ss.hasPermission('assets:process-type-link:create')")
    public CommonResult<Long> createProcessTypeLink(@Valid @RequestBody ProcessTypeLinkCreateReqVO createReqVO) {
        return success(processTypeLinkService.createProcessTypeLink(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产工艺映射")
    @PreAuthorize("@ss.hasPermission('assets:process-type-link:update')")
    public CommonResult<Boolean> updateProcessTypeLink(@Valid @RequestBody ProcessTypeLinkUpdateReqVO updateReqVO) {
        processTypeLinkService.updateProcessTypeLink(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产工艺映射")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:process-type-link:delete')")
    public CommonResult<Boolean> deleteProcessTypeLink(@RequestParam("id") Long id) {
        processTypeLinkService.deleteProcessTypeLink(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量生产工艺映射")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:process-type-link:delete')")
    public CommonResult<Boolean> deleteBatchProcessTypeLink(@RequestParam("ids") Set<Long> ids) {
        processTypeLinkService.deleteBatchProcessTypeLink(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产工艺映射")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:process-type-link:query')")
    public CommonResult<ProcessTypeLinkRespVO> getProcessTypeLink(@RequestParam("id") Long id) {
        ProcessTypeLinkDO processTypeLink = processTypeLinkService.getProcessTypeLink(id);
        return success(ProcessTypeLinkConvert.INSTANCE.convert(processTypeLink));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有生产工艺映射")
    @PreAuthorize("@ss.hasPermission('assets:process-type-link:query')")
    public CommonResult<List<ProcessTypeLinkRespVO>> getAllProcessTypeLink() {
        List<ProcessTypeLinkDO> list = processTypeLinkService.getAllProcessTypeLinkList();
        return success(ProcessTypeLinkConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得生产工艺映射列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:process-type-link:query')")
    public CommonResult<List<ProcessTypeLinkRespVO>> getProcessTypeLinkList(@RequestParam("ids") Collection<Long> ids) {
        List<ProcessTypeLinkDO> list = processTypeLinkService.getProcessTypeLinkList(ids);
        return success(ProcessTypeLinkConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产工艺映射分页")
    @PreAuthorize("@ss.hasPermission('assets:process-type-link:query')")
    public CommonResult<PageResult<ProcessTypeLinkRespVO>> getProcessTypeLinkPage(@Valid ProcessTypeLinkPageReqVO pageVO) {
        PageResult<ProcessTypeLinkDO> pageResult = processTypeLinkService.getProcessTypeLinkPage(pageVO);
        return success(ProcessTypeLinkConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产工艺映射 Excel")
    @PreAuthorize("@ss.hasPermission('assets:process-type-link:export')")
    @OperateLog(type = EXPORT)
    public void exportProcessTypeLinkExcel(@Valid ProcessTypeLinkExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ProcessTypeLinkDO> list = processTypeLinkService.getProcessTypeLinkList(exportReqVO);
        // 导出 Excel
        List<ProcessTypeLinkExcelVO> datas = ProcessTypeLinkConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "生产工艺映射.xls", "数据", ProcessTypeLinkExcelVO.class, datas);
    }

}
