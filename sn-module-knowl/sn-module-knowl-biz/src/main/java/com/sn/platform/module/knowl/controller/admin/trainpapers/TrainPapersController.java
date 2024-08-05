package com.sn.platform.module.knowl.controller.admin.trainpapers;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.*;
import com.sn.platform.module.knowl.convert.trainpapers.TrainPapersConvert;
import com.sn.platform.module.knowl.dal.dataobject.trainpapers.TrainPapersDO;
import com.sn.platform.module.knowl.service.trainpapers.TrainPapersService;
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
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 培训试卷")
@RestController
@RequestMapping("/knowl/train-papers")
@Validated
public class TrainPapersController {

    @Resource
    private TrainPapersService trainPapersService;

    @PostMapping("/create")
    @Operation(summary = "创建培训试卷")
    @PreAuthorize("@ss.hasPermission('knowl:train-papers:create')")
    public CommonResult<Long> createTrainPapers(@Valid @RequestBody TrainPapersCreateReqVO createReqVO) {
        return success(trainPapersService.createTrainPapers(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新培训试卷")
    @PreAuthorize("@ss.hasPermission('knowl:train-papers:update')")
    public CommonResult<Boolean> updateTrainPapers(@Valid @RequestBody TrainPapersUpdateReqVO updateReqVO) {
        trainPapersService.updateTrainPapers(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除培训试卷")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:train-papers:delete')")
    public CommonResult<Boolean> deleteTrainPapers(@RequestParam("id") Long id) {
        trainPapersService.deleteTrainPapers(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量培训试卷")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:train-papers:delete')")
    public CommonResult<Boolean> deleteBatchTrainPapers(@RequestParam("ids") Set<Long> ids) {
        trainPapersService.deleteBatchTrainPapers(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得培训试卷")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('knowl:train-papers:query')")
    public CommonResult<TrainPapersRespVO> getTrainPapers(@RequestParam("id") Long id) {
        TrainPapersDO trainPapers = trainPapersService.getTrainPapers(id);
        return success(TrainPapersConvert.INSTANCE.convert(trainPapers));
    }

    @GetMapping("/list")
    @Operation(summary = "获得培训试卷列表")
    @PreAuthorize("@ss.hasPermission('knowl:train-papers:query')")
    public CommonResult<List<TrainPapersRespVO>> getTrainPapersList(@Valid TrainPapersPageReqVO reqVO) {
        List<TrainPapersDO> list = trainPapersService.getTrainPapersList(reqVO);
        return success(TrainPapersConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得培训试卷分页")
    @PreAuthorize("@ss.hasPermission('knowl:train-papers:query')")
    public CommonResult<PageResult<TrainPapersRespVO>> getTrainPapersPage(@Valid TrainPapersPageReqVO pageVO) {
        PageResult<TrainPapersDO> pageResult = trainPapersService.getTrainPapersPage(pageVO);
        return success(TrainPapersConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出培训试卷 Excel")
    @PreAuthorize("@ss.hasPermission('knowl:train-papers:export')")
    @OperateLog(type = EXPORT)
    public void exportTrainPapersExcel(@Valid TrainPapersExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TrainPapersDO> list = trainPapersService.getTrainPapersList(exportReqVO);
        // 导出 Excel
        List<TrainPapersExcelVO> datas = TrainPapersConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "培训试卷.xls", "数据", TrainPapersExcelVO.class, datas);
    }

}
