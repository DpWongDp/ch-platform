package com.sn.platform.module.risk.controller.admin.project;

import cn.hutool.core.util.RandomUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.project.vo.*;
import com.sn.platform.module.risk.convert.project.CheckProjectConvert;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import com.sn.platform.module.risk.service.project.CheckProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.IMPORT;

@Tag(name = "管理后台 - 检查项目管理")
@RestController
@RequestMapping("/risk/check-project")
@Validated
public class CheckProjectController {

    @Resource
    private CheckProjectService checkProjectService;

    @PostMapping("/create")
    @Operation(summary = "创建风险-检查项目")
    @PreAuthorize("@ss.hasPermission('risk:check-project:create')")
    public CommonResult<Long> createCheckProject(@Valid @RequestBody CheckProjectCreateReqVO createReqVO) {
        return success(checkProjectService.createCheckProject(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新风险-检查项目")
    @PreAuthorize("@ss.hasPermission('risk:check-project:update')")
    public CommonResult<Boolean> updateCheckProject(@Valid @RequestBody CheckProjectUpdateReqVO updateReqVO) {
        checkProjectService.updateCheckProject(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除风险-检查项目")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:check-project:delete')")
    public CommonResult<Boolean> deleteCheckProject(@RequestParam("id") Long id) {
        checkProjectService.deleteCheckProject(id);
        return success(true);
    }
    
    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量删除风险-检查项目")
    @Parameter(name = "ids", description = "编号列表(不重复)", required = true)
    @PreAuthorize("@ss.hasPermission('risk:check-project:delete')")
    public CommonResult<Boolean> deleteBatchCheckProject(@RequestParam("ids") Collection<Long> ids) {
        checkProjectService.deleteBatchCheckProject(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得风险-检查项目")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:check-project:query')")
    public CommonResult<CheckProjectRespVO> getCheckProject(@RequestParam("id") Long id) {
        CheckProjectDO checkProject = checkProjectService.getCheckProject(id);
        return success(CheckProjectConvert.INSTANCE.convert(checkProject));
    }
    
    @GetMapping("/get-all")
    @Operation(summary = "获得风险-所有检查项目")
    @PreAuthorize("@ss.hasPermission('risk:check-project:query')")
    public CommonResult<List<CheckProjectRespVO>> getCheckProject() {
        List<CheckProjectDO> list = checkProjectService.getAllCheckProjectList();
        return success(CheckProjectConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/get-by-plan")
    @Operation(summary = "获得风险-所有检查项目")
    @Parameter(name = "planId", description = "检查计划ID", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:check-project:query')")
    public CommonResult<List<CheckProjectRespVO>> getCheckProjectByPlanId(@RequestParam("planId") Long planId) {
        List<CheckProjectDO> list = checkProjectService.getCheckProjectByPlanId(planId);
        return success(CheckProjectConvert.INSTANCE.convertList(list));
    }
    

    @GetMapping("/list")
    @Operation(summary = "获得风险-检查项目列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:check-project:query')")
    public CommonResult<List<CheckProjectRespVO>> getCheckProjectList(@RequestParam("ids") Collection<Long> ids) {
        List<CheckProjectDO> list = checkProjectService.getCheckProjectList(ids);
        return success(CheckProjectConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得风险-检查项目分页")
    @PreAuthorize("@ss.hasPermission('risk:check-project:query')")
    public CommonResult<PageResult<CheckProjectRespVO>> getCheckProjectPage(@Valid CheckProjectPageReqVO pageVO) {
        PageResult<CheckProjectDO> pageResult = checkProjectService.getCheckProjectPage(pageVO);
        return success(CheckProjectConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/list-no-page")
    @Operation(summary = "获得风险-检查项目列表")
    @PreAuthorize("@ss.hasPermission('risk:check-project:query')")
    public CommonResult<List<CheckProjectRespVO>> getCheckProjectList(@Valid CheckProjectPageReqVO pageVO){
        List<CheckProjectDO> list = checkProjectService.getCheckProjectList(pageVO);
        return success(CheckProjectConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出风险-检查项目 Excel")
    @PreAuthorize("@ss.hasPermission('risk:check-project:query')")
    @OperateLog(type = EXPORT)
    public void exportCheckProjectExcel(@Valid CheckProjectExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CheckProjectDO> list = checkProjectService.getCheckProjectList(exportReqVO);
        // 导出 Excel
        List<CheckProjectExcelVO> datas = CheckProjectConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "风险-检查项目.xls", "数据", CheckProjectExcelVO.class, datas);
    }


    @GetMapping("/get-import-template")
    @Operation(summary = "获得导入检查项目模板")
    @OperateLog(type = EXPORT)
    public void importTemplate(HttpServletResponse response) throws IOException {
        List<CheckProjectImportExcelVO> list = Arrays.asList(
                generateImportExcelVO(),
                generateImportExcelVO()
        );
        ExcelUtils.write(response, "检查项目模板.xls", "检查项目", CheckProjectImportExcelVO.class, list);
    }

    private static CheckProjectImportExcelVO generateImportExcelVO() {
        return CheckProjectImportExcelVO
                .builder()
                .name("Project Name")
                .vulnerabilityTypeId(RandomUtil.randomLong(3))
                .vulnerabilityTypeName("隐患类型名称")
                .standard("这里是验收标准")
                .inspectBasis("依据依据依据依据依据依据依据依据依据")
                .vulnerabilityLevel(RandomUtil.randomInt(1, 3))
                .judgingReference(RandomUtil.randomString(200))
                .checkbox1("接受")
                .checkbox2("拒绝")
                .build();
    }


    @PostMapping("/import")
    @Operation(summary = "导入风险-检查表Excel")
    @PreAuthorize("@ss.hasPermission('risk:check-project:query')")
    @OperateLog(type = IMPORT)
    @Parameters({
            @Parameter(name = "file", description = "Excel 文件", required = true),
            @Parameter(name = "updateSupport", description = "是否支持更新，默认为 false", example = "true")
    })
    public CommonResult<CheckProjectImportRespVO> importFormInfoExcel(@Valid @RequestParam("file") MultipartFile file,
                                                                  @RequestParam(value = "updateSupport", required = false, defaultValue = "false") Boolean updateSupport) throws Exception {
        List<CheckProjectImportExcelVO> list = ExcelUtils.read(file, CheckProjectImportExcelVO.class);
        CheckProjectImportRespVO result = checkProjectService.importCheckProjectList(list, updateSupport);
        String msg = "插入" + result.getInsert() + "个,更新" + result.getUpdate() + "个,失败" + result.getFailure() + "个";
        return success(result).setMsg(msg);
    }
}
