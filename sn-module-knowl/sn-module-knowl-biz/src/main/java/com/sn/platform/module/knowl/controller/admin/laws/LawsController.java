package com.sn.platform.module.knowl.controller.admin.laws;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.knowl.controller.admin.laws.vo.*;
import com.sn.platform.module.knowl.convert.laws.LawsConvert;
import com.sn.platform.module.knowl.dal.dataobject.laws.LawsDO;
import com.sn.platform.module.knowl.service.laws.LawsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 安全知识法规库")
@RestController
@RequestMapping("/knowl/laws")
@Validated
public class LawsController {

    @Resource
    private LawsService lawsService;

    @PostMapping("/upload-laws-file")
    @Operation(summary = "上传知识库法规库文件")
    public CommonResult<String> uploadLawsFile(@NotNull(message = "文件附件不能为空") MultipartFile file) throws IOException {
        return success(lawsService.uploadLawsFile(file));
    }

    @PostMapping("/create")
    @Operation(summary = "创建安全知识法规库")
    @PreAuthorize("@ss.hasPermission('knowl:laws:create')")
    public CommonResult<Long> createLaws(@Valid @RequestBody LawsCreateReqVO createReqVO) {
        return success(lawsService.createLaws(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全知识法规库")
    @PreAuthorize("@ss.hasPermission('knowl:laws:update')")
    public CommonResult<Boolean> updateLaws(@Valid @RequestBody LawsUpdateReqVO updateReqVO) {
        lawsService.updateLaws(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全知识法规库")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:laws:delete')")
    public CommonResult<Boolean> deleteLaws(@RequestParam("id") Long id) {
        lawsService.deleteLaws(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量删除安全知识法规库")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:laws:delete')")
    public CommonResult<Boolean> deleteBatchIncident(@RequestParam("ids") Set<Long> ids) {
        lawsService.deleteBatchLaws(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全知识法规库")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('knowl:laws:query')")
    public CommonResult<LawsRespVO> getLaws(@RequestParam("id") Long id) {
        LawsDO laws = lawsService.getLaws(id);
        return success(LawsConvert.INSTANCE.convert(laws));
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全知识法规库列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('knowl:laws:query')")
    public CommonResult<List<LawsRespVO>> getLawsList(@RequestParam("ids") Collection<Long> ids) {
        List<LawsDO> list = lawsService.getLawsList(ids);
        return success(LawsConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全知识法规库分页")
    @PreAuthorize("@ss.hasPermission('knowl:laws:query')")
    public CommonResult<PageResult<LawsRespVO>> getLawsPage(@Valid LawsPageReqVO pageVO) {
        PageResult<LawsDO> pageResult = lawsService.getLawsPage(pageVO);
        return success(LawsConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全知识法规库 Excel")
    @PreAuthorize("@ss.hasPermission('knowl:laws:export')")
    @OperateLog(type = EXPORT)
    public void exportLawsExcel(@Valid LawsExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<LawsDO> list = lawsService.getLawsList(exportReqVO);
        // 导出 Excel
        List<LawsExcelVO> datas = LawsConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全知识法规库.xls", "数据", LawsExcelVO.class, datas);
    }

}
