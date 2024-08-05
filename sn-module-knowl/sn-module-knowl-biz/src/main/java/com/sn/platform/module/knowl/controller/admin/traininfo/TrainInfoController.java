package com.sn.platform.module.knowl.controller.admin.traininfo;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.framework.web.core.util.WebFrameworkUtils;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.*;
import com.sn.platform.module.knowl.convert.traininfo.TrainInfoConvert;
import com.sn.platform.module.knowl.dal.dataobject.traininfo.TrainInfoDO;
import com.sn.platform.module.knowl.service.traininfo.TrainInfoService;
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

@Tag(name = "管理后台 - 培训计划")
@RestController
@RequestMapping("/knowl/train-info")
@Validated
public class TrainInfoController {

    @Resource
    private TrainInfoService trainInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建培训计划")
    @PreAuthorize("@ss.hasPermission('knowl:train-info:create')")
    public CommonResult<Long> createTrainInfo(@Valid @RequestBody TrainInfoCreateReqVO createReqVO) {
        return success(trainInfoService.createTrainInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新培训计划")
    @PreAuthorize("@ss.hasPermission('knowl:train-info:update')")
    public CommonResult<Boolean> updateTrainInfo(@Valid @RequestBody TrainInfoUpdateReqVO updateReqVO) {
        trainInfoService.updateTrainInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除培训计划")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:train-info:delete')")
    public CommonResult<Boolean> deleteTrainInfo(@RequestParam("id") Long id) {
        trainInfoService.deleteTrainInfo(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量培训计划")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:train-info:delete')")
    public CommonResult<Boolean> deleteBatchTrainInfo(@RequestParam("ids") Set<Long> ids) {
        trainInfoService.deleteBatchTrainInfo(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得培训计划")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('knowl:train-info:query')")
    public CommonResult<TrainInfoRespVO> getTrainInfo(@RequestParam("id") Long id) {
        TrainInfoRespVO trainInfo = trainInfoService.getTrainInfo(id);
        return success(trainInfo);
    }

    @GetMapping("/list")
    @Operation(summary = "获得培训计划列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('knowl:train-info:query')")
    public CommonResult<List<TrainInfoRespVO>> getTrainInfoList(@RequestParam("ids") Collection<Long> ids) {
        List<TrainInfoDO> list = trainInfoService.getTrainInfoList(ids);
        return success(TrainInfoConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得培训计划分页")
    @PreAuthorize("@ss.hasPermission('knowl:train-info:query')")
    public CommonResult<PageResult<TrainInfoRespVO>> getTrainInfoPage(@Valid TrainInfoPageReqVO pageVO) {
        PageResult<TrainInfoRespVO> pageResult = trainInfoService.getTrainInfoPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/train-count")
    @Operation(summary = "获得培训计划统计数")
    @PreAuthorize("@ss.hasPermission('knowl:train-info:query')")
    public CommonResult<TrainInfoCountVO> getTrainInfoCount(@Valid TrainInfoPageReqVO pageVO){
        return success(trainInfoService.getTrainInfoCount(pageVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出培训计划 Excel")
    @PreAuthorize("@ss.hasPermission('knowl:train-info:export')")
    @OperateLog(type = EXPORT)
    public void exportTrainInfoExcel(@Valid TrainInfoExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TrainInfoExcelVO> list = trainInfoService.getTrainInfoList(exportReqVO);
        ExcelUtils.write(response, "培训记录列表.xls", "数据", TrainInfoExcelVO.class, list);
    }

    @PutMapping("/issue/examine-and-train")
    @Operation(summary = "下发培训课件和考核试卷")
    public CommonResult<Boolean> issueExamineAndTrain(){
        return success(trainInfoService.issueExamineAndTrain(WebFrameworkUtils.getLoginUserId()));
    }

}
