package com.sn.platform.module.risk.controller.admin.inspectrecord;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.object.ObjectUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.*;
import com.sn.platform.module.risk.controller.admin.project.vo.CheckProjectRespVO;
import com.sn.platform.module.risk.convert.inspectrecord.InspectRecordConvert;
import com.sn.platform.module.risk.convert.project.CheckProjectConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import com.sn.platform.module.risk.enums.RCountDateTypeEnum;
import com.sn.platform.module.risk.service.inspectrecord.InspectRecordService;
import com.sn.platform.module.risk.service.inspectrecordprojectbind.InspectRecordProjectBindService;
import com.sn.platform.module.risk.service.project.CheckProjectService;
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
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 安全检查记录")
@RestController
@RequestMapping("/risk/inspect-record")
@Validated
public class InspectRecordController {
    
    @Resource
    private InspectRecordService inspectRecordService;
    @Resource
    private CheckProjectService checkProjectService;
    @Resource
    private InspectRecordProjectBindService recordProjectBindService;
    
    @GetMapping("/report/today/cnt")
    @Operation(summary = "报表-今日检查记录")
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:query')")
    public CommonResult<RInspectRecordCountRespVO> countTodayInspectRecord() {
        return success(inspectRecordService.countTodayInspectRecord(LocalDateTimeUtils.today()));
    }
    
    @GetMapping("/report/result/{type}/cnt")
    @Operation(summary = "报表-检查结果")
    @Parameter(name = "type", description = "统计类型", example = "week,month,year", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:query')")
    public CommonResult<RInspectRecordInspectResultRespVO> countInspectRecordResult(@PathVariable("type") String type) {
        if (!ObjectUtils.equalsAny(RCountDateTypeEnum.of(type),
                RCountDateTypeEnum.WEEK,
                RCountDateTypeEnum.MONTH,
                RCountDateTypeEnum.YEAR)) {
            throw ServiceExceptionUtil.exception("统计类型错误!");
        }
        return success(inspectRecordService.countInspectRecordResultRate(RCountDateTypeEnum.of(type)));
    }
    
    @GetMapping("/report/reform/{type}/trend")
    @Operation(summary = "报表-检查记录趋势")
    @Parameter(name = "type", description = "统计类型", example = "recently-7days,recently-30days,recently-12months", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:query')")
    public CommonResult<List<RInspectRecordTrendRespVO>> trendReformResultByTime(@PathVariable("type") String type) {
        if (!ObjectUtils.equalsAny(RCountDateTypeEnum.of(type),
                RCountDateTypeEnum.RECENTLY_7DAYS,
                RCountDateTypeEnum.RECENTLY_30DAYS,
                RCountDateTypeEnum.RECENTLY_12MONTHS)) {
            throw ServiceExceptionUtil.exception("统计类型错误!");
        }
        return success(inspectRecordService.trendReformResultByTime(RCountDateTypeEnum.of(type)));
    }
    
    @GetMapping("/report/reform/{type}/cnt")
    @Operation(summary = "报表-检查问题整改情况")
    @Parameter(name = "type", description = "统计类型", example = "week,month,year", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:query')")
    public CommonResult<RReformRespVO> countReformResultByTime(@PathVariable("type") String type) {
        if (!ObjectUtils.equalsAny(RCountDateTypeEnum.of(type),
                RCountDateTypeEnum.WEEK,
                RCountDateTypeEnum.MONTH,
                RCountDateTypeEnum.YEAR)) {
            throw ServiceExceptionUtil.exception("统计类型错误!");
        }
        return success(inspectRecordService.countReformResultByType(RCountDateTypeEnum.of(type)));
    }
    
    @PostMapping("/create")
    @Operation(summary = "创建安全检查记录")
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:create')")
    public CommonResult<Long> createInspectRecord(@Valid @RequestBody InspectRecordCreateReqVO createReqVO) {
        return success(inspectRecordService.createInspectRecord(createReqVO));
    }
    
    @PutMapping("/update")
    @Operation(summary = "(保存操作)更新安全检查记录")
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:update')")
    public CommonResult<Boolean> updateInspectRecord(@Valid @RequestBody InspectRecordUpdateReqVO updateReqVO) {
        inspectRecordService.updateInspectRecord(updateReqVO);
        return success(true);
    }
    
    @PutMapping("/submit")
    @Operation(summary = "(提交操作)更新安全检查记录")
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:update')")
    public CommonResult<Boolean> submitInspectRecord(@Valid @RequestBody InspectRecordUpdateReqVO updateReqVO) {
        inspectRecordService.submitInspectRecord(updateReqVO);
        return success(true);
    }
    
    @DeleteMapping("/delete")
    @Operation(summary = "删除安全检查记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:delete')")
    public CommonResult<Boolean> deleteInspectRecord(@RequestParam("id") Long id) {
        inspectRecordService.deleteInspectRecord(id);
        return success(true);
    }
    
    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量安全检查记录")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:delete')")
    public CommonResult<Boolean> deleteBatchInspectRecord(@RequestParam("ids") Set<Long> ids) {
        inspectRecordService.deleteBatchInspectRecord(ids);
        return success(true);
    }
    
    @GetMapping("/get")
    @Operation(summary = "获得安全检查记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:query')")
    public CommonResult<InspectRecordRespVO> getInspectRecord(@RequestParam("id") Long id) {
        InspectRecordDO inspectRecord = inspectRecordService.getInspectRecord(id);
        InspectRecordRespVO result = InspectRecordConvert.INSTANCE.convert(inspectRecord);
        getCheckProjectByPlanId(result.getPlanId()).ifPresent(result::setProjectList);
        return success(result);
    }
    
    /**
     * 通过检查计划ID获取检查项目
     *
     * @param planId 检查计划ID
     * @return 检查项目列表
     */
    private Optional<List<CheckProjectRespVO>> getCheckProjectByPlanId(Long planId) {
        return Optional.ofNullable(planId)
                .map(id -> checkProjectService.getCheckProjectByPlanId(id))
                .map(CheckProjectConvert.INSTANCE::convertList);
    }
    
    @GetMapping("/detail/{id}")
    @Operation(summary = "获得安全检查记录明细")
    @Parameter(name = "id", description = "检查记录ID", required = true, example = "8")
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:query')")
    public CommonResult<InspectRecordRespVO> getInspectRecordDetail(@PathVariable("id") Long id) {
        InspectRecordDO inspectRecord = inspectRecordService.getInspectRecord(id);
        InspectRecordRespVO result = InspectRecordConvert.INSTANCE.convert(inspectRecord);
        if (ObjUtil.isNotNull(result)) {
            // 根据安全检查记录 ID 获取安全检查记录与检查项目的绑定关系
            List<InspectRecordProjectBindDO> recordProjectBindDOList
                    = recordProjectBindService.getInspectRecordProjectBindByRecordId(result.getId());
            if (CollUtil.isNotEmpty(recordProjectBindDOList)) {
                // 获取检查项目信息
                List<CheckProjectDO> projectDOList = recordProjectBindDOList.stream()
                        .map(InspectRecordProjectBindDO::getProjectId)
                        .map(checkProjectService::getCheckProject)
                        .collect(Collectors.toList());
                result.setProjectList(CheckProjectConvert.INSTANCE.convertList(projectDOList));
            }
        }
        // 填充细节
        fillDetail(result);
        return success(result);
    }
    
    /**
     * 填充详细信息
     * @param result {@link InspectRecordRespVO} 响应 VO
     */
    private void fillDetail(InspectRecordRespVO result) {
        Optional.ofNullable(result)
                .ifPresent(inspectRecordService::fillDetail);
    }
    
    @GetMapping("/list")
    @Operation(summary = "获得安全检查记录列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:query')")
    public CommonResult<List<InspectRecordRespVO>> getInspectRecordList(@RequestParam("ids") Collection<Long> ids) {
        List<InspectRecordDO> list = inspectRecordService.getInspectRecordList(ids);
        List<InspectRecordRespVO> resultList = InspectRecordConvert.INSTANCE.convertList(list);
        resultList.forEach(r -> getCheckProjectByPlanId(r.getPlanId()).ifPresent(r::setProjectList));
        return success(resultList);
    }
    
    @PostMapping("/page")
    @Operation(summary = "获得安全检查记录分页")
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:query')")
    public CommonResult<PageResult<InspectRecordRespVO>> getInspectRecordPage(
            @RequestBody @Valid InspectRecordPageReqVO pageVO) {
        PageResult<InspectRecordDO> pageResult = inspectRecordService.getInspectRecordPage(pageVO);
        PageResult<InspectRecordRespVO> result = InspectRecordConvert.INSTANCE.convertPage(pageResult);
        Optional.ofNullable(result.getList())
                .ifPresent(list -> list.forEach(r -> getCheckProjectByPlanId(r.getPlanId()).ifPresent(r::setProjectList)));
        return success(result);
    }
    
    @GetMapping("/export-excel")
    @Operation(summary = "导出安全检查记录 Excel")
    @PreAuthorize("@ss.hasPermission('risk:inspect-record:export')")
    @OperateLog(type = EXPORT)
    public void exportInspectRecordExcel(@Valid InspectRecordExportReqVO exportReqVO,
                                         HttpServletResponse response) throws IOException {
        List<InspectRecordDO> list = inspectRecordService.getInspectRecordList(exportReqVO);
        // 导出 Excel
        List<InspectRecordExcelVO> datas = InspectRecordConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全检查记录.xls", "数据", InspectRecordExcelVO.class, datas);
    }
    
}
