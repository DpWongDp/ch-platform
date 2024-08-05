package com.sn.platform.module.knowl.controller.admin.examineinfo;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.*;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoCountVO;
import com.sn.platform.module.knowl.convert.examineinfo.ExamineInfoConvert;
import com.sn.platform.module.knowl.dal.dataobject.examineinfo.ExamineInfoDO;
import com.sn.platform.module.knowl.service.examineinfo.ExamineInfoService;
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

@Tag(name = "管理后台 - 培训考试计划")
@RestController
@RequestMapping("/knowl/examine-info")
@Validated
public class ExamineInfoController {

    @Resource
    private ExamineInfoService examineInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建培训考试计划")
    @PreAuthorize("@ss.hasPermission('knowl:examine-info:create')")
    public CommonResult<Long> createExamineInfo(@Valid @RequestBody ExamineInfoCreateReqVO createReqVO) {
        return success(examineInfoService.createExamineInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新培训考试计划")
    @PreAuthorize("@ss.hasPermission('knowl:examine-info:update')")
    public CommonResult<Boolean> updateExamineInfo(@Valid @RequestBody ExamineInfoUpdateReqVO updateReqVO) {
        examineInfoService.updateExamineInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除培训考试计划")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:examine-info:delete')")
    public CommonResult<Boolean> deleteExamineInfo(@RequestParam("id") Long id) {
        examineInfoService.deleteExamineInfo(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量培训考试计划")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:examine-info:delete')")
    public CommonResult<Boolean> deleteBatchExamineInfo(@RequestParam("ids") Set<Long> ids) {
        examineInfoService.deleteBatchExamineInfo(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得培训考试计划")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('knowl:examine-info:query')")
    public CommonResult<ExamineInfoRespVO> getExamineInfo(@RequestParam("id") Long id) {
        ExamineInfoDO examineInfo = examineInfoService.getExamineInfo(id);
        return success(ExamineInfoConvert.INSTANCE.convert(examineInfo));
    }

    @GetMapping("/list")
    @Operation(summary = "获得培训考试计划列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('knowl:examine-info:query')")
    public CommonResult<List<ExamineInfoRespVO>> getExamineInfoList(@RequestParam("ids") Collection<Long> ids) {
        List<ExamineInfoDO> list = examineInfoService.getExamineInfoList(ids);
        return success(ExamineInfoConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得培训考试计划分页")
    @PreAuthorize("@ss.hasPermission('knowl:examine-info:query')")
    public CommonResult<PageResult<ExamineInfoRespVO>> getExamineInfoPage(@Valid ExamineInfoPageReqVO pageVO) {
        PageResult<ExamineInfoRespVO> pageResult = examineInfoService.getExamineInfoPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/examine-count")
    @Operation(summary = "获得考核计划统计数")
    @PreAuthorize("@ss.hasPermission('knowl:examine-info:query')")
    public CommonResult<TrainInfoCountVO> getExamineInfoCount(@Valid ExamineInfoPageReqVO pageVO){
        return success(examineInfoService.getExamineInfoCount(pageVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出培训考试计划 Excel")
    @PreAuthorize("@ss.hasPermission('knowl:examine-info:export')")
    @OperateLog(type = EXPORT)
    public void exportExamineInfoExcel(@Valid ExamineInfoExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ExamineInfoDO> list = examineInfoService.getExamineInfoList(exportReqVO);
        // 导出 Excel
        List<ExamineInfoExcelVO> datas = ExamineInfoConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "培训考试计划.xls", "数据", ExamineInfoExcelVO.class, datas);
    }

}
